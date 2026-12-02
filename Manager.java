public class Manager extends User {
    private static final long serialVersionUID = 1L;
    private String username;

    public Manager(String name, String contactNumber, String username) {
        super(name, contactNumber);
        this.username = username;
    }

    public String getUsername() { return username; }

    @Override
    public void displayRole() {
        System.out.println("Logged in as Manager: " + getName());
    }
}
