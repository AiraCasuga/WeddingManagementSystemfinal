import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {

    public static void main(String[] args) {

        DataStore data = FileHandler.loadData();
        PackageManager packageManager = new PackageManager(data, null);
        packageManager.seedSamplePackages();
        FileHandler.saveData(data);
        SwingUtilities.invokeLater(() -> {

            try {
                UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {

                System.out.println("Could not apply system appearance.");
            }
            ManagerLoginFrame login = new ManagerLoginFrame(data);
            login.setVisible(true);
        });
    }
}