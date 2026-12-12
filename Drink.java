// A drink. The price depends on the size.
public class Drink extends MenuItem {

    private final Size size;

    public Drink(String code, String name, double basePrice, Size size) {
        super(code, name, basePrice);
        this.size = size;
    }

    @Override
    public double finalPrice() {
        return getBasePrice() + size.getExtraPrice();
    }

    @Override
    public String toString() {
        return super.toString() + " (" + size.getLabel() + ")";
    }
}