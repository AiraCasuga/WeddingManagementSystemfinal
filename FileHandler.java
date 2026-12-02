import java.io.*;

public class FileHandler {
    private static final String FILE_NAME = "wedding_data.dat";

    public static DataStore loadData() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return new DataStore();
        }

        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream(file))) {
            Object object = input.readObject();
            if (object instanceof DataStore) {
                return (DataStore) object;
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Could not load saved data. A new data store will be created.");
        }
        return new DataStore();
    }

    public static void saveData(DataStore data) {
        try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            output.writeObject(data);
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }
}
