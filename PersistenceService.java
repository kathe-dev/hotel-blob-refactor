import java.io.*;

/** Persiste y recupera el estado del hotel en disco. */
public class PersistenceService {

    private static final String BACKUP_FILE = "backup";

    public void save(RoomRepository repository) {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(BACKUP_FILE))) {
            oos.writeObject(repository);
            System.out.println("Data saved.");
        } catch (Exception e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    public RoomRepository load() {
        File f = new File(BACKUP_FILE);
        if (!f.exists()) return new RoomRepository();

        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(f))) {
            return (RoomRepository) ois.readObject();
        } catch (Exception e) {
            System.out.println("Error loading data, starting fresh: " + e.getMessage());
            return new RoomRepository();
        }
    }
}
