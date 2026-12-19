import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        InventoryService service = new InventoryService();
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== Inventory Manager ===");
            System.out.println("1. Add Item\n2. View All Items (Sorted by Price)\n3. Search Item by ID\n4. Update Stock / Price\n5. Delete Item\n6. Low Stock Alert\n7. Exit");
            System.out.print("Choose an option: ");
            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                switch (choice) {
                    case 1:
                        System.out.print("Enter ID: ");
                        String id = scanner.nextLine().trim();
                        Validator.validateId(id);


                        System.out.print("Enter name: "); String name = scanner.nextLine().trim(); Validator.validateName(name);
                        System.out.print("Enter category: "); String category = scanner.nextLine().trim(); Validator.validateCategory(category);
                        System.out.print("Enter quantity: "); int quantity = Integer.parseInt(scanner.nextLine().trim()); Validator.validateQuantity(quantity);
                        System.out.print("Enter price: "); double price = Double.parseDouble(scanner.nextLine().trim()); Validator.validatePrice(price);
                        service.addItem(new Item(id, name, category, quantity, price)); System.out.println("Item added."); break;
                    case 2:
                        List<Item> items = service.getAllItemsSortedByPrice();
                        if (items.isEmpty()) System.out.println("Inventory is empty."); else for (Item item : items) System.out.println(item);
                        break;
                    case 3:
                        System.out.print("Enter ID: "); String searchId = scanner.nextLine().trim(); Validator.validateId(searchId); System.out.println(service.getItemById(searchId)); break;
                    case 4:
                        System.out.print("Enter ID: "); String updateId = scanner.nextLine().trim(); Validator.validateId(updateId);
                        System.out.print("Enter new quantity: "); int newQuantity = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Enter new price: "); double newPrice = Double.parseDouble(scanner.nextLine().trim());
                        service.updateItem(updateId, newQuantity, newPrice); System.out.println("Item updated."); break;
                    case 5:
                        System.out.print("Enter ID: "); String deleteId = scanner.nextLine().trim(); Validator.validateId(deleteId); service.deleteItem(deleteId); System.out.println("Item deleted."); break;
                    case 6:
                        System.out.print("Enter low-stock threshold: "); int threshold = Integer.parseInt(scanner.nextLine().trim());
                        List<Item> lowStock = service.getLowStockItems(threshold);
                        if (lowStock.isEmpty()) System.out.println("No low-stock items."); else for (Item item : lowStock) System.out.println(item);
                        break;
                    case 7: System.out.println("Exiting."); scanner.close(); return;
                    default: System.out.println("Invalid choice.");
                }
            } catch (InvalidInputException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number.");
            }
        }
    }
}