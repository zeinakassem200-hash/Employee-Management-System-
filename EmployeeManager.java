import java.util.ArrayList;
import java.util.List;


public class EmployeeManager {

    private final EmployeeFileHandler employeeHandler;
    private final DepartmentFileHandler departmentHandler;

    public EmployeeManager() {
    this.employeeHandler = EmployeeFileHandler.getInstance();
    this.departmentHandler = DepartmentFileHandler.getInstance();
}

    // =====================  employees  =====================

    /** Adds and saves. False if null, duplicate ID, unknown department, or the file could not be saved. */
    public boolean addEmployee(Employee e) {
        if (e == null || !isIdUnique(e.getId())) return false;
        if (findDepartmentById(e.getDepartment().getId()) == null) return false;
        return employeeHandler.addEmployeeToFile(e);
    }

    /** Replaces the stored employee that has the same ID, and saves. False if that ID does not exist. */
    public boolean updateEmployee(Employee updated) {
        if (updated == null) return false;
        if (findDepartmentById(updated.getDepartment().getId()) == null) return false;
        return employeeHandler.updateEmployeeInFile(updated);
    }

    /** Deletes and saves. False if the ID was not found. */
    public boolean deleteEmployee(String id) {
        Employee target = searchEmployeeById(id);
        if (target == null) return false;
        return employeeHandler.removeEmployeeFromFile(target);
    }

    /** @return the employee with this ID, or null. */
    public Employee searchEmployeeById(String id) {
        if (id == null) return null;
        return employeeHandler.searchEmployeeById(id.trim());
    }

    /** Case-insensitive search by department name. Empty list when nothing matches. */
    public List<Employee> filterByDepartment(String departmentName) {
        Department dept = findDepartmentByName(departmentName);
        if (dept == null) return new ArrayList<>();
        return employeeHandler.searchEmployeeByDepartment(dept);
    }

    public boolean isIdUnique(String id) {
        return searchEmployeeById(id) == null;
    }

    /** Copy of the stored list, so outside code cannot change the real list directly. */
    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employeeHandler.getEmployeesStored());
    }

    // =====================  departments  =====================

    /** Adds and saves. False on duplicate ID, duplicate name (ignoring case) or save error. */
    public boolean addDepartment(Department d) {
        if (d == null) return false;
        return departmentHandler.addDepartment(d);
    }

    /** @return true if no existing department uses this ID or name, so it can be added. */
    public boolean isDepartmentValid(String id, String name) {
        if (id == null || id.trim().isEmpty() || name == null || name.trim().isEmpty()) return false;
        return findDepartmentById(id) == null && findDepartmentByName(name) == null;
    }

    public Department findDepartmentById(String id) {
        return departmentHandler.findDepartmentById(id);
    }

    public Department findDepartmentByName(String name) {
        return departmentHandler.findDepartmentByName(name);
    }

    public List<Department> getAllDepartments() {
        return new ArrayList<>(departmentHandler.getDepartmentsStored());
    }

    /** First run only: when there are no departments, create the five standard ones. */
    public void ensureDefaultDepartments() {
        if (!departmentHandler.getDepartmentsStored().isEmpty()) return;
        departmentHandler.addDepartment(new IT("1"));
        departmentHandler.addDepartment(new HumanResources("2"));
        departmentHandler.addDepartment(new Finance("3"));
        departmentHandler.addDepartment(new Marketing("4"));
        departmentHandler.addDepartment(new Sales("5"));
    }
}
