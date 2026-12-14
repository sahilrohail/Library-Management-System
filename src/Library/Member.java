package Library;

public abstract class Member extends User {
    private boolean active;

    public Member(int id, String name, String email, boolean active) {
        super(id, name, email);
        this.active = active;
    }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}