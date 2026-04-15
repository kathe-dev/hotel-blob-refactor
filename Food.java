import java.io.Serializable;

public class Food implements Serializable {
    private static final long serialVersionUID = 1L;

    private int itemNo;
    private int quantity;
    private float price;

    private static final float[] PRICES = {0, 50, 60, 70, 30}; // índice 0 no usado
    public static final String[] NAMES = {"", "Sandwich", "Pasta", "Noodles", "Coke"};

    public Food(int itemNo, int quantity) {
        this.itemNo = itemNo;
        this.quantity = quantity;
        if (itemNo >= 1 && itemNo <= 4) {
            this.price = quantity * PRICES[itemNo];
        }
    }

    public int getItemNo()    { return itemNo; }
    public int getQuantity()  { return quantity; }
    public float getPrice()   { return price; }
}
