package Library;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class IssueReturnFrame extends JFrame {
    private Library library;
    private DashboardFrame dashboard;
    private JTextField txtBookId, txtStudentId, txtIssueDate, txtReturnDate;
    private JLabel lblStatus;

    public IssueReturnFrame(Library library, DashboardFrame dashboard) {
        this.library = library;
        this.dashboard = dashboard;

        setTitle("Issue & Return Management");
        setSize(520, 360);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 12));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 25, 10, 25));

        formPanel.add(new JLabel("Book ID:"));
        txtBookId = new JTextField();
        formPanel.add(txtBookId);

        formPanel.add(new JLabel("Student ID (Required for Issue):"));
        txtStudentId = new JTextField();
        formPanel.add(txtStudentId);

        formPanel.add(new JLabel("Issue Date (YYYY-MM-DD):"));
        txtIssueDate = new JTextField(LocalDate.now().toString());
        formPanel.add(txtIssueDate);

        formPanel.add(new JLabel("Return Date (YYYY-MM-DD):"));
        txtReturnDate = new JTextField(LocalDate.now().toString());
        formPanel.add(txtReturnDate);

        add(formPanel, BorderLayout.CENTER);

        JPanel southPanel = new JPanel(new BorderLayout(5, 10));
        southPanel.setBorder(BorderFactory.createEmptyBorder(5, 25, 20, 25));

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        JButton btnIssue = new JButton("Issue Book");
        JButton btnReturn = new JButton("Return Book");

        btnIssue.addActionListener(e -> handleIssue());
        btnReturn.addActionListener(e -> handleReturn());

        btnPanel.add(btnIssue);
        btnPanel.add(btnReturn);

        lblStatus = new JLabel("Transaction Status: Ready", SwingConstants.CENTER);
        lblStatus.setFont(new Font("SansSerif", Font.BOLD, 13));
        lblStatus.setForeground(new Color(33, 64, 95));

        southPanel.add(btnPanel, BorderLayout.NORTH);
        southPanel.add(lblStatus, BorderLayout.SOUTH);
        add(southPanel, BorderLayout.SOUTH);
    }

    private void handleIssue() {
        try {
            int bookId = Integer.parseInt(txtBookId.getText().trim());
            int studentId = Integer.parseInt(txtStudentId.getText().trim());
            LocalDate issueDate = LocalDate.parse(txtIssueDate.getText().trim());

            String res = library.issueBook(bookId, studentId, issueDate);
            if (res.equals("SUCCESS")) {
                String msg = "Book #" + bookId + " issued to Student #" + studentId + " (Due: " + issueDate.plusDays(14) + ")";
                lblStatus.setText("Status: " + msg);
                JOptionPane.showMessageDialog(this, msg, "Issue Successful", JOptionPane.INFORMATION_MESSAGE);
                if (dashboard != null) dashboard.refreshStats();
            } else {
                lblStatus.setText("Status: " + res);
                JOptionPane.showMessageDialog(this, res, "Issue Rejected", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Book ID and Student ID must be valid integers.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Invalid date format. Use YYYY-MM-DD.", "Date Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleReturn() {
        try {
            int bookId = Integer.parseInt(txtBookId.getText().trim());
            LocalDate returnDate = LocalDate.parse(txtReturnDate.getText().trim());

            String res = library.returnBook(bookId, returnDate);
            if (res.equals("SUCCESS")) {
                String msg = "Book #" + bookId + " returned on time. Fine: Rs. 0.00";
                lblStatus.setText("Status: " + msg);
                JOptionPane.showMessageDialog(this, msg, "Return Successful", JOptionPane.INFORMATION_MESSAGE);
                if (dashboard != null) dashboard.refreshStats();
            } else if (res.startsWith("SUCCESS_FINE:")) {
                String fine = res.split(":")[1];
                String msg = "Book #" + bookId + " returned LATE! Late Fine: Rs. " + fine;
                lblStatus.setText("Status: " + msg);
                JOptionPane.showMessageDialog(this, msg, "Late Return Fine", JOptionPane.WARNING_MESSAGE);
                if (dashboard != null) dashboard.refreshStats();
            } else {
                lblStatus.setText("Status: " + res);
                JOptionPane.showMessageDialog(this, res, "Return Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Book ID must be a valid integer.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Invalid date format. Use YYYY-MM-DD.", "Date Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}