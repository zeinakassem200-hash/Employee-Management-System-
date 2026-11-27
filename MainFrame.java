
import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    public static final String CARD_DASHBOARD = "DASHBOARD";
    public static final String CARD_MANAGE_DEPARTMENTS = "MANAGE_DEPARTMENTS";
    public static final String CARD_ADD_EMPLOYEE = "ADD_EMPLOYEE";
    public static final String CARD_SEARCH_EMPLOYEE = "SEARCH_EMPLOYEE";
    public static final String CARD_VIEW_EMPLOYEES = "VIEW_EMPLOYEES";
    public static final String CARD_UPDATE_EMPLOYEE = "SEARCH_UPDATE";

    private final EmployeeManager manager;
    private final FileHandler fileHandler;
    private final CardLayout cardLayout;
    private final JPanel cardContainer;

    public MainFrame(EmployeeManager manager, FileHandler fileHandler) {
        this.manager = manager;
        this.fileHandler = fileHandler;
        this.cardLayout = new CardLayout();
        this.cardContainer = new JPanel(cardLayout);

        initFrame();
        initCards();
        showCard(CARD_DASHBOARD);
    } 

    private void initFrame() {
        setTitle("Employee & Department Management System");
        setSize(950, 620);
        setLocationRelativeTo(null); // Center on screen
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
    }

    private void initCards() {

        DashboardPanel dashboardPanel = new DashboardPanel(this);
        DepartmentPanel departmentPanel = new DepartmentPanel(this, manager);
        AddEmployeePanel addEmployeePanel = new AddEmployeePanel(this, manager);
        ViewEmployeesPanel viewEmployeesPanel = new ViewEmployeesPanel(this, manager);
        UpdatePanel UpdatePanel = new UpdatePanel(this, manager); 
        SearchPanel searchpanel=new SearchPanel(this,manager);

        cardContainer.add(searchpanel,CARD_SEARCH_EMPLOYEE);
        cardContainer.add(dashboardPanel, CARD_DASHBOARD);
        cardContainer.add(departmentPanel, CARD_MANAGE_DEPARTMENTS);
        cardContainer.add(addEmployeePanel, CARD_ADD_EMPLOYEE);
        cardContainer.add(viewEmployeesPanel, CARD_VIEW_EMPLOYEES);
        cardContainer.add(UpdatePanel, CARD_UPDATE_EMPLOYEE);

        add(cardContainer, BorderLayout.CENTER);
    } 
    public void showCard(String cardName) {
        cardLayout.show(cardContainer, cardName);
    }

    public void  logout() {
        dispose(); // Close MainFrame
        new LoginFrame(manager, fileHandler).setVisible(true); // Reopen LoginFrame
    }


}