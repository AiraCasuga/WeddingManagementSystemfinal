import java.io.Serializable;

public abstract class User implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private String bride;
    private String groom;
    private String contactNumber;

    public User(String name, String contactNumber) {
        this.name = name;
        this.contactNumber = contactNumber;
    }

    public User(String bride, String groom, String contactNumber) {
        this.bride = bride;
        this.groom = groom;
        this.contactNumber = contactNumber;
    }

    public String getName() { return name; }
    public String getBride() { return bride; }
    public String getGroom() { return groom; }
    public void setBride(String bride) { this.bride = bride; }
    public void setGroom(String groom) { this.groom = groom; }
    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }

    public abstract void displayRole();
}
