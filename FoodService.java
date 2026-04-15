import java.util.Scanner;

/** Gestiona los pedidos de comida para una habitación. */
public class FoodService {

    private final RoomRepository repository;
    private final Scanner sc;

    public FoodService(RoomRepository repository, Scanner sc) {
        this.repository = repository;
        this.sc         = sc;
    }

    public void takeOrder(int roomNumber) {
        RoomType type = RoomType.fromRoomNumber(roomNumber);
        if (type == null) {
            System.out.println("Room doesn't exist.");
            return;
        }
        int index = type.toIndex(roomNumber);
        Room room = repository.getRoom(type, index);

        if (room == null) {
            System.out.println("Room not booked.");
            return;
        }

        printMenu();
        char wish;
        do {
            try {
                System.out.print("Select item: ");
                int item = sc.nextInt();
                System.out.print("Quantity: ");
                int qty  = sc.nextInt();
                room.addFoodOrder(new Food(item, qty));
            } catch (Exception e) {
                System.out.println("Invalid input.");
                sc.nextLine();
            }
            System.out.print("Order anything else? (y/n): ");
            wish = sc.next().charAt(0);
        } while (wish == 'y' || wish == 'Y');
    }

    private void printMenu() {
        System.out.println("\n==========\n   Menu:  \n==========");
        for (int i = 1; i < Food.NAMES.length; i++) {
            System.out.printf("%d. %-12s Rs.%s%n", i, Food.NAMES[i],
                    i == 1 ? "50" : i == 2 ? "60" : i == 3 ? "70" : "30");
        }
        System.out.println();
    }
}
