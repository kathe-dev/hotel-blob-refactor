public enum RoomType {
    LUXURY_DOUBLE (1,  10, "Luxury Double Room",  4000, true,  true,  1, true),
    DELUXE_DOUBLE (11, 20, "Deluxe Double Room",  3000, false, true,  1, true),
    LUXURY_SINGLE (31, 10, "Luxury Single Room",  2200, true,  true,  1, false),
    DELUXE_SINGLE (41, 20, "Deluxe Single Room",  1200, false, true,  1, false);

    private final int startRoomNumber;
    private final int capacity;
    private final String displayName;
    private final int pricePerDay;
    private final boolean hasAC;
    private final boolean freeBreakfast;
    private final int beds;
    private final boolean isDouble;

    RoomType(int startRoomNumber, int capacity, String displayName,
             int pricePerDay, boolean hasAC, boolean freeBreakfast,
             int beds, boolean isDouble) {
        this.startRoomNumber = startRoomNumber;
        this.capacity        = capacity;
        this.displayName     = displayName;
        this.pricePerDay     = pricePerDay;
        this.hasAC           = hasAC;
        this.freeBreakfast   = freeBreakfast;
        this.beds            = beds;
        this.isDouble        = isDouble;
    }

    public int getStartRoomNumber() { return startRoomNumber; }
    public int getCapacity()        { return capacity; }
    public String getDisplayName()  { return displayName; }
    public int getPricePerDay()     { return pricePerDay; }
    public boolean isDouble()       { return isDouble; }

    public void printFeatures() {
        String bedType = isDouble ? "double" : "single";
        System.out.println("Beds: 1 " + bedType);
        System.out.println("AC: "              + (hasAC ? "Yes" : "No"));
        System.out.println("Free breakfast: "  + (freeBreakfast ? "Yes" : "No"));
        System.out.println("Charge per day: "  + pricePerDay);
    }

    /** Convierte un número de habitación ingresado por el usuario en índice interno. */
    public int toIndex(int roomNumber) {
        return roomNumber - startRoomNumber;
    }

    /** Determina el RoomType a partir del número de habitación (1-60). */
    public static RoomType fromRoomNumber(int roomNumber) {
        for (RoomType rt : values()) {
            int idx = roomNumber - rt.startRoomNumber;
            if (idx >= 0 && idx < rt.capacity) return rt;
        }
        return null;
    }

    /** Muestra el menú de tipos de habitación. */
    public static void printMenu() {
        int i = 1;
        for (RoomType rt : values()) {
            System.out.println(i++ + ". " + rt.displayName);
        }
    }

    /** Obtiene un RoomType a partir de la opción del menú (1-4). */
    public static RoomType fromMenuOption(int option) {
        RoomType[] vals = values();
        if (option < 1 || option > vals.length) return null;
        return vals[option - 1];
    }
}
