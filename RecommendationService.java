import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;

public class RecommendationService {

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

            // Guest capacity validation
            boolean guestMatch =
                    guests >= p.getMinGuests() &&
                    guests <= p.getMaxGuests();

            // Budget validation
            boolean withinBudget = p.getPrice() <= budget;

            boolean slightlyAbove =
                    p.getPrice() > budget &&
                    p.getPrice() <= budgetLimit;

            boolean stretchOption =
                    p.getPrice() > budgetLimit &&
                    p.getPrice() <= stretchLimit;

            // Location validation
            boolean locationMatches =
                    preferredLocation.equalsIgnoreCase("Any") ||
                    p.getLocation().equalsIgnoreCase(preferredLocation);

            // Combine conditions
            if (guestMatch &&
                (withinBudget || slightlyAbove || stretchOption) &&
                locationMatches) {

                matches.add(p);
            }
        }

        // Sort: Within-budget packages first,
        // followed by packages closest to the budget
        matches.sort(
            Comparator
                .comparingInt((WeddingPackage p) ->
                    p.getPrice() <= budget ? 0 : 1)
                .thenComparingDouble(p ->
                    Math.abs(budget - p.getPrice()))
        );

        return matches;
    }

    // Recommendation without a location restriction
    public ArrayList<WeddingPackage> recommendPackages(List<WeddingPackage> packages,
                                                        double budget, int guests) {

        return recommendPackages(packages, budget, guests, "Any");
    }
}