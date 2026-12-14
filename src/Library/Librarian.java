package Library;

public class Librarian extends User {
    private String username;
    private String password;

    public Librarian(int id, String name, String email, String username, String password) {
        super(id, name, email);
        this.username = username;
        this.password = password;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }

    public boolean authenticate(String user, String pass) {
        return this.username.equals(user) && this.password.equals(pass);
    }

    @Override
    public String displayRole() {
        return "System Librarian";
    }
}