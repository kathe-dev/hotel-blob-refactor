import java.util.Scanner;

/** Gestiona el proceso de reserva y liberación de habitaciones. */
public class ReservationService {

    private final RoomRepository repository;
    private final Scanner sc;

    public ReservationService(RoomRepository repository, Scanner sc) {
        this.repository = repository;
        this.sc         = sc;
    }

    public void bookRoom(RoomType type) {
        printAvailableRooms(type);
        System.out.print("\nEnter room number: ");

        try {
            int roomNumber = sc.nextInt();
            int index = type.toIndex(roomNumber);

            if (index < 0 || index >= type.getCapacity()) {
                System.out.println("Invalid room number.");
                return;
            }
            if (!repository.isAvailable(type, index)) {
                System.out.println("Not Available!");
                return;
            }

            Room room = collectGuestData(type);
            repository.setRoom(type, index, room);
            System.out.println("Room booked successfully.");

        } catch (Exception e) {
            System.out.println("Invalid option.");
        }
    }

    public void checkOut(int roomNumber, BillingService billingService) {
        RoomType type = RoomType.fromRoomNumber(roomNumber);
        if (type == null) {
            System.out.println("Room doesn't exist.");
            return;
        }
        int index = type.toIndex(roomNumber);
        Room room = repository.getRoom(type, index);

        if (room == null) {
            System.out.println("Room is already empty.");
            return;
        }

        System.out.println("Room used by: " + room.getPrimaryGuest().getName());
        System.out.print("Do you want to checkout? (y/n): ");
        char w = sc.next().charAt(0);

        if (w == 'y' || w == 'Y') {
            billingService.printBill(type, index);
            repository.setRoom(type, index, null);
            System.out.println("Checked out successfully.");
        }
    }

    // ── Helpers ─────────────────────────────────────────────────────────────

    private void printAvailableRooms(RoomType type) {
        System.out.println("\nAvailable rooms:");
        Room[] rooms = repository.getRooms(type);
        for (int i = 0; i < rooms.length; i++) {
            if (rooms[i] == null) {
                System.out.print((i + type.getStartRoomNumber()) + " ");
            }
        }
        System.out.println();
    }

    private Room collectGuestData(RoomType type) {
        System.out.print("Enter customer name: ");
        String name = sc.next();
        System.out.print("Enter contact number: ");
        String contact = sc.next();
        System.out.print("Enter gender: ");
        String gender = sc.next();
        Guest primary = new Guest(name, contact, gender);

        if (type.isDouble()) {
            System.out.print("Enter second customer name: ");
            String name2 = sc.next();
            System.out.print("Enter contact number: ");
            String contact2 = sc.next();
            System.out.print("Enter gender: ");
            String gender2 = sc.next();
            Guest secondary = new Guest(name2, contact2, gender2);
            return new Room(primary, secondary);
        }

        return new Room(primary);
    }
}
