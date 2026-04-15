import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Room implements Serializable {
    private static final long serialVersionUID = 1L;

    private Guest primaryGuest;
    private Guest secondaryGuest; // solo para habitaciones dobles
    private List<Food> foodOrders = new ArrayList<>();

    public Room(Guest primaryGuest) {
        this.primaryGuest = primaryGuest;
    }

    public Room(Guest primaryGuest, Guest secondaryGuest) {
        this.primaryGuest   = primaryGuest;
        this.secondaryGuest = secondaryGuest;
    }

    public boolean isOccupied()          { return primaryGuest != null; }
    public Guest getPrimaryGuest()        { return primaryGuest; }
    public Guest getSecondaryGuest()      { return secondaryGuest; }
    public List<Food> getFoodOrders()     { return foodOrders; }

    public void addFoodOrder(Food food)   { foodOrders.add(food); }
}
