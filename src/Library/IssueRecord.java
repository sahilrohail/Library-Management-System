package Library;

import java.time.LocalDate;

public class IssueRecord {
    private int bookId;
    private int studentId;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private LocalDate returnDate; // null if not yet returned
    private double fineAmount;
    private boolean returned;

    public IssueRecord(int bookId, int studentId, LocalDate issueDate, LocalDate dueDate, LocalDate returnDate, double fineAmount, boolean returned) {
        this.bookId = bookId;
        this.studentId = studentId;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.fineAmount = fineAmount;
        this.returned = returned;
    }

    public int getBookId() { return bookId; }
    public int getStudentId() { return studentId; }
    public LocalDate getIssueDate() { return issueDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }
    public double getFineAmount() { return fineAmount; }
    public void setFineAmount(double fineAmount) { this.fineAmount = fineAmount; }
    public boolean isReturned() { return returned; }
    public void setReturned(boolean returned) { this.returned = returned; }

    public String toFileString() {
        String retStr = (returnDate == null) ? "null" : returnDate.toString();
        return bookId + "," + studentId + "," + issueDate + "," + dueDate + "," + retStr + "," + fineAmount + "," + returned;
    }

    public static IssueRecord fromFileString(String line) {
        String[] p = line.split(",");
        LocalDate retDate = p[4].trim().equals("null") ? null : LocalDate.parse(p[4].trim());
        return new IssueRecord(
            Integer.parseInt(p[0].trim()),
            Integer.parseInt(p[1].trim()),
            LocalDate.parse(p[2].trim()),
            LocalDate.parse(p[3].trim()),
            retDate,
            Double.parseDouble(p[5].trim()),
            Boolean.parseBoolean(p[6].trim())
        );
    }
}