import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public abstract class FileHandler {
    private final static List<Department> departmentsStored = new ArrayList<>();

    public abstract void loadAll();

    public abstract void saveAllToCsv();
 protected boolean clearDepartments() {
        departmentsStored.clear();
        return true;
    }

    public boolean addDepartment(Department dept) {
  
    departmentsStored.add(dept);
    try {
        saveAllToCsv();
        return true;
    } catch (UncheckedIOException e) {
        departmentsStored.remove(departmentsStored.size() - 1);
        e.printStackTrace();
        return false;
    }}
    

    protected List<Department> getDepartmentsStored() {
        return departmentsStored;
    }

    public List<Department> getDepartmentsSnapshot() {
        return Collections.unmodifiableList(departmentsStored);
    }
  
    public Department findDepartmentByName(String rawName) {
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
}
