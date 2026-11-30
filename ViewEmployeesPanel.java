import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ViewEmployeesPanel extends JPanel {
    private MainFrame mainFrame;
    private EmployeeManager manager;
    private DefaultTableModel model;

    public ViewEmployeesPanel(MainFrame mainFrame, EmployeeManager manager) {
        this.mainFrame = mainFrame;
        this.manager = manager;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("View Employees");
        title.setFont(new Font("Arial", Font.BOLD, 20));

        JButton backButton = new JButton("Back to Dashboard");
        JButton refreshButton = new JButton("Refresh");
        backButton.addActionListener(e -> mainFrame.showCard(MainFrame.CARD_DASHBOARD));
        refreshButton.addActionListener(e -> refreshTable());

        JPanel top = new JPanel(new BorderLayout());
        top.add(title, BorderLayout.WEST);
        top.add(backButton, BorderLayout.EAST);

       String[] columns = {
    "ID", "Name", "Department", "Age", "Position", "Type",
    "Monthly Salary", "Monthly Bonus", "Hourly Rate", "Hours Worked", "Total Salary"
};

model = new DefaultTableModel(columns, 0) {
    @Override
    public boolean isCellEditable(int row, int column) {
        return false;
    }
};

        JTable table = new JTable(model);
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                refreshTable();
            }
        });
        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(refreshButton, BorderLayout.SOUTH);
         
        refreshTable();
        
    }

  public void refreshTable() {
    model.setRowCount(0);
    List<Employee> employees = manager.getAllEmployees();

    for (Employee emp : employees) {
        if (emp instanceof PartTimeEmployee pt) {
            model.addRow(new Object[]{
                pt.getId(),
                pt.getName(),
                pt.getDepartment().getName(),
                pt.getAge(),
                pt.getPosition(),
                pt.getType(),
                "Not Specified",
                "Not Specified",
                pt.getHourlyRate(),
                pt.getHoursWorked(),
                pt.calculateSalary()
            });
        } else if (emp instanceof FullTimeEmployee ft) {
            model.addRow(new Object[]{
                ft.getId(),
                ft.getName(),
                ft.getDepartment().getName(),
                ft.getAge(),
                ft.getPosition(),
                ft.getType(),
                ft.getMonthlySalary(),
                ft.getMonthlyBonus(),
                "Not specified",
                "Not specified",
                ft.calculateSalary()
            });
        }
    }
}
}
    