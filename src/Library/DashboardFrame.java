package Library;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {
    private Library library;
    private JLabel lblTotalBooks, lblAvailableBooks, lblIssuedBooks, lblRegisteredStudents;

    public DashboardFrame(Library library) {
        this.library = library;
        setTitle("Library Management System - Dashboard");
        setSize(820, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        // Top Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(33, 64, 95));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        JLabel lblHeader = new JLabel("LIBRARY MANAGEMENT DASHBOARD");
        lblHeader.setForeground(Color.WHITE);
        lblHeader.setFont(new Font("SansSerif", Font.BOLD, 20));
        headerPanel.add(lblHeader, BorderLayout.WEST);

        JButton btnRefresh = new JButton("Refresh");
        btnRefresh.addActionListener(e -> refreshStats());
        headerPanel.add(btnRefresh, BorderLayout.EAST);
        add(headerPanel, BorderLayout.NORTH);

        // Sidebar Navigation (Updated from 7 rows to 6 rows)
        JPanel sidebar = new JPanel(new GridLayout(6, 1, 8, 10));
        sidebar.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 10));
        sidebar.setPreferredSize(new Dimension(210, 0));

        JButton btnBooks = new JButton("Books Management");
        JButton btnStudents = new JButton("Student Management");
        JButton btnIssueReturn = new JButton("Issue / Return Book"); // Merged single button
        JButton btnHistory = new JButton("Issue History");
        JButton btnReports = new JButton("Reports");
        JButton btnLogout = new JButton("Logout");

        btnBooks.addActionListener(e -> new BookFrame(library, this).setVisible(true));
        btnStudents.addActionListener(e -> new StudentFrame(library, this).setVisible(true));
        btnIssueReturn.addActionListener(e -> new IssueReturnFrame(library, this).setVisible(true));
        btnHistory.addActionListener(e -> new HistoryFrame(library).setVisible(true));
        btnReports.addActionListener(e -> new ReportFrame(library).setVisible(true));
        btnLogout.addActionListener(e -> {
            new LoginFrame(library).setVisible(true);
            dispose();
        });

        sidebar.add(btnBooks);
        sidebar.add(btnStudents);
        sidebar.add(btnIssueReturn);
        sidebar.add(btnHistory);
        sidebar.add(btnReports);
        sidebar.add(btnLogout);
        add(sidebar, BorderLayout.WEST);

        // Center Stats Cards
        JPanel statsPanel = new JPanel(new GridLayout(2, 2, 20, 20));
        statsPanel.setBorder(BorderFactory.createEmptyBorder(25, 20, 25, 25));

        lblTotalBooks = createStatCard(statsPanel, "TOTAL BOOKS", new Color(41, 128, 185));
        lblAvailableBooks = createStatCard(statsPanel, "AVAILABLE BOOKS", new Color(39, 174, 96));
        lblIssuedBooks = createStatCard(statsPanel, "ISSUED BOOKS", new Color(230, 126, 34));
        lblRegisteredStudents = createStatCard(statsPanel, "REGISTERED STUDENTS", new Color(142, 68, 173));

        add(statsPanel, BorderLayout.CENTER);
        refreshStats();
    }

    private JLabel createStatCard(JPanel parent, String title, Color bg) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(bg);
        card.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel lblTitle = new JLabel(title, SwingConstants.CENTER);
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("SansSerif", Font.BOLD, 14));

        JLabel lblValue = new JLabel("0", SwingConstants.CENTER);
        lblValue.setForeground(Color.WHITE);
        lblValue.setFont(new Font("SansSerif", Font.BOLD, 36));

        card.add(lblTitle, BorderLayout.NORTH);
        card.add(lblValue, BorderLayout.CENTER);
        parent.add(card);
        return lblValue;
    }

    public void refreshStats() {
        ReportGenerator rg = new ReportGenerator(library);
        lblTotalBooks.setText(String.valueOf(rg.getTotalBooks()));
        lblAvailableBooks.setText(String.valueOf(rg.getAvailableBooks()));
        lblIssuedBooks.setText(String.valueOf(rg.getIssuedBooks()));
        lblRegisteredStudents.setText(String.valueOf(rg.getTotalStudents()));
    }
}