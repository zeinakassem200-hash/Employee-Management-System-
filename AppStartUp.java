
public class AppStartUp {
    public static void initialize(String employeesCsvPath, String departmentsCsvPath) {
        EmployeeFileHandler empHandler = EmployeeFileHandler.getInstance();
        if (employeesCsvPath != null && !employeesCsvPath.isBlank()) {
            empHandler.setFilePath(employeesCsvPath);
        }
        empHandler.loadAll();

        if (departmentsCsvPath != null && !departmentsCsvPath.isBlank()) {
            DepartmentFileHandler deptHandler = DepartmentFileHandler.getInstance();
            deptHandler.setFilePath(departmentsCsvPath);
            deptHandler.loadAll();
        }
    }
     
    
}