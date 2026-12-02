
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class BookingManager {

    private DataStore data;
    private InputValidator input;
    private PackageManager packageManager;

    // ==========================================
    // CONSTRUCTORS
    // ==========================================

    // Console constructor
    public BookingManager(DataStore data, Scanner scanner,
                          PackageManager packageManager) {

        this.data = data;
        this.input = new InputValidator(scanner);
        this.packageManager = packageManager;
    }

    public BookingManager(DataStore data, PackageManager packageManager) {
        this.data = data;
        this.input = null;
        this.packageManager = packageManager;
    }

    public void createBooking() {
        System.out.println("\n===== CREATE WEDDING BOOKING =====");
        String bride = input.readNonEmpty("Bride's Name: ");
        String groom = input.readNonEmpty("Groom's Name: ");
        String contact = input.readNonEmpty("Contact Number: ");
        String email = input.readNonEmpty("Email: ");

        double budget = input.readDouble("Budget: ", 0.0);
        int guests = input.readInt("Number of Guests: ", 1);

        Customer customer = new Customer(
            bride,
            groom,
            contact,
            email,
            RecommendationService.DEFAULT_LOCATION,
            budget,
            guests
        );

        ArrayList<WeddingPackage> recommendations =
            getRecommendedPackages(budget, guests);

        if (recommendations.isEmpty()) {

            System.out.println(
                "No matching wedding packages found."
            );

            return;
        }

        // Display recommended packages
        System.out.println("\n===== RECOMMENDED PACKAGES =====");

        for (WeddingPackage p : recommendations) {
            System.out.println(
                p.getPackageId() + " - " +
                p.getPackageName() +
                " | PHP " + String.format("%,.2f", p.getPrice()) +
                " | " + getBudgetStatus(p.getPrice(), budget) +
                " | Guests: " + p.getMinGuests() +
                "-" + p.getMaxGuests() +
                " | " + p.getLocation()
            );
        }

        String packageId = input.readNonEmpty(
            "\nEnter Package ID to select: "
        );

        WeddingPackage selectedPackage =
            packageManager.findPackage(packageId);

        if (selectedPackage == null ||
            !recommendations.contains(selectedPackage)) {

            System.out.println(
                "Invalid selection. Please choose from the recommended packages."
            );

            return;
        }

        LocalDate date = input.readDate("Wedding Date");
        if (!isAvailable(packageId, date, null)) {

            System.out.println(
                "Package is not available on that date."
            );

            return;
        }

        String bookingId = createBookingId();

        Booking booking = new Booking(
            bookingId,
            packageId,
            date
        );

        data.getCustomers().put(bookingId, customer);
        data.getBookings().put(bookingId, booking);
        data.addActivity(
            "Booking " + bookingId + " created for "
            + customer.getBride() + " and " + customer.getGroom()
        );

        FileHandler.saveData(data);

        System.out.println("\nBooking created successfully!");
        System.out.println("Booking ID: " + bookingId);
    }

    public void viewCustomers() {
        System.out.println("\n===== CUSTOMER RECORDS =====");

        if (data.getCustomers().isEmpty()) {

            System.out.println("No customer records found.");
            return;
        }

        for (String bookingId : data.getCustomers().keySet()) {
            Customer customer = data.getCustomers().get(bookingId);

            if (customer == null) {
                continue;
            }

            System.out.println("\nBooking ID: " + bookingId);
            System.out.println("Bride: " + customer.getBride());
            System.out.println("Groom: " + customer.getGroom());
            System.out.println("Contact: " + customer.getContactNumber());
            System.out.println("Email: " + customer.getEmail());
        }
    }

    public void viewCustomerAndBookingDetails() {
        String bookingId = input.readNonEmpty("Enter Booking ID: ");

        Booking booking = data.getBookings().get(bookingId);
        Customer customer = data.getCustomers().get(bookingId);

        if (booking == null || customer == null) {

            System.out.println(
                "Booking or customer record not found."
            );
            return;
        }

        System.out.println("\n===== CUSTOMER DETAILS =====");
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Bride: " + customer.getBride());
        System.out.println("Groom: " + customer.getGroom());
        System.out.println("Contact: " + customer.getContactNumber());
        System.out.println("Email: " + customer.getEmail());
        System.out.println(
            "Preferred Location: " + customer.getPreferredLocation()
        );

        System.out.println(
            "Budget: PHP " +
            String.format("%,.2f", customer.getBudget())
        );

        System.out.println(
            "Guest Count: " + customer.getGuestCount()
        );

        System.out.println("\n===== BOOKING DETAILS =====");
        System.out.println("Package ID: " + booking.getPackageId());
        System.out.println("Wedding Date: " + booking.getWeddingDate());
        System.out.println("Status: " + booking.getStatus());
    }

    public void viewBookingRequests() {
        System.out.println("\n===== BOOKING REQUESTS =====");

        if (data.getBookings().isEmpty()) {
            System.out.println("No booking records found.");
            return;
        }

        for (Booking booking : data.getBookings().values()) {

            System.out.println("\nBooking ID: " + booking.getBookingId());
            System.out.println("Package ID: " + booking.getPackageId());
            System.out.println("Wedding Date: " + booking.getWeddingDate());
            System.out.println("Status: " + booking.getStatus());
        }
    }

    public void cancelBooking() {

        String bookingId = input.readNonEmpty("Enter Booking ID: ");

        Booking booking = data.getBookings().get(bookingId);

        if (booking == null) {

            System.out.println("Booking not found.");
            return;
        }

        if (booking.getStatus().equalsIgnoreCase("CANCELLED")) {

            System.out.println("Booking is already cancelled.");
            return;
        }

        booking.cancel();
        data.addActivity("Booking " + bookingId + " cancelled");

        FileHandler.saveData(data);

        System.out.println("Booking cancelled successfully.");
    }

    public void rescheduleBooking() {

        String bookingId = input.readNonEmpty("Enter Booking ID: ");

        Booking booking = data.getBookings().get(bookingId);

        if (booking == null) {

            System.out.println("Booking not found.");
            return;
        }

        if (booking.getStatus().equalsIgnoreCase("CANCELLED")) {

            System.out.println(
                "Cannot reschedule a cancelled booking."
            );

            return;
        }

        LocalDate newDate = input.readDate("Enter New Wedding Date");

        if (!isAvailable(
                booking.getPackageId(),
                newDate,
                bookingId)) {

            System.out.println(
                "Package is already booked on the selected date."
            );

            return;
        }

        booking.reschedule(newDate);
        data.addActivity(
            "Booking " + bookingId + " rescheduled to " + newDate
        );

        FileHandler.saveData(data);

        System.out.println("Booking rescheduled successfully.");
    }

    public boolean isAvailable(
            String packageId,
            LocalDate date,
            String ignoredBookingId) {

        if (packageId == null || date == null) {
            return false;
        }

        return isDateAvailable(date, ignoredBookingId);
    }

    public boolean isDateAvailable(
            LocalDate date,
            String ignoredBookingId) {
        if (date == null) {
            return false;
        }

        for (Booking existing : data.getBookings().values()) {

            if (existing.getStatus().equalsIgnoreCase("CANCELLED")) {
                continue;
            }

            if (ignoredBookingId != null &&
                existing.getBookingId().equals(ignoredBookingId)) {

                continue;
            }

            if (existing.getWeddingDate().equals(date)) {

                return false;
            }
        }

        return true;
    }

    private String createBookingId() {

        int nextNumber = data.getBookings().size() + 1;

        String bookingId;

        do {

            bookingId = String.format("BK%03d", nextNumber);
            nextNumber++;

        } while (data.getBookings().containsKey(bookingId));

        return bookingId;
    }

    public ArrayList<WeddingPackage> getRecommendedPackages(
            double budget,
            int guests) {

        RecommendationService recommendationService =
            new RecommendationService();

        return recommendationService.recommendPackages(
            data.getPackages(),
            budget,
            guests,
            RecommendationService.DEFAULT_LOCATION
        );
    }

    public Booking createBookingForCustomer(
            Customer customer,
            String packageId,
            LocalDate date) {

        if (customer == null || packageId == null) {
            return null;
        }

        WeddingPackage selectedPackage =
            packageManager.findPackage(packageId);

        if (selectedPackage == null) {
            return null;
        }

        ArrayList<WeddingPackage> recommendations =
            getRecommendedPackages(
                customer.getBudget(),
                customer.getGuestCount()
            );

        if (!recommendations.contains(selectedPackage)) {
            return null;
        }

        if (date == null ||
            date.isBefore(LocalDate.now()) ||
            !isAvailable(packageId, date, null)) {

            return null;
        }

        String bookingId = createBookingId();

        Booking booking = new Booking(
            bookingId,
            packageId,
            date
        );

        Customer bookingCustomer = new Customer(
            customer.getBride(),
            customer.getGroom(),
            customer.getContactNumber(),
            customer.getEmail(),
            RecommendationService.DEFAULT_LOCATION,
            customer.getBudget(),
            customer.getGuestCount()
        );

        data.getCustomers().put(bookingId, bookingCustomer);
        data.getBookings().put(bookingId, booking);
        data.addActivity(
            "Booking " + bookingId + " created for "
            + customer.getBride() + " and " + customer.getGroom()
        );

        FileHandler.saveData(data);

        return booking;
    }

    private String getBudgetStatus(
            double packagePrice,
            double budget) {

        if (packagePrice <= budget) {

            return "Within Budget";

        } else if (packagePrice <= budget * 1.15) {

            return "Slightly Above Budget";

        } else {

            return "Stretch Option";
        }
    }
}