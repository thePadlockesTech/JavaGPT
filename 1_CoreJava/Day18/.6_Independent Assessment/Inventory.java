import java.lang.reflect.Array;
import java.util.ArrayList;

public class Inventory {
    private ArrayList<Item> inventoryItems = new ArrayList<>();

    public void addItem(Item item){
        inventoryItems.add(item);
    }

    public void removeItem(Item item) {
        inventoryItems.remove(item);
    }
}
