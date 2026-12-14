package Library;

import java.time.LocalDate;
import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books;
    private ArrayList<Student> students;
    private ArrayList<IssueRecord> issueRecords;
    private Librarian adminLibrarian;

    public Library() {
        this.books = FileManager.loadBooks();
        this.students = FileManager.loadStudents();
        this.issueRecords = FileManager.loadIssues();
        this.adminLibrarian = new Librarian(1, "Head Librarian", "admin@library.edu", "Sahil", "sahil125");
    }

    public Librarian getAdminLibrarian() { return adminLibrarian; }
    public ArrayList<Book> getBooks() { return books; }
    public ArrayList<Student> getStudents() { return students; }
    public ArrayList<IssueRecord> getIssueRecords() { return issueRecords; }

    // --- BOOK OPERATIONS ---
    public String addBook(int id, String title, String author) {
        if (id <= 0) return "Error: Book ID must be positive.";
        if (title.trim().isEmpty() || author.trim().isEmpty()) return "Error: Title and Author cannot be empty.";
        if (searchBook(id) != null) return "Error: Duplicate Book ID.";

        books.add(new Book(id, title.trim(), author.trim(), true));
        FileManager.saveBooks(books);
        return "SUCCESS";
    }

    public String updateBook(int id, String title, String author) {
        Book b = searchBook(id);
        if (b == null) return "Error: Book ID not found.";
        if (title.trim().isEmpty() || author.trim().isEmpty()) return "Error: Fields cannot be empty.";

        b.setTitle(title.trim());
        b.setAuthor(author.trim());
        FileManager.saveBooks(books);
        return "SUCCESS";
    }

    public String deleteBook(int id) {
        Book b = searchBook(id);
        if (b == null) return "Error: Book ID not found.";
        if (!b.isAvailable()) return "Error: Cannot delete an issued book.";

        books.remove(b);
        FileManager.saveBooks(books);
        return "SUCCESS";
    }

    // Method Overloading 1: Search by ID
    public Book searchBook(int id) {
        for (Book b : books) {
            if (b.getBookId() == id) return b;
        }
        return null;
    }

    // Method Overloading 2: Search by Title
    public ArrayList<Book> searchBook(String title) {
        ArrayList<Book> matches = new ArrayList<>();
        String query = title.toLowerCase().trim();
        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(query)) {
                matches.add(b);
            }
        }
        return matches;
    }

    // --- STUDENT OPERATIONS ---
    public String registerStudent(int id, String name, String email, String phone) {
        if (id <= 0) return "Error: Student ID must be positive.";
        if (name.trim().isEmpty() || email.trim().isEmpty() || phone.trim().isEmpty()) {
            return "Error: All student fields are required.";
        }
        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) return "Error: Invalid email format.";
        if (searchStudent(id) != null) return "Error: Duplicate Student ID.";

        students.add(new Student(id, name.trim(), email.trim(), phone.trim(), true));
        FileManager.saveStudents(students);
        return "SUCCESS";
    }

    public String updateStudent(int id, String name, String email, String phone) {
        Student s = searchStudent(id);
        if (s == null) return "Error: Student ID not found.";
        if (name.trim().isEmpty() || email.trim().isEmpty() || phone.trim().isEmpty()) {
            return "Error: All fields are required.";
        }
        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) return "Error: Invalid email format.";

        s.setName(name.trim());
        s.setEmail(email.trim());
        s.setPhoneNumber(phone.trim());
        FileManager.saveStudents(students);
        return "SUCCESS";
    }

    public String toggleStudentStatus(int id, boolean active) {
        Student s = searchStudent(id);
        if (s == null) return "Error: Student ID not found.";
        s.setActive(active);
        FileManager.saveStudents(students);
        return "SUCCESS";
    }

    public Student searchStudent(int id) {
        for (Student s : students) {
            if (s.getId() == id) return s;
        }
        return null;
    }

    // --- ISSUE & RETURN OPERATIONS ---
    public String issueBook(int bookId, int studentId, LocalDate issueDate) {
        Book book = searchBook(bookId);
        if (book == null) return "Error: Book ID does not exist.";
        if (!book.isAvailable()) return "Error: Book is currently unavailable (already issued).";

        Student student = searchStudent(studentId);
        if (student == null) return "Error: Student ID is not registered.";
        if (!student.isActive()) return "Error: Student membership is inactive.";

        LocalDate dueDate = issueDate.plusDays(15); // 15-day borrowing period
        IssueRecord record = new IssueRecord(bookId, studentId, issueDate, dueDate, null, 0.0, false);

        book.setAvailable(false);
        issueRecords.add(record);

        FileManager.saveBooks(books);
        FileManager.saveIssues(issueRecords);
        return "SUCCESS";
    }

    public String returnBook(int bookId, LocalDate returnDate) {
        Book book = searchBook(bookId);
        if (book == null) return "Error: Book ID does not exist.";
        if (book.isAvailable()) return "Error: This book is not currently issued.";

        IssueRecord activeRecord = null;
        for (IssueRecord r : issueRecords) {
            if (r.getBookId() == bookId && !r.isReturned()) {
                activeRecord = r;
                break;
            }
        }

        if (activeRecord == null) return "Error: Active issue record not found.";
        if (returnDate.isBefore(activeRecord.getIssueDate())) {
            return "Error: Return date cannot be before issue date (" + activeRecord.getIssueDate() + ").";
        }

        double fine = Fine.calculateFine(activeRecord.getDueDate(), returnDate);
        activeRecord.setReturnDate(returnDate);
        activeRecord.setFineAmount(fine);
        activeRecord.setReturned(true);
        book.setAvailable(true);

        FileManager.saveBooks(books);
        FileManager.saveIssues(issueRecords);

        if (fine > 0) {
            return "SUCCESS_FINE:" + fine;
        }
        return "SUCCESS";
    }
}