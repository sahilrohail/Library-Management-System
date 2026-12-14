package Library;

import javax.swing.*;
import java.awt.*;

public class ReportFrame extends JFrame {
    private Library library;
    private JTextArea txtReportArea;

    public ReportFrame(Library library) {
        this.library = library;
        setTitle("Library System Reports");
        setSize(520, 380);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel lblHeader = new JLabel("Library Summary & Financial Report", SwingConstants.CENTER);
        lblHeader.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblHeader.setBorder(BorderFactory.createEmptyBorder(15, 10, 5, 10));
        add(lblHeader, BorderLayout.NORTH);

        txtReportArea = new JTextArea();
        txtReportArea.setEditable(false);
        txtReportArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        txtReportArea.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        add(new JScrollPane(txtReportArea), BorderLayout.CENTER);

        JButton btnGenerate = new JButton("Generate Report");
        btnGenerate.addActionListener(e -> generate());

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 15, 10));
        bottomPanel.add(btnGenerate);
        add(bottomPanel, BorderLayout.SOUTH);

        generate();
    }

    private void generate() {
        ReportGenerator generator = new ReportGenerator(library);
        txtReportArea.setText(generator.generateTextSummary());
    }
}