package Library;

public class ReportGenerator {
    private Library library;

    public ReportGenerator(Library library) {
        this.library = library;
    }

    public int getTotalBooks() {
        return library.getBooks().size();
    }

    public int getAvailableBooks() {
        int count = 0;
        for (Book b : library.getBooks()) {
            if (b.isAvailable()) count++;
        }
        return count;
    }

    public int getIssuedBooks() {
        return getTotalBooks() - getAvailableBooks();
    }

    public int getTotalStudents() {
        return library.getStudents().size();
    }

    public int getActiveStudents() {
        int count = 0;
        for (Student s : library.getStudents()) {
            if (s.isActive()) count++;
        }
        return count;
    }

    public double getTotalFinesCollected() {
        double total = 0.0;
        for (IssueRecord r : library.getIssueRecords()) {
            total += r.getFineAmount();
        }
        return total;
    }

    public String generateTextSummary() {
        return "=== LIBRARY SYSTEM SUMMARY REPORT ===\n" +
               "Total Books Cataloged : " + getTotalBooks() + "\n" +
               "Available Books       : " + getAvailableBooks() + "\n" +
               "Currently Issued      : " + getIssuedBooks() + "\n" +
               "Registered Students   : " + getTotalStudents() + " (Active: " + getActiveStudents() + ")\n" +
               "Total Issue Records   : " + library.getIssueRecords().size() + "\n" +
               "Total Fines Collected : Rs. " + String.format("%.2f", getTotalFinesCollected()) + "\n" +
               "=====================================";
    }
}