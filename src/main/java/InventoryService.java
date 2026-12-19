import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InventoryService {
    private final Map<String, Item> inventory = new HashMap<>();

    public void addItem(Item item) throws InvalidInputException {
        if (item == null) throw new InvalidInputException("Item cannot be null.");

        Validator.validateId(item.getId());
        Validator.validateName(item.getName());
        Validator.validateCategory(item.getCategory());
        Validator.validateQuantity(item.getQuantity());
        Validator.validatePrice(item.getPrice());

        if (inventory.containsKey(item.getId())) throw new InvalidInputException("Duplicate ID: " + item.getId());
        inventory.put(item.getId(), item);
    }

    public void updateItem(String id, int quantity, double price) throws InvalidInputException {
        Item item = getItemById(id);
        Validator.validateQuantity(quantity);
        Validator.validatePrice(price);
        item.setQuantity(quantity);
        item.setPrice(price);
    }

    public void deleteItem(String id) throws InvalidInputException {
        if (inventory.remove(id) == null) throw new InvalidInputException("Item ID '" + id + "' not found.");
    }

    public Item getItemById(String id) throws InvalidInputException {
        Item item = inventory.get(id);
        if (item == null) throw new InvalidInputException("Item ID '" + id + "' not found.");
        return item;
    }

    public List<Item> getAllItemsSortedByPrice() {
        List<Item> items = new ArrayList<>(inventory.values());
        items.sort(Comparator.comparingDouble(Item::getPrice));
        return items;
    }

    public List<Item> getLowStockItems(int threshold) throws InvalidInputException {
        Validator.validateQuantity(threshold);
        List<Item> lowStock = new ArrayList<>();
        for (Item item : inventory.values()) if (item.getQuantity() <= threshold) lowStock.add(item);
        return lowStock;
    }
}