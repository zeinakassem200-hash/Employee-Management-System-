import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;
import com.opencsv.exceptions.CsvValidationException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.List;
import java.io.FileNotFoundException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;

public class EmployeeFileHandler implements FileHandler {
    private static volatile EmployeeFileHandler instance;

    private String filePath = "employees.csv";
    private final List<Employee> employeesStored = new ArrayList<>();

    private EmployeeFileHandler() {
    }

    public static EmployeeFileHandler getInstance() {
        if (instance == null) {
            synchronized (EmployeeFileHandler.class) {
                if (instance == null) {
                    instance = new EmployeeFileHandler();
                }
            }
        }
        return instance;
    }

    public void setFilePath(String filePath) {
        if (filePath != null && !filePath.isBlank()) {
            this.filePath = filePath.trim();
        }
    }

    public String getFilePath() {
        return filePath;
    }

    public List<Employee> getEmployeesStored() {
        return employeesStored;
    }

 

@Override
public void loadAll() {
    employeesStored.clear();

    Path path = Path.of(filePath);
    if (!Files.exists(path)) {
        return;
    }

    try (CSVReader reader = new CSVReader(new FileReader(path.toFile()))) {
        String[] row;
        while ((row = reader.readNext()) != null) {
            if (row.length < 7 || row[0] == null || row[1] == null || row[2] == null
                    || row[3] == null || row[4] == null || row[6] == null) {
                continue;
            }

            String id         = row[0].trim();
            String name       = row[1].trim();
            String rawDept = row[2].trim().toLowerCase();
            Department dept = findDepartmentByName(rawDept);
            int age           = Integer.parseInt(row[3].trim());
            String position   = row[4].trim();
            String payField6  = row[6].trim();
            String[] payParts = payField6.split(":", 2);
            String col6Label  = payParts[0].trim().toLowerCase();

            if (col6Label.startsWith("monthly salary")) {
                if (payParts.length < 2) {
                    System.err.println("Skipping malformed monthly salary in column 6: " + row[6]);
                    continue;
                }
                double monthlySalary = Double.parseDouble(payParts[1].trim());
                double monthlyBonus = 0.0;

                if (row.length >= 8 && row[7] != null && !row[7].isBlank() && row[7].contains(":")) {
                    monthlyBonus = Double.parseDouble(row[7].split(":", 2)[1].trim());
                }

                employeesStored.add(
                    new FullTimeEmployee(id, name, dept, age, position, monthlySalary, monthlyBonus)
                );
            } else if (col6Label.contains("hourly rate") || col6Label.contains("horly rate")) {
                if (payParts.length < 2) {
                    System.err.println("Skipping malformed hourly rate in column 6: " + row[6]);
                    continue;
                }
                double hourlyRate = Double.parseDouble(payParts[1].trim());

                employeesStored.add(
                    new PartTimeEmployee(id, name, dept, age, position, hourlyRate)
                );
            } else {
                System.err.println("Skipping unrecognized pay field in column 6: " + row[6]);
            }
        }
    } catch (FileNotFoundException e) {
        
    } catch (IOException | CsvValidationException e) {
        System.err.println("Failed to load employees CSV: " + e.getMessage());
    }
}
    @Override
    public void saveAllToCsv() {
        try (CSVWriter writer = new CSVWriter(new FileWriter(filePath))) {
            for (Employee emp : employeesStored) {
                String[] row;

                if (emp instanceof FullTimeEmployee ft) {
                    row = new String[] {
                        emp.getId(),
                        emp.getName(),
                        emp.getDepartment().getName(),
                        String.valueOf(emp.getAge()),
                        emp.getPosition(),
                        "FullTime",
                        "monthly salary: " + ft.getMonthlySalary(),
                        "monthly bonus: " + ft.getMonthlyBonus()
                    };
                } else if (emp instanceof PartTimeEmployee pt) {
                    row = new String[] {
                        emp.getId(),
                        emp.getName(),
                        emp.getDepartment().getName(),
                        String.valueOf(emp.getAge()),
                        emp.getPosition(),
                        "PartTime",
                        "hourly rate: " + pt.getHourlyRate()
                    };
                } else {
                    throw new IllegalArgumentException("Unsupported Employee subtype: " + emp.getClass().getName());
                }

                writer.writeNext(row);
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

   

public boolean updateEmployeeInFile(Employee updatedEmployee) {
    if (updatedEmployee == null || updatedEmployee.getId() == null) {
        return false;
    }

    Employee existing = searchEmployeeById(updatedEmployee.getId());
    if (existing == null) {
        return false;
    }

    int index = employeesStored.indexOf(existing);
    if (index == -1) {
        return false;
    }

    employeesStored.set(index, updatedEmployee);
    try {
        saveAllToCsv();
        return true;
    } catch (UncheckedIOException e) {
        employeesStored.set(index, existing);
        e.printStackTrace();
        return false;
    }
}

    public boolean removeEmployeeFromFile(Employee employeeToDelete) {
    if (employeeToDelete == null) {
        return false;
    }

    Employee target = searchEmployeeById(employeeToDelete.getId());
    if (target == null) {
        return false;
    }

    int indexToRemove = employeesStored.indexOf(target);
    if (indexToRemove == -1) {
        return false;
    }

    Employee removed = employeesStored.remove(indexToRemove);
    try {
        saveAllToCsv();
        return true;
    } catch (UncheckedIOException e) {
        employeesStored.add(indexToRemove, removed);
        e.printStackTrace();
        return false;
    }
}

    public boolean addEmployeeToFile(Employee newEmployee) {
    if (newEmployee == null || newEmployee.getId() == null) {
        return false;
    }

    String cleanId = newEmployee.getId().trim();
    if (cleanId.isEmpty() || searchEmployeeById(cleanId) != null) {
        return false;
    }

    employeesStored.add(newEmployee);
    try {
        saveAllToCsv();
        return true;
    } catch (UncheckedIOException e) {
        employeesStored.remove(employeesStored.size() - 1);
        e.printStackTrace();
        return false;
    }
}

  

  public Employee searchEmployeeById(String id) {
    for (Employee emp : employeesStored) {
        if (emp != null && emp.getId().equals(id) ) {
            return emp;
        }
    }
    return null;
}

public List<Employee> searchEmployeeByDepartment(Department targetDept) {
    List<Employee> matches = new ArrayList<>();
    if (targetDept == null) {
        return matches;
    }

    String targetName = targetDept.getName() == null
            ? ""
            : targetDept.getName().trim().toLowerCase(Locale.ROOT);

    for (Employee emp : employeesStored) {
        if (emp == null || emp.getDepartment() == null) {
            continue;
        }
        Department empDept = emp.getDepartment();
        boolean sameObjectOrId = empDept == targetDept || empDept.getId() == targetDept.getId();
        boolean sameName = !targetName.isEmpty()
                && empDept.getName() != null
                && empDept.getName().trim().toLowerCase(Locale.ROOT).equals(targetName);

        if (sameObjectOrId || sameName) {
            matches.add(emp);
        }
    }
    return matches;
}
    }
