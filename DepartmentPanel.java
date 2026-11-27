package com.company.ems.ui;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class DepartmentPanel extends JPanel {

    private final MainFrame mainFrame;
    private final DepartmentManager manager;

    private final JTextField idField = new JTextField(12);
    private final JTextField nameField = new JTextField(18);
    private final DefaultListModel<String> listModel = new DefaultListModel<>();
    private final JList<String> departmentList = new JList<>(listModel);

    public DepartmentPanel(MainFrame mainFrame, DepartmentManager manager) {
        this.mainFrame = mainFrame;
        this.manager = manager;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        add(buildTopBar(), BorderLayout.NORTH);
        add(buildFormPanel(), BorderLayout.WEST);
        add(buildListPanel(), BorderLayout.CENTER);

        refreshDepartments();
    }

    private JPanel buildTopBar() {
        JPanel topBar = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel("Departments");
        titleLabel.setFont(titleLabel.getFont().deriveFont(Font.BOLD, 18f));

        JButton backButton = new JButton("Back to Dashboard");
        backButton.addActionListener(e -> mainFrame.showCard(MainFrame.CARD_DASHBOARD));

        topBar.add(titleLabel, BorderLayout.WEST);
        topBar.add(backButton, BorderLayout.EAST);
        return topBar;
    }

    private JPanel buildFormPanel() {
        JPanel form = new JPanel(new GridLayout(0, 1, 6, 6));
        form.setBorder(BorderFactory.createTitledBorder("Add Department"));

        JButton addButton = new JButton("Add Department");
        addButton.addActionListener(e -> handleAddDepartment());

        form.add(new JLabel("Department ID:"));
        form.add(idField);
        form.add(new JLabel("Department Name:"));
        form.add(nameField);
        form.add(addButton);

        return form;
    }

    private JPanel buildListPanel() {
        JPanel panel = new JPanel(new BorderLayout(6, 6));
        panel.setBorder(BorderFactory.createTitledBorder("Existing Departments"));
        panel.add(new JScrollPane(departmentList), BorderLayout.CENTER);
        return panel;
    }

    private void handleAddDepartment() {
        String id = idField.getText() == null ? "" : idField.getText().trim();
        String name = nameField.getText() == null ? "" : nameField.getText().trim();

        if (id.isEmpty() || name.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter both a Department ID and a Department Name.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (manager.findDepartmentById(id) != null || manager.findDepartmentByName(name) != null) {
            JOptionPane.showMessageDialog(this,
                    "A department with that ID or name already exists.",
                    "Duplicate Department",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        Department newDept = new Department(id, name);
        boolean added = manager.addDepartment(newDept);
        if (added) {
            idField.setText("");
            nameField.setText("");
            refreshDepartments();
            JOptionPane.showMessageDialog(this,
                    "Department added successfully.",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Could not save department. Please check file permissions or logs.",
                    "Save Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

public void refreshDepartments() {
    listModel.clear();
    List<Department> departments = manager.getDepartments();
    if (departments == null) {
        return;
    }
    for (Department dept : departments) {
        if (dept != null) {
            listModel.addElement(dept.getId() + " - " + dept.getName());
        }
    }
}
}