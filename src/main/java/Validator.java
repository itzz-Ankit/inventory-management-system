public class Validator {
    public static void validateId(String id) throws InvalidInputException {
        if (id == null || id.trim().isEmpty()) throw new InvalidInputException("ID should not be empty.");
    }
    public static void validateName(String name) throws InvalidInputException {
        if (name == null || name.trim().isEmpty()) throw new InvalidInputException("Name should not be empty.");
    }
    public static void validateCategory(String category) throws InvalidInputException {
        if (category == null || category.trim().isEmpty()) throw new InvalidInputException("Category should not be empty.");
    }
    public static void validateQuantity(int quantity) throws InvalidInputException {
        if (quantity < 0) throw new InvalidInputException("Quantity cannot be negative.");
    }
    public static void validatePrice(double price) throws InvalidInputException {
        if (Double.isNaN(price) || Double.isInfinite(price) || price <= 0) throw new InvalidInputException("Price must be greater than zero.");
    }
}