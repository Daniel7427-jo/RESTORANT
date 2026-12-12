// The size of a drink. Each size has a label and an extra price.
public enum Size {
    SMALL("Small", 0.0),
    MEDIUM("Medium", 0.5),
    LARGE("Large", 1.0);

    private final String label;
    private final double extraPrice;

    Size(String label, double extraPrice) {
        this.label = label;
        this.extraPrice = extraPrice;
    }

    public String getLabel() {
        return label;
    }

    public double getExtraPrice() {
        return extraPrice;
    }
}