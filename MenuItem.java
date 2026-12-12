// Parent of Drink and Dish. Abstract, so we only create Drinks and Dishes.
public abstract class MenuItem {

    private final String code;
    private final String name;
    private final double basePrice;

    public MenuItem(String code, String name, double basePrice) {
        if (code.trim().isEmpty()) {
            throw new IllegalArgumentException("Code cannot be empty.");
        }
        if (name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        if (basePrice < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        this.code = code.trim().toUpperCase();
        this.name = name.trim();
        this.basePrice = basePrice;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getBasePrice() {
        return basePrice;
    }

    // Each subclass works out its own price.
    public abstract double finalPrice();

    @Override
    public String toString() {
        return code + "  " + name + "  " + String.format("%.2f", finalPrice());
    }

    // Two items are the same if they have the same code.
    @Override
    public boolean equals(Object other) {
        if (!(other instanceof MenuItem)) {
            return false;
        }
        MenuItem that = (MenuItem) other;
        return code.equals(that.code);
    }

    @Override
    public int hashCode() {
        return code.hashCode();
    }
}