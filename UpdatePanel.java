import java.awt.*;
import javax.swing.*;

public class UpdatePanel extends JPanel {
    private MainFrame mainFrame;
    private EmployeeManager manager;

    private JTextField idField, nameField, ageField, positionField, salaryField, extraField;
    private JComboBox<Department> departmentBox;
    private Employee currentEmployee;

    public UpdatePanel(MainFrame mainFrame, EmployeeManager manager) {
        this.mainFrame = mainFrame;
        this.manager = manager;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Update Employee");
        title.setFont(new Font("Arial", Font.BOLD, 20));

        JButton backButton = new JButton("Back to Dashboard");
        backButton.addActionListener(e -> mainFrame.showCard(MainFrame.CARD_DASHBOARD));

        JPanel top = new JPanel(new BorderLayout());
        top.add(title, BorderLayout.WEST);
        top.add(backButton, BorderLayout.EAST);

        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));

        idField = new JTextField();
        idField.setEditable(true);
        nameField = new JTextField();
        ageField = new JTextField();
        positionField = new JTextField();
        salaryField = new JTextField();
        extraField = new JTextField();
        departmentBox = new JComboBox<>();

        departmentBox.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value,
                    int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Department) {
                    setText(((Department) value).getName());
                }
                return this;
            }
        });

        JButton searchButton = new JButton("Search");
        JButton updateButton = new JButton("Update");

        form.add(new JLabel("Employee ID:"));
        form.add(idField);
        form.add(new JLabel("Search by ID:"));
        form.add(searchButton);
        form.add(new JLabel("Name:"));
        form.add(nameField);
        form.add(new JLabel("Age:"));
        form.add(ageField);
        form.add(new JLabel("Position:"));
        form.add(positionField);
        form.add(new JLabel("Department:"));
        form.add(departmentBox);
        form.add(new JLabel("Salary / Hourly Rate:"));
        form.add(salaryField);
        form.add(new JLabel("Bonus / Hours Worked:"));
        form.add(extraField);
        form.add(new JLabel(""));
        form.add(updateButton);

        searchButton.addActionListener(e -> searchEmployee());
        updateButton.addActionListener(e -> updateEmployee());

        add(top, BorderLayout.NORTH);
        add(form, BorderLayout.CENTER);
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        ageField.setText("");
        positionField.setText("");
        salaryField.setText("");
        extraField.setText("");
        departmentBox.removeAllItems();
        currentEmployee = null;
        idField.requestFocusInWindow();
    }

    private void searchEmployee() {
        String id = idField.getText().trim();

        if (id.isEmpty()) {
            String input = JOptionPane.showInputDialog(this, "Enter Employee ID:");
            if (input == null || input.trim().isEmpty()) return;
            id = input.trim();
        }

        currentEmployee = manager.searchEmployeeById(id);

        if (currentEmployee == null) {
            JOptionPane.showMessageDialog(this, "Employee not found.");
            return;
        }

        idField.setText(currentEmployee.getId());
        nameField.setText(currentEmployee.getName());
        ageField.setText(String.valueOf(currentEmployee.getAge()));
        positionField.setText(currentEmployee.getPosition());

        departmentBox.removeAllItems();
        for (Department dept : manager.getAllDepartments()) {
            departmentBox.addItem(dept);
        }

        for (int i = 0; i < departmentBox.getItemCount(); i++) {
            if (departmentBox.getItemAt(i).getId().equals(currentEmployee.getDepartment().getId())) {
                departmentBox.setSelectedIndex(i);
                break;
            }
        }

        if (currentEmployee instanceof FullTimeEmployee) {
            FullTimeEmployee emp = (FullTimeEmployee) currentEmployee;
            salaryField.setText(String.valueOf(emp.getMonthlySalary()));
            extraField.setText(String.valueOf(emp.getMonthlyBonus()));
        } else if (currentEmployee instanceof PartTimeEmployee) {
            PartTimeEmployee emp = (PartTimeEmployee) currentEmployee;
            salaryField.setText(String.valueOf(emp.getHourlyRate()));
            extraField.setText(String.valueOf(emp.getHoursWorked()));
        }
    }

    private void updateEmployee() {
        if (currentEmployee == null) {
            JOptionPane.showMessageDialog(this, "Please search for an employee first.");
            return;
        }

        try {
            String name = nameField.getText().trim();
            int age = Integer.parseInt(ageField.getText().trim());
            String position = positionField.getText().trim();
            Department department = (Department) departmentBox.getSelectedItem();

            if (department == null) {
                JOptionPane.showMessageDialog(this, "Please select a department.");
                return;
            }

            double salary = Double.parseDouble(salaryField.getText().trim());
            double extra = Double.parseDouble(extraField.getText().trim());

            Employee updated;

            if (currentEmployee instanceof FullTimeEmployee) {
                updated = new FullTimeEmployee(currentEmployee.getId(), name, department,
                        age, position, salary, extra);
            } else {
                updated = new PartTimeEmployee(currentEmployee.getId(), name, department,
                        age, position, salary, extra);
            }

            if (manager.updateEmployee(updated)) {
                JOptionPane.showMessageDialog(this, "Employee updated successfully.");
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Could not update employee.");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers.");
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
}