package Library;

public class Student extends Member {
    private String phoneNumber;

    public Student(int id, String name, String email, String phoneNumber, boolean active) {
        super(id, name, email, active);
        this.phoneNumber = phoneNumber;
    }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    @Override
    public String displayRole() {
        return "Student Member";
    }

    public String toFileString() {
        return getId() + "," + getName().replace(",", ";") + "," + getEmail() + "," + phoneNumber + "," + isActive();
    }

    public static Student fromFileString(String line) {
        String[] parts = line.split(",");
        return new Student(
            Integer.parseInt(parts[0].trim()),
            parts[1].trim(),
            parts[2].trim(),
            parts[3].trim(),
            Boolean.parseBoolean(parts[4].trim())
        );
    }
}