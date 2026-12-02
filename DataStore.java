import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

public class DataStore implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final int MAX_ACTIVITY_LOGS = 100;

    private ArrayList<WeddingPackage> packages = new ArrayList<WeddingPackage>();
    private HashMap<String, Customer> customers = new HashMap<String, Customer>();
    private HashMap<String, Booking> bookings = new HashMap<String, Booking>();
    private ArrayList<ActivityLog> activityLogs = new ArrayList<ActivityLog>();

    public ArrayList<WeddingPackage> getPackages() { return packages; }
    public HashMap<String, Customer> getCustomers() { return customers; }
    public HashMap<String, Booking> getBookings() { return bookings; }

    public ArrayList<ActivityLog> getActivityLogs() {
        if (activityLogs == null) {
            activityLogs = new ArrayList<ActivityLog>();
        }
        return activityLogs;
    }

    public void addActivity(String message) {
        ArrayList<ActivityLog> logs = getActivityLogs();
        logs.add(0, new ActivityLog(message));
        if (logs.size() > MAX_ACTIVITY_LOGS) {
            logs.remove(logs.size() - 1);
        }
    }
}
