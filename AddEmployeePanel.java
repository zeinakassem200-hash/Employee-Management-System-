import java.awt.*;
import java.util.List;
import javax.swing.*;

public class AddEmployeePanel extends JPanel {
    //ties the gui to the backend logic
    // check for taken id's
    private final MainFrame mainFrame;
    private final EmployeeManager manager;
    private final DepartmentManager managerdept;
    

    // adding the places for fields
    // id name age
    // departement ,position
    // role type
    private final JTextField idField = new JTextField(15);
    private final JTextField nameField = new JTextField(15);
    private final JTextField ageField = new JTextField(15);
    private final JComboBox<Department> deptCombo = new JComboBox<>();
    private final JTextField positionField = new JTextField(15);
    private final JComboBox<String> typeCombo = new JComboBox<>(new String[]{"Full-Time", "Part-Time"});

    final CardLayout salaryCardLayout = new CardLayout();
    private final JPanel salaryContainer = new JPanel(salaryCardLayout);

    private final JTextField basicSalaryField = new JTextField(15);
    private final JTextField bonusField = new JTextField(15);
    private final JTextField hourlyRateField = new JTextField(15);
    private final JTextField hoursWorkedField = new JTextField(15);

    public AddEmployeePanel(MainFrame mainFrame, EmployeeManager manager , DepartmentManager managerdept) {
        this.mainFrame = mainFrame;
        this.manager = manager;
        this.managerdept=managerdept;
        setLayout(new BorderLayout(12, 12));
        setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        initComponents();
        refreshDepartments();
        updateSalaryFields();
        addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentShown(java.awt.event.ComponentEvent e) {
                refreshDepartments();
            }
        });
    }

    //create the needed methods here

    private void initComponents() {
        JPanel topPanel = new JPanel(new BorderLayout());
        JLabel heading = new JLabel("Add New Employee");
        heading.setFont(new Font("SansSerif", Font.BOLD, 18));
        JButton backButton = new JButton("Back to Dashboard");
        backButton.addActionListener(e -> mainFrame.showCard(MainFrame.CARD_DASHBOARD));
        topPanel.add(heading, BorderLayout.WEST);
        topPanel.add(backButton, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        JPanel commonForm = new JPanel(new GridLayout(6, 2, 8, 8));
        commonForm.add(new JLabel("Employee ID: "));
        commonForm.add(idField);

        commonForm.add(new JLabel("Full name: "));
        commonForm.add(nameField);

        commonForm.add(new JLabel("Age: "));
        commonForm.add(ageField);

        commonForm.add(new JLabel("Department: "));
        commonForm.add(deptCombo);

        commonForm.add(new JLabel("Position:"));
        commonForm.add(positionField);

        commonForm.add(new JLabel("Employee Type:"));
        commonForm.add(typeCombo);

        centerPanel.add(commonForm, BorderLayout.NORTH);

        //created a panel for the full time
        JPanel fullTimePanel = new JPanel(new GridLayout(2, 2, 8, 8));
        fullTimePanel.setBorder(BorderFactory.createTitledBorder("Full time salary details"));
        fullTimePanel.add(new JLabel("Basic Monthly Salary (EGP):"));
        fullTimePanel.add(basicSalaryField);
        fullTimePanel.add(new JLabel("Monthly Bonus (EGP):"));
        fullTimePanel.add(bonusField);

        // panel for the part time
        JPanel partTimePanel = new JPanel(new GridLayout(2, 2, 8, 8));
        partTimePanel.setBorder(BorderFactory.createTitledBorder("Part-Time Salary Details"));
        partTimePanel.add(new JLabel("Hourly Rate (EGP):"));
        partTimePanel.add(hourlyRateField);
        partTimePanel.add(new JLabel("Hours Worked / Month:"));
        partTimePanel.add(hoursWorkedField);

        salaryContainer.add(fullTimePanel, "Full-Time");
        salaryContainer.add(partTimePanel, "Part-Time");
        centerPanel.add(salaryContainer, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);
        typeCombo.addActionListener(e -> updateSalaryFields());

        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton clearBtn = new JButton("Clear");
        JButton saveBtn = new JButton("Save Employee");
        clearBtn.addActionListener(e -> clearForm());
        saveBtn.addActionListener(e -> handleSaveEmployee());

        actionPanel.add(clearBtn);
        actionPanel.add(saveBtn);
        add(actionPanel, BorderLayout.SOUTH);
    }

    public void refreshDepartments() {
        Department selected = (Department) deptCombo.getSelectedItem();
        deptCombo.removeAllItems();
        List<Department> depts = managerdept.getDepartments();
        for (Department d : depts) {
            deptCombo.addItem(d);
        }

        if (selected != null) {
            for (int i = 0; i < deptCombo.getItemCount(); i++) {
                if (deptCombo.getItemAt(i).getId().equals(selected.getId())) {
                    deptCombo.setSelectedIndex(i);
                    break;
                }
            }
        }
    }

    private void updateSalaryFields() {
        String selectedType = (String) typeCombo.getSelectedItem();
        if ("Part-Time".equals(selectedType)) {
            basicSalaryField.setText("");
            bonusField.setText("");
            salaryCardLayout.show(salaryContainer, "Part-Time");
        } else {
            hourlyRateField.setText("");
            hoursWorkedField.setText("");
            salaryCardLayout.show(salaryContainer, "Full-Time");
        }
    }

    private void handleSaveEmployee() {
        String idText = idField.getText().trim();
        String nameText = nameField.getText().trim();
        String ageText = ageField.getText().trim();
        String positionText = positionField.getText().trim();
        Department selectedDept = (Department) deptCombo.getSelectedItem();
        String selectedType = (String) typeCombo.getSelectedItem();

        //checking for valid entries from the user/admin
        // before saving to the file

        //checking for null entries
        if (idText.isEmpty() || nameText.isEmpty() || ageText.isEmpty() || positionText.isEmpty()) {
            showError("All fields must be filled out");
            return;
        }

        if (!idText.matches("\\d+")) {
            showError("Employee ID must be a valid integer.");
            return;
        }

        //from the combo box checking for null
        if (selectedDept == null || selectedDept.getName() == null || selectedDept.getName().isBlank()) {
            showError("please select a valid department option");
            return;
        }

        // handling the age errors
        int age;
        //using the exceptions class to try and catch
        try {
            age = Integer.parseInt(ageText);
        } catch (NumberFormatException ex) {
            showError("Employee's age should be a valid integer");
            return;
        }

        if (age <= 0) {
            showError("age should be a positive int");
            return;
        }
        if (!manager.isIdUnique(idText)) {
            showError("an employee with this id already exists!!");
            return;
        }

        Employee newEmployee;
        if ("Full-Time".equals(selectedType)) {
            double basicSalary;
            double bonus;
            try {
                basicSalary = Double.parseDouble(basicSalaryField.getText().trim());
                bonus = Double.parseDouble(bonusField.getText().trim());
            } catch (NumberFormatException ex) {
                showError("salary and bonus should be valid double number");
                return;
            }
            if (basicSalary < 0 || bonus < 0) {
                showError("Basic salary and bonus must be non-negative.");
                return;
            }
            newEmployee = new FullTimeEmployee(
                    idText, nameText, selectedDept, age, positionText, basicSalary, bonus
            );
        } else if ("Part-Time".equals(selectedType)) {
            double hourlyRate;
            double hoursWorked;
            try {
                hourlyRate = Double.parseDouble(hourlyRateField.getText().trim());
                hoursWorked = Double.parseDouble(hoursWorkedField.getText().trim());
            } catch (NumberFormatException ex) {
                showError("Hourly rate and hours worked must be valid numbers.");
                return;
            }
            if (hourlyRate < 0 || hoursWorked < 0) {
                showError("Hourly rate and hours worked must be non-negative.");
                return;
            }
            newEmployee = new PartTimeEmployee(
                    idText, nameText, selectedDept, age, positionText, hourlyRate, hoursWorked
            );
        } else {
            showError("Unsupported employee type selected.");
            return;
        }

        if (!manager.addEmployee(newEmployee)) {
            showError("Could not add employee. Please check that the ID is unique and save succeeded.");
            return;
        }

        JOptionPane.showMessageDialog(
                this,
                "Employee added successfully!",
                "Success",
                JOptionPane.INFORMATION_MESSAGE
        );
        clearForm();
    }

    private void clearForm() {
        idField.setText("");
        nameField.setText("");
        ageField.setText("");
        positionField.setText("");
        basicSalaryField.setText("");
        bonusField.setText("");
        hourlyRateField.setText("");
        hoursWorkedField.setText("");
        if (deptCombo.getItemCount() > 0) {
            deptCombo.setSelectedIndex(0);
        }
        typeCombo.setSelectedIndex(0);
        updateSalaryFields();
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Validation Error", JOptionPane.ERROR_MESSAGE);
    }
}