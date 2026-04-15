/** Genera la factura de una habitación al hacer checkout. */
public class BillingService {

    private final RoomRepository repository;

    public BillingService(RoomRepository repository) {
        this.repository = repository;
    }

    public void printBill(RoomType type, int index) {
        Room room = repository.getRoom(type, index);
        if (room == null) {
            System.out.println("No guest found for this room.");
            return;
        }

        double total = type.getPricePerDay();

        System.out.println("\n*******");
        System.out.println(" Bill: ");
        System.out.println("*******");
        System.out.printf("Room charge: %d%n", type.getPricePerDay());
        System.out.println("\n===============");
        System.out.println("Food Charges:");
        System.out.println("===============");
        System.out.printf("%-12s %-10s %-10s%n", "Item", "Quantity", "Price");
        System.out.println("----------------------------------");

        for (Food f : room.getFoodOrders()) {
            total += f.getPrice();
            System.out.printf("%-12s %-10d %-10.1f%n",
                    Food.NAMES[f.getItemNo()], f.getQuantity(), f.getPrice());
        }

        System.out.printf("%nTotal: %.1f%n", total);
    }
}
