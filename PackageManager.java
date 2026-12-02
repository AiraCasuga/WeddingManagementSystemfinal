import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class PackageManager {
    private DataStore data;
    private InputValidator input;

    public PackageManager(DataStore data, Scanner scanner) {
        this.data = data;
        this.input = new InputValidator(scanner);
    }

    public void addPackage() {
        System.out.println("\n--- ADD WEDDING PACKAGE ---");
        String id = createPackageId();
        String name = input.readNonEmpty("Package name: ");
        String description = input.readNonEmpty("Package description: ");
        double price = input.readDouble("Package price (PHP): ", 0);
        int maxGuests = input.readInt("Maximum number of guests: ", 1);
        String location = input.readNonEmpty("Venue/location: ");

        int count = input.readInt("How many inclusions? ", 1);
        List<String> inclusions = new ArrayList<String>();
        for (int i = 1; i <= count; i++) {
            inclusions.add(input.readNonEmpty("Inclusion " + i + ": "));
        }

        data.getPackages().add(new WeddingPackage(
                id, name, description, price, maxGuests, location, inclusions));
        System.out.println("Package saved successfully. Package ID: " + id);
    }

    public void viewPackages() {
        System.out.println("\n--- WEDDING PACKAGES ---");
        if (data.getPackages().isEmpty()) {
            System.out.println("No packages have been created yet.");
            return;
        }
        for (WeddingPackage weddingPackage : data.getPackages()) {
            weddingPackage.displayDetails();
        }
    }

    public WeddingPackage findPackage(String id) {
        for (WeddingPackage weddingPackage : data.getPackages()) {
            if (weddingPackage.getPackageId().equalsIgnoreCase(id)) return weddingPackage;
        }
        return null;
    }

    public void seedSamplePackages() {
        if (!data.getPackages().isEmpty()) return;
        data.getPackages().add(new WeddingPackage("WP001", "Intimate Wedding",
                "A simple package for a small celebration.", 45000, 50, "Davao City",
                Arrays.asList("Venue setup", "Basic floral arrangement", "Catering for 50 guests")));
        data.getPackages().add(new WeddingPackage("WP002", "Classic Wedding",
                "A balanced package for a medium-sized celebration.", 85000, 100, "Davao City",
                Arrays.asList("Venue setup", "Photography", "Catering for 100 guests", "Basic decorations")));
        data.getPackages().add(new WeddingPackage("WP003", "Grand Wedding",
                "A package for a larger wedding celebration.", 150000, 200, "Davao City",
                Arrays.asList("Venue setup", "Photography and video", "Catering for 200 guests", "Full decorations")));
    }

    private String createPackageId() {
        int next = data.getPackages().size() + 1;
        String id;
        do {
            id = String.format("WP%03d", next++);
        } while (findPackage(id) != null);
        return id;
    }
}