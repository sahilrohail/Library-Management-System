package Library;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class StudentFrame extends JFrame {
    private Library library;
    private DashboardFrame dashboard;
    private JTextField txtId, txtName, txtEmail, txtPhone;
    private JTable table;
    private DefaultTableModel tableModel;

    public StudentFrame(Library library, DashboardFrame dashboard) {
        this.library = library;
        this.dashboard = dashboard;

        setTitle("Student Management");
        setSize(820, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 8));
        formPanel.setBorder(BorderFactory.createTitledBorder("Student Registration & Details"));

        formPanel.add(new JLabel("Student ID:"));
        txtId = new JTextField();
        formPanel.add(txtId);

        formPanel.add(new JLabel("Student Name:"));
        txtName = new JTextField();
        formPanel.add(txtName);

        formPanel.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        formPanel.add(txtEmail);

        formPanel.add(new JLabel("Phone Number:"));
        txtPhone = new JTextField();
        formPanel.add(txtPhone);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 8));
        JButton btnRegister = new JButton("Register Student");
        JButton btnUpdate = new JButton("Update Student");
        JButton btnSearch = new JButton("Search Student");
        JButton btnDeactivate = new JButton("Deactivate Membership");
        JButton btnReactivate = new JButton("Reactivate Membership");
        JButton btnShowAll = new JButton("Display All");

        btnRegister.addActionListener(e -> registerStudent());
        btnUpdate.addActionListener(e -> updateStudent());
        btnSearch.addActionListener(e -> searchStudent());
        btnDeactivate.addActionListener(e -> changeStatus(false));
        btnReactivate.addActionListener(e -> changeStatus(true));
        btnShowAll.addActionListener(e -> loadTableData(library.getStudents()));

        btnPanel.add(btnRegister);
        btnPanel.add(btnUpdate);
        btnPanel.add(btnSearch);
        btnPanel.add(btnDeactivate);
        btnPanel.add(btnReactivate);
        btnPanel.add(btnShowAll);

        JPanel topContainer = new JPanel(new BorderLayout());
        topContainer.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        topContainer.add(formPanel, BorderLayout.CENTER);
        topContainer.add(btnPanel, BorderLayout.SOUTH);
        add(topContainer, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(new String[]{"Student ID", "Name", "Email", "Phone", "Role", "Membership Status"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(tableModel);
        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                txtId.setText(tableModel.getValueAt(row, 0).toString());
                txtName.setText(tableModel.getValueAt(row, 1).toString());
                txtEmail.setText(tableModel.getValueAt(row, 2).toString());
                txtPhone.setText(tableModel.getValueAt(row, 3).toString());
            }
        });

        add(new JScrollPane(table), BorderLayout.CENTER);
        loadTableData(library.getStudents());
    }

    private void loadTableData(ArrayList<Student> list) {
        tableModel.setRowCount(0);
        for (Student s : list) {
            tableModel.addRow(new Object[]{
                s.getId(),
                s.getName(),
                s.getEmail(),
                s.getPhoneNumber(),
                s.displayRole(),
                s.isActive() ? "Active" : "Inactive"
            });
        }
        if (dashboard != null) dashboard.refreshStats();
    }

    private void registerStudent() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            String res = library.registerStudent(id, txtName.getText(), txtEmail.getText(), txtPhone.getText());
            if (res.equals("SUCCESS")) {
                JOptionPane.showMessageDialog(this, "Student registered successfully!");
                loadTableData(library.getStudents());
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, res, "Validation Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Student ID must be a valid number.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateStudent() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            String res = library.updateStudent(id, txtName.getText(), txtEmail.getText(), txtPhone.getText());
            if (res.equals("SUCCESS")) {
                JOptionPane.showMessageDialog(this, "Student updated successfully!");
                loadTableData(library.getStudents());
            } else {
                JOptionPane.showMessageDialog(this, res, "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Student ID must be a valid number.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void searchStudent() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            Student s = library.searchStudent(id);
            if (s != null) {
                ArrayList<Student> list = new ArrayList<>();
                list.add(s);
                loadTableData(list);
            } else {
                JOptionPane.showMessageDialog(this, "Student ID not found.", "Not Found", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid numeric Student ID to search.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void changeStatus(boolean active) {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            String res = library.toggleStudentStatus(id, active);
            if (res.equals("SUCCESS")) {
                JOptionPane.showMessageDialog(this, "Membership " + (active ? "reactivated!" : "deactivated!"));
                loadTableData(library.getStudents());
            } else {
                JOptionPane.showMessageDialog(this, res, "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid numeric Student ID.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearFields() {
        txtId.setText("");
        txtName.setText("");
        txtEmail.setText("");
        txtPhone.setText("");
    }
}