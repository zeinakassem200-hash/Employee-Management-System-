import javax.swing.SwingUtilities;

/** Entry point: loads the saved data from the CSV files, then opens the login window. */
public class Main1 {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AppStartUp.initialize("employees.csv", "departments.csv");

            EmployeeManager manager = new EmployeeManager();
            manager.ensureDefaultDepartments();

            new LoginFrame(manager, EmployeeFileHandler.getInstance()).setVisible(true);
        });
    }
}
