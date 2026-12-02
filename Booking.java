import java.io.Serializable;
import java.time.LocalDate;

public class Booking implements Serializable {
    private static final long serialVersionUID = 1L;
    private String bookingId;
    private String packageId;
    private LocalDate weddingDate;
    private String status;

    public Booking(String bookingId, String packageId, LocalDate weddingDate) {
        this.bookingId = bookingId;
        this.packageId = packageId;
        this.weddingDate = weddingDate;
        this.status = "CONFIRMED";
    }

    public String getBookingId() { return bookingId; }
    public String getPackageId() { return packageId; }
    public LocalDate getWeddingDate() { return weddingDate; }
    public String getStatus() { return status; }

    public void cancel() { status = "CANCELLED"; }

    public void reschedule(LocalDate newDate) {
        weddingDate = newDate;
        status = "CONFIRMED";
    }

    public void displayDetails() {
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Package ID: " + packageId);
        System.out.println("Wedding date: " + weddingDate);
        System.out.println("Status: " + status);
    }
}
