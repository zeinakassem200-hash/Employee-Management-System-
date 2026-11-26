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

public class DepartmentFileHandler implements FileHandler {
    private static volatile DepartmentFileHandler instance;

    private String filePath = "departments.csv";
    private final List<Department> departmentsStored = new ArrayList<>();

    private DepartmentFileHandler() {
    }

    public static DepartmentFileHandler getInstance() {
        if (instance == null) {
            synchronized (DepartmentFileHandler.class) {
                if (instance == null) {
                    instance = new DepartmentFileHandler();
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

    public List<Department> getDepartmentsStored() {
        return departmentsStored;
    }

  

@Override
public void loadAll() {
    departmentsStored.clear();

    Path path = Path.of(filePath);
    if (!Files.exists(path)) {
        return;
    }

    try (CSVReader reader = new CSVReader(new FileReader(path.toFile()))) {
        String[] row;
        while ((row = reader.readNext()) != null) {
            if (row.length < 2 || row[0] == null || row[1] == null) {
                continue;
            }

            String deptId = row[0].trim();
            String deptName = row[1].trim();
            createDepartment(deptName, deptId);
        }
    } catch (FileNotFoundException e) {

    } catch (IOException | CsvValidationException e) {
        System.err.println("Failed to load departments CSV: " + e.getMessage());
    }
}

private void createDepartment(String name, String id) {
    if (name == null || id == null) {
        return;
    }

    String cleanId = id.trim();
    String key = name.trim().toLowerCase(Locale.ROOT);
    if (cleanId.isEmpty()) {
        return;
    }

    switch (key) {
        case "marketing" -> departmentsStored.add(new Marketing(cleanId));
        case "humanresources" -> departmentsStored.add(new HumanResources(cleanId));
        case "it" -> departmentsStored.add(new IT(cleanId));
        case "finance" -> departmentsStored.add(new Finance(cleanId));
        case "sales" -> departmentsStored.add(new Sales(cleanId));
        default -> {

        }
    }
}

@Override
public void saveAll() {
    try (CSVWriter writer = new CSVWriter(new FileWriter(filePath))) {
        for (Department dept : departmentsStored) {
            writer.writeNext(new String[] {
                dept.getId(),
                dept.getName()
            });
        }
    } catch (IOException e) {
        throw new UncheckedIOException(e);
    }
}

public boolean addDepartment(Department dept) {
    if (dept == null || dept.getId() == null || dept.getName() == null) {
        return false;
    }

    String newId = dept.getId().trim();
    String newNameLower = dept.getName().trim().toLowerCase(Locale.ROOT);
    if (newId.isEmpty() || newNameLower.isEmpty()) {
        return false;
    }

    Department existingByName = findDepartmentByName(newNameLower);
    Department existingById = findDepartmentById(newId);

    if (existingById != null || existingByName != null) {
        return false;
    }

    departmentsStored.add(dept);
    try {
        saveAll();
        return true;
    } catch (UncheckedIOException e) {
        departmentsStored.remove(departmentsStored.size() - 1);
        e.printStackTrace();
        return false;
    }
}
  
 public boolean removeDepartment(Department dept) {
    if (dept == null) {
        return false;
    }

    Department target = findDepartmentById(dept.getId());
    if (target == null) {
        target = findDepartmentByName(dept.getName());
    }
    if (target == null) {
        return false;
    }

    int index = departmentsStored.indexOf(target);
    if (index == -1) {
        return false;
    }

    Department removed = departmentsStored.remove(index);
    try {
        saveAll();
        return true;
    } catch (UncheckedIOException e) {
        departmentsStored.add(index, removed);
        e.printStackTrace();
        return false;
    }
}
   Department findDepartmentByName(String rawName) {
    if (rawName == null) {
        return null;
    }
    String target = rawName.trim().toLowerCase(Locale.ROOT);
    if (target.isEmpty()) {
        return null;
    }
    for (Department dept : departmentsStored) {
        if (dept != null && dept.getName() != null
                && dept.getName().trim().toLowerCase(Locale.ROOT).equals(target)) {
            return dept;
        }
    }
    return null;
}  
public Department findDepartmentById(String id) {
    if (id == null) {
        return null;
    }

    String targetId = id.trim();
    if (targetId.isEmpty()) {
        return null;
    }

    for (Department dept : departmentsStored) {
        if (dept == null || dept.getId() == null) {
            continue;
        }
        if (dept.getId().trim().equalsIgnoreCase(targetId)) {
            return dept;
        }
    }

    return null;
}
}