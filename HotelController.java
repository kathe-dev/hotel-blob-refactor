import java.util.Scanner;

/** Orquesta el menú principal y delega en los servicios correspondientes. */
public class HotelController {

    private final RoomRepository   repository;
    private final ReservationService reservationService;
    private final FoodService        foodService;
    private final BillingService     billingService;
    private final PersistenceService persistenceService;
    private final Scanner sc;

    public HotelController() {
        this.sc                 = new Scanner(System.in);
        this.persistenceService = new PersistenceService();
        this.repository         = persistenceService.load();
        this.billingService     = new BillingService(repository);
        this.reservationService = new ReservationService(repository, sc);
        this.foodService        = new FoodService(repository, sc);
    }

    public void run() {
        char wish;
        do {
            printMainMenu();
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> showRoomFeatures();
                case 2 -> showAvailability();
                case 3 -> bookRoom();
                case 4 -> orderFood();
                case 5 -> checkOut();
                case 6 -> {
                    persistenceService.save(repository);
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid option.");
            }

            System.out.print("\nContinue? (y/n): ");
            wish = sc.next().charAt(0);
        } while (wish == 'y' || wish == 'Y');

        persistenceService.save(repository);
    }

    // ── Handlers ────────────────────────────────────────────────────────────

    private void showRoomFeatures() {
        RoomType type = selectRoomType();
        if (type != null) type.printFeatures();
    }

    private void showAvailability() {
        RoomType type = selectRoomType();
        if (type != null)
            System.out.println("Available rooms: " + repository.countAvailable(type));
    }

    private void bookRoom() {
        RoomType type = selectRoomType();
        if (type != null) reservationService.bookRoom(type);
    }

    private void orderFood() {
        System.out.print("Room number: ");
        int rn = sc.nextInt();
        foodService.takeOrder(rn);
    }

    private void checkOut() {
        System.out.print("Room number: ");
        int rn = sc.nextInt();
        reservationService.checkOut(rn, billingService);
    }

    // ── Helpers ─────────────────────────────────────────────────────────────

    private void printMainMenu() {
        System.out.println("""
                \nEnter your choice:
                1. Display room details
                2. Display room availability
                3. Book room
                4. Order food
                5. Checkout
                6. Exit""");
    }

    private RoomType selectRoomType() {
        System.out.println("\nChoose room type:");
        RoomType.printMenu();
        int opt = sc.nextInt();
        RoomType type = RoomType.fromMenuOption(opt);
        if (type == null) System.out.println("Invalid option.");
        return type;
    }
}
