import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {

    private static DataStore data;
    private static PackageManager packageManager;
    private static BookingManager bookingManager;

    public static void main(String[] args) {

        data = FileHandler.loadData();
        packageManager = new PackageManager(data, null);
        packageManager.seedSamplePackages();
        bookingManager = new BookingManager(data, null, packageManager);
        FileHandler.saveData(data);
        SwingUtilities.invokeLater(() -> {

            try {
                UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {

                System.out.println("Could not apply system appearance.");
            }
            DashboardFrame dashboard = new DashboardFrame(data);
            dashboard.setVisible(true);

        });
    }
}