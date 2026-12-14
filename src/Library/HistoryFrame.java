package Library;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class HistoryFrame extends JFrame {
    public HistoryFrame(Library library) {
        setTitle("Book Issue & Return History");
        setSize(780, 420);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        String[] cols = {"Book ID", "Student ID", "Issue Date", "Due Date", "Return Date", "Fine (Rs.)", "Return Status"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };

        for (IssueRecord r : library.getIssueRecords()) {
            model.addRow(new Object[]{
                r.getBookId(),
                r.getStudentId(),
                r.getIssueDate(),
                r.getDueDate(),
                (r.getReturnDate() == null) ? "Pending" : r.getReturnDate(),
                String.format("%.2f", r.getFineAmount()),
                r.isReturned() ? "Returned" : "Issued"
            });
        }

        JTable table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }
}