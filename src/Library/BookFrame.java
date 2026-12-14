package Library;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class BookFrame extends JFrame {
    private Library library;
    private DashboardFrame dashboard;
    private JTextField txtId, txtTitle, txtAuthor;
    private JTable table;
    private DefaultTableModel tableModel;

    public BookFrame(Library library, DashboardFrame dashboard) {
        this.library = library;
        this.dashboard = dashboard;

        setTitle("Book Management");
        setSize(780, 480);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Input Form
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 8));
        formPanel.setBorder(BorderFactory.createTitledBorder("Book Details"));

        formPanel.add(new JLabel("Book ID (Positive Number):"));
        txtId = new JTextField();
        formPanel.add(txtId);

        formPanel.add(new JLabel("Book Name:"));
        txtTitle = new JTextField();
        formPanel.add(txtTitle);

        formPanel.add(new JLabel("Author:"));
        txtAuthor = new JTextField();
        formPanel.add(txtAuthor);

        // Action Buttons
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        JButton btnAdd = new JButton("Add Book");
        JButton btnUpdate = new JButton("Update Book");
        JButton btnDelete = new JButton("Delete Book");
        JButton btnSearch = new JButton("Search Book");
        JButton btnDisplayAll = new JButton("Display All Books");

        btnAdd.addActionListener(e -> addBook());
        btnUpdate.addActionListener(e -> updateBook());
        btnDelete.addActionListener(e -> deleteBook());
        btnSearch.addActionListener(e -> searchBook());
        btnDisplayAll.addActionListener(e -> loadTableData(library.getBooks()));

        btnPanel.add(btnAdd);
        btnPanel.add(btnUpdate);
        btnPanel.add(btnDelete);
        btnPanel.add(btnSearch);
        btnPanel.add(btnDisplayAll);

        JPanel topContainer = new JPanel(new BorderLayout());
        topContainer.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        topContainer.add(formPanel, BorderLayout.CENTER);
        topContainer.add(btnPanel, BorderLayout.SOUTH);
        add(topContainer, BorderLayout.NORTH);

        // Table
        tableModel = new DefaultTableModel(new String[]{"Book ID", "Book Name", "Author", "Status"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(tableModel);
        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                txtId.setText(tableModel.getValueAt(row, 0).toString());
                txtTitle.setText(tableModel.getValueAt(row, 1).toString());
                txtAuthor.setText(tableModel.getValueAt(row, 2).toString());
            }
        });

        add(new JScrollPane(table), BorderLayout.CENTER);
        loadTableData(library.getBooks());
    }

    private void loadTableData(ArrayList<Book> list) {
        tableModel.setRowCount(0);
        for (Book b : list) {
            tableModel.addRow(new Object[]{
                b.getBookId(),
                b.getTitle(),
                b.getAuthor(),
                b.isAvailable() ? "Available" : "Issued"
            });
        }
        if (dashboard != null) dashboard.refreshStats();
    }

    private void addBook() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            String res = library.addBook(id, txtTitle.getText(), txtAuthor.getText());
            if (res.equals("SUCCESS")) {
                JOptionPane.showMessageDialog(this, "Book added successfully!");
                loadTableData(library.getBooks());
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, res, "Validation Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid numeric Book ID.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateBook() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            String res = library.updateBook(id, txtTitle.getText(), txtAuthor.getText());
            if (res.equals("SUCCESS")) {
                JOptionPane.showMessageDialog(this, "Book updated successfully!");
                loadTableData(library.getBooks());
            } else {
                JOptionPane.showMessageDialog(this, res, "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid numeric Book ID.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteBook() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            String res = library.deleteBook(id);
            if (res.equals("SUCCESS")) {
                JOptionPane.showMessageDialog(this, "Book deleted successfully!");
                loadTableData(library.getBooks());
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, res, "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid numeric Book ID.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void searchBook() {
        String idText = txtId.getText().trim();
        String titleText = txtTitle.getText().trim();

        if (!idText.isEmpty()) {
            try {
                int id = Integer.parseInt(idText);
                Book b = library.searchBook(id);
                if (b != null) {
                    ArrayList<Book> single = new ArrayList<>();
                    single.add(b);
                    loadTableData(single);
                } else {
                    JOptionPane.showMessageDialog(this, "No book found with ID: " + id, "Not Found", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Book ID must be numeric.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (!titleText.isEmpty()) {
            ArrayList<Book> matches = library.searchBook(titleText);
            loadTableData(matches);
            if (matches.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No books matched that name.", "Not Found", JOptionPane.INFORMATION_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Enter a Book ID or Book Name to search.", "Input Required", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void clearFields() {
        txtId.setText("");
        txtTitle.setText("");
        txtAuthor.setText("");
    }
}