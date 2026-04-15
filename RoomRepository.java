import java.io.Serializable;
import java.util.EnumMap;
import java.util.Map;

/** Almacena y gestiona el estado de todas las habitaciones del hotel. */
public class RoomRepository implements Serializable {
    private static final long serialVersionUID = 1L;

    private final Map<RoomType, Room[]> rooms = new EnumMap<>(RoomType.class);

    public RoomRepository() {
        for (RoomType rt : RoomType.values()) {
            rooms.put(rt, new Room[rt.getCapacity()]);
        }
    }

    public Room getRoom(RoomType type, int index) {
        return rooms.get(type)[index];
    }

    public void setRoom(RoomType type, int index, Room room) {
        rooms.get(type)[index] = room;
    }

    public Room[] getRooms(RoomType type) {
        return rooms.get(type);
    }

    public boolean isAvailable(RoomType type, int index) {
        return getRoom(type, index) == null;
    }

    public int countAvailable(RoomType type) {
        int count = 0;
        for (Room r : getRooms(type)) {
            if (r == null) count++;
        }
        return count;
    }
}
