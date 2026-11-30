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

public class DepartmentFileHandler extends FileHandler {
    private static volatile DepartmentFileHandler instance;

    private String filePath = "departments.csv";
   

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

    
  

@Override
public void loadAll() {
    clearDepartments();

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
        // File does not exist yet; nothing to load.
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
        case "marketing" -> getDepartmentsStored().add(new Marketing(cleanId));
        case "humanresources" -> getDepartmentsStored().add(new HumanResources(cleanId));
        case "it" -> getDepartmentsStored().add(new IT(cleanId));
        case "finance" -> getDepartmentsStored().add(new Finance(cleanId));
        case "sales" -> getDepartmentsStored().add(new Sales(cleanId));
        default -> {

        }
    }
}

@Override
public void saveAllToCsv() {
    try (CSVWriter writer = new CSVWriter(new FileWriter(filePath))) {
        for (Department dept : getDepartmentsStored()) {
            if (dept == null) {
                continue;
            }
            writer.writeNext(new String[] {
                dept.getId(),
                dept.getName()
            });
        }
    } catch (IOException e) {
        throw new UncheckedIOException(e);
    }
}



  
public boolean removeDepartment(Department dept) {
    if (dept == null || dept.getId() == null) {
        return false;
    }

    Department target = findDepartmentById(dept.getId());
    int index = getDepartmentsStored().indexOf(target);
    if (index == -1) {
        return false;
    }

    Department removed = getDepartmentsStored().remove(index);
    try {
        saveAllToCsv();
        return true;
    } catch (UncheckedIOException e) {
        getDepartmentsStored().add(index, removed);
        e.printStackTrace();
        return false;
    }
}
   
  
public Department findDepartmentById(String id) {
    if (id == null) {
        return null;
    }

    String targetId = id.trim();
    if (targetId.isEmpty()) {
        return null;
    }

    for (Department dept : getDepartmentsStored()) {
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