import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;

public class RecommendationService {
    public static final String DEFAULT_LOCATION = "Davao City";

    public ArrayList<WeddingPackage> recommendPackages(List<WeddingPackage> packages,
                                                        double budget, int guests,
                                                        String preferredLocation) {

        ArrayList<WeddingPackage> matches = new ArrayList<WeddingPackage>();

        if (packages == null || budget < 0 || guests < 1) {
            return matches;
        }

        double budgetLimit = budget * 1.15;
        double stretchLimit = budget * 1.50;

        // Treat null or blank location as Any
        if (preferredLocation == null || preferredLocation.trim().isEmpty()) {
            preferredLocation = "Any";
        }

        for (WeddingPackage p : packages) {

            if (p == null || p.getLocation() == null) {
                continue;
            }

            if (matchesLocation(p, preferredLocation) &&
                p.getPrice() <= stretchLimit) {
                matches.add(p);
            }
        }

        if (matches.isEmpty()) {
            WeddingPackage nearest = null;
            double nearestDifference = Double.MAX_VALUE;

            for (WeddingPackage p : packages) {
                if (p == null || p.getLocation() == null ||
                    !matchesLocation(p, preferredLocation)) {
                    continue;
                }

                double difference = Math.abs(p.getPrice() - budget);
                if (difference < nearestDifference ||
                    (difference == nearestDifference &&
                     nearest != null && p.getPrice() < nearest.getPrice())) {
                    nearest = p;
                    nearestDifference = difference;
                }
            }

            if (nearest != null) {
                matches.add(nearest);
            }
        }

        // Prefer guest-capacity matches, then packages within budget,
        // then the packages closest to the requested budget.
        matches.sort(
            Comparator
                .comparingInt((WeddingPackage p) ->
                    supportsGuestCount(p, guests) ? 0 : 1)
                .thenComparingInt(p ->
                    p.getPrice() <= budget ? 0 : 1)
                .thenComparingDouble(p ->
                    Math.abs(budget - p.getPrice()))
        );

        return matches;
    }

    private boolean matchesLocation(
            WeddingPackage weddingPackage,
            String preferredLocation) {
        return preferredLocation.equalsIgnoreCase("Any") ||
            weddingPackage.getLocation().equalsIgnoreCase(preferredLocation);
    }

    private boolean supportsGuestCount(
            WeddingPackage weddingPackage,
            int guests) {
        return guests >= weddingPackage.getMinGuests() &&
            guests <= weddingPackage.getMaxGuests();
    }

    // Recommendation without a location restriction
    public ArrayList<WeddingPackage> recommendPackages(List<WeddingPackage> packages,
                                                        double budget, int guests) {

        return recommendPackages(packages, budget, guests, "Any");
    }
}