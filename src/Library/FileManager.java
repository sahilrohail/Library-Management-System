package Library;

import java.io.*;
import java.util.ArrayList;

public class FileManager {
    private static final String BOOKS_FILE = "books.txt";
    private static final String STUDENTS_FILE = "students.txt";
    private static final String ISSUES_FILE = "issues.txt";

    public static void saveBooks(ArrayList<Book> books) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(BOOKS_FILE))) {
            for (Book b : books) {
                bw.write(b.toFileString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving books: " + e.getMessage());
        }
    }

    public static ArrayList<Book> loadBooks() {
        ArrayList<Book> books = new ArrayList<>();
        File file = new File(BOOKS_FILE);
        if (!file.exists()) return books;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    books.add(Book.fromFileString(line));
                }
            }
        } catch (Exception e) {
            System.err.println("Error loading books: " + e.getMessage());
        }
        return books;
    }

    public static void saveStudents(ArrayList<Student> students) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(STUDENTS_FILE))) {
            for (Student s : students) {
                bw.write(s.toFileString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving students: " + e.getMessage());
        }
    }

    public static ArrayList<Student> loadStudents() {
        ArrayList<Student> students = new ArrayList<>();
        File file = new File(STUDENTS_FILE);
        if (!file.exists()) return students;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    students.add(Student.fromFileString(line));
                }
            }
        } catch (Exception e) {
            System.err.println("Error loading students: " + e.getMessage());
        }
        return students;
    }

    public static void saveIssues(ArrayList<IssueRecord> records) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ISSUES_FILE))) {
            for (IssueRecord r : records) {
                bw.write(r.toFileString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving issues: " + e.getMessage());
        }
    }

    public static ArrayList<IssueRecord> loadIssues() {
        ArrayList<IssueRecord> records = new ArrayList<>();
        File file = new File(ISSUES_FILE);
        if (!file.exists()) return records;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    records.add(IssueRecord.fromFileString(line));
                }
            }
        } catch (Exception e) {
            System.err.println("Error loading issues: " + e.getMessage());
        }
        return records;
    }
}