public class Item {
    private final String id;
    private final String name;
    private final String category;
    private int quantity;
    private double price;

    public Item(String id, String name, String category, int quantity, double price) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.quantity = quantity;
        this.price = price;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return String.format("%s | %s | %s | Qty: %d | Price: Rs. %.2f", id, name, category, quantity, price);
    }
}