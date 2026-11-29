import javax.swing.*;
import java.awt.*;

public class SearchPanel extends JPanel {
    private MainFrame mainFrame;
    private EmployeeManager manager;
    private JTextField idField;
    private JTextArea resultArea;

    public SearchPanel(MainFrame mainFrame, EmployeeManager manager) {
        this.mainFrame = mainFrame;
        this.manager = manager;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Search Employee");
        title.setFont(new Font("Arial", Font.BOLD, 20));

        JButton backButton = new JButton("Back to Dashboard");
        backButton.addActionListener(e -> mainFrame.showCard(MainFrame.CARD_DASHBOARD));

        JPanel top = new JPanel(new BorderLayout());
        top.add(title, BorderLayout.WEST);
        top.add(backButton, BorderLayout.EAST);

        idField = new JTextField(15);
        JButton searchButton = new JButton("Search");

        JPanel searchForm = new JPanel();
        searchForm.add(new JLabel("Employee ID:"));
        searchForm.add(idField);
        searchForm.add(searchButton);

        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Arial", Font.PLAIN, 15));

        searchButton.addActionListener(e -> searchEmployee());

        JPanel center = new JPanel(new BorderLayout(10, 10));
        center.add(searchForm, BorderLayout.NORTH);
        center.add(new JScrollPane(resultArea), BorderLayout.CENTER);

        add(top, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);
    }

    private void searchEmployee() {
        String id = idField.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter employee ID.");
            return;
        }

        Employee emp = manager.searchEmployeeById(id);

        if (emp == null) {
            resultArea.setText("Employee not found.");
            return;
        }

        resultArea.setText(
            "Employee Information\n\n" +
            "ID: " + emp.getId() + "\n" +
            "Name: " + emp.getName() + "\n" +
            "Department: " + emp.getDepartment().getName() + "\n" +
            "Age: " + emp.getAge() + "\n" +
            "Position: " + emp.getPosition() + "\n" +
            "Type: " + emp.getType() + "\n" +
            "Salary: " + emp.calculateSalary()
        );
    }
}
