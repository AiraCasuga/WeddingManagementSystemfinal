
public class Customer extends User {

    private static final long serialVersionUID = 1L;

    private String email;
    private String preferredLocation;
    private double budget;
    private int guestCount;

    public Customer(String bride, String groom, String contactNumber,
                    String email, String preferredLocation,
                    double budget, int guestCount) {

        super(bride, groom, contactNumber);

        this.email = email;
        this.preferredLocation = preferredLocation;
        this.budget = budget;
        this.guestCount = guestCount;
    }

    public String getEmail() {
        return email;
    }

    public String getPreferredLocation() {
        return preferredLocation;
    }

    public double getBudget() {
        return budget;
    }

    public int getGuestCount() {
        return guestCount;
    }

    @Override
    public void displayRole() {

        System.out.println(
            "Customer: " + getBride() + " / " + getGroom()
        );
    }

    public void displayInformation() {

        System.out.println("Bride's Name: " + getBride());
        System.out.println("Groom's Name: " + getGroom());
        System.out.println("Contact: " + getContactNumber());
        System.out.println("Email: " + email);
        System.out.println("Preferred Location: " + preferredLocation);
        System.out.printf("Budget: PHP %.2f%n", budget);
        System.out.println("Guest Count: " + guestCount);
    }
}