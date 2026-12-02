import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

public class DataStore implements Serializable {
    private static final long serialVersionUID = 1L;
    private ArrayList<WeddingPackage> packages = new ArrayList<WeddingPackage>();
    private HashMap<String, Customer> customers = new HashMap<String, Customer>();
    private HashMap<String, Booking> bookings = new HashMap<String, Booking>();

    public ArrayList<WeddingPackage> getPackages() { return packages; }
    public HashMap<String, Customer> getCustomers() { return customers; }
    public HashMap<String, Booking> getBookings() { return bookings; }
}
