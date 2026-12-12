// A dish. The price is the base price times the portions.
public class Dish extends MenuItem {

    private final int portions;

    public Dish(String code, String name, double basePrice, int portions) {
        super(code, name, basePrice);
        if (portions < 1) {
            throw new IllegalArgumentException("Portions must be at least 1.");
        }
        this.portions = portions;
    }

    @Override
    public double finalPrice() {
        return getBasePrice() * portions;
    }

    @Override
    public String toString() {
        return super.toString() + " (portions: " + portions + ")";
    }
}