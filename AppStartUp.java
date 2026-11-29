public class AppStartUp {
    public static void initialize(String employeesCsvPath, String departmentsCsvPath) {
        if (departmentsCsvPath != null && !departmentsCsvPath.isBlank()) {
            DepartmentFileHandler deptHandler = DepartmentFileHandler.getInstance();
            deptHandler.setFilePath(departmentsCsvPath);
            deptHandler.loadAll();
        }

        if (employeesCsvPath != null && !employeesCsvPath.isBlank()) {
            EmployeeFileHandler empHandler = EmployeeFileHandler.getInstance();
            empHandler.setFilePath(employeesCsvPath);
            empHandler.loadAll();
        }
    }
}