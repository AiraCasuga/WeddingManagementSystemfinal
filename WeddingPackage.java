
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class WeddingPackage implements Serializable {

    private static final long serialVersionUID = 1L;

    private String packageId;
    private String packageName;
    private String description;
    private double price;
    private int minGuests;
    private int maxGuests;
    private String location;
    private ArrayList<String> inclusions;

    // Updated constructor
    public WeddingPackage(String packageId, String packageName, String description,
                          double price, int minGuests, int maxGuests,
                          String location, List<String> inclusions) {

        this.packageId = packageId;
        this.packageName = packageName;
        this.description = description;
        this.price = price;
        this.minGuests = minGuests;
        this.maxGuests = maxGuests;
        this.location = location;
        this.inclusions = new ArrayList<String>(inclusions);
    }

    // Backward-compatible constructor
    public WeddingPackage(String packageId, String packageName, String description,
                          double price, int maxGuests, String location,
                          List<String> inclusions) {

        this(packageId, packageName, description, price,
             1, maxGuests, location, inclusions);
    }

    public String getPackageId() {
        return packageId;
    }

    public String getPackageName() {
        return packageName;
    }

    public String getDescription() {
        return description;
    }

    public double getPrice() {
        return price;
    }

    public int getMinGuests() {
        return minGuests <= 0 ? 1 : minGuests;
    }

    public int getMaxGuests() {
        return maxGuests;
    }

    public String getLocation() {
        return location;
    }

    public ArrayList<String> getInclusions() {
        return new ArrayList<String>(inclusions);
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setMinGuests(int minGuests) {
        this.minGuests = minGuests;
    }

    public void setMaxGuests(int maxGuests) {
        this.maxGuests = maxGuests;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setInclusions(List<String> inclusions) {
        this.inclusions = new ArrayList<String>(inclusions);
    }

    public void displayDetails() {

        System.out.println("----------------------------------------");
        System.out.println("Package ID: " + packageId);
        System.out.println("Package name: " + packageName);
        System.out.println("Description: " + description);
        System.out.printf("Price: PHP %.2f%n", price);
        System.out.println("Minimum guests: " + getMinGuests());
        System.out.println("Maximum guests: " + maxGuests);
        System.out.println("Location: " + location);
        System.out.println("Inclusions: " + String.join(", ", inclusions));
    }
}