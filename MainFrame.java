import com.company.ems.ui.DepartmentPanel;
import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    public static final String CARD_DASHBOARD = "DASHBOARD";
    public static final String CARD_MANAGE_DEPARTMENTS = "MANAGE_DEPARTMENTS";
    public static final String CARD_ADD_EMPLOYEE = "ADD_EMPLOYEE";
    public static final String CARD_SEARCH_EMPLOYEE = "SEARCH_EMPLOYEE";
    public static final String CARD_VIEW_EMPLOYEES = "VIEW_EMPLOYEES";
    public static final String CARD_UPDATE_EMPLOYEE = "SEARCH_UPDATE";
    public static final String CARD_DELETE_EMPLOYEE = "DELETE_EMPLOYEE";
    private final DepartmentManager depmanager;
    private final EmployeeManager manager;
    private final FileHandler fileHandler;
    private final CardLayout cardLayout;
    private final JPanel cardContainer;

    public MainFrame(EmployeeManager manager,DepartmentManager depmanager, FileHandler fileHandler) {
        this.manager = manager;
        this.depmanager=depmanager;
        this.fileHandler = fileHandler;
        cardLayout = new CardLayout();
        cardContainer = new JPanel(cardLayout);
        initFrame();
        initCards();
        showCard(CARD_DASHBOARD);
    }

    private void initFrame() {
        setTitle("Employee & Department Management System");
        setSize(950, 620);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
    }

    private void initCards() {
        DashboardPanel dashboardPanel = new DashboardPanel(this);
        AddEmployeePanel addEmployeePanel = new AddEmployeePanel(this, manager);
        ViewEmployeesPanel viewEmployeesPanel = new ViewEmployeesPanel(this, manager);
        UpdatePanel updatePanel = new UpdatePanel(this, manager);
        SearchPanel searchPanel = new SearchPanel(this, manager);
        DeletePanel deletePanel = new DeletePanel(this, manager);
        DepartmentPanel departmentPanel=new DepartmentPanel(this, depmanager);
        
        cardContainer.add(dashboardPanel, CARD_DASHBOARD);
        cardContainer.add(addEmployeePanel, CARD_ADD_EMPLOYEE);
        cardContainer.add(viewEmployeesPanel, CARD_VIEW_EMPLOYEES);
        cardContainer.add(updatePanel, CARD_UPDATE_EMPLOYEE);
        cardContainer.add(searchPanel, CARD_SEARCH_EMPLOYEE);
        cardContainer.add(deletePanel, CARD_DELETE_EMPLOYEE);
        cardContainer.add(departmentPanel,CARD_MANAGE_DEPARTMENTS);

        add(cardContainer, BorderLayout.CENTER);
    }

    public void showCard(String cardName) {
        cardLayout.show(cardContainer, cardName);
    }

    public void logout() {
        dispose();
        new LoginFrame(manager, fileHandler).setVisible(true);
    }
}
