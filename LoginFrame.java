// so my part is the full GUI of the system 
// which also handles the authentication of the employees signing in
// and adding new employees as well

// first: important imports
// to create the gui layout
import javax.swing.*;
import java.awt.*;

//create a subclass from the main class jframe
public class LoginFrame extends JFrame {
    //create objects from classes
    private final AuthService authService;
    private final EmployeeManager manager;
    private final FileHandler fileHandler;
    //add the fields for the name and password
    private final JTextField usernameField = new JTextField(16);//put size
    private final JPasswordField passwordField = new JPasswordField(16);

    //create the login panel, uses the objects createe
    public LoginFrame(EmployeeManager manager, FileHandler fileHandler) {
        this.authService = new AuthService();
        this.manager = manager;
        this.fileHandler = fileHandler;

        setTitle("EMS - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(380, 210);
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        //addinng all the components 
        // name password username
        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        JLabel title = new JLabel("Employee Management System", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 16));
        root.add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(2, 2, 8, 8));
        form.add(new JLabel("Username: "));
        form.add(usernameField);
        form.add(new JLabel("Password: "));
        form.add(passwordField);
        root.add(form, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton loginBtn = new JButton("Login");
        JButton exitBtn = new JButton("Exit");
        // checking the user's inputs 
        // to handle the cases
        loginBtn.addActionListener(e -> handleLogin());
        exitBtn.addActionListener(e -> System.exit(0));
        getRootPane().setDefaultButton(loginBtn);

        buttons.add(loginBtn);
        buttons.add(exitBtn);
        root.add(buttons, BorderLayout.SOUTH);

        setContentPane(root);
    }
    // for the login --- most of thesea re just built in functions 

    private void handleLogin() {
        String user = usernameField.getText();
        String pass = new String(passwordField.getPassword());
        if (authService.login(user, pass)) {
            DepartmentManager deptManager = new DepartmentManager(DepartmentFileHandler.getInstance());
            MainFrame mainFrame = new MainFrame(manager, deptManager, fileHandler);
            mainFrame.setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "invalid name or password", "Login failed", JOptionPane.ERROR_MESSAGE);
            passwordField.setText("");
            passwordField.requestFocusInWindow();
        }
    }
}