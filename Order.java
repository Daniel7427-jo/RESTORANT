import java.util.ArrayList;
import java.util.List;

// One customer's order. It owns the list of items.
public class Order {

    private final String customer;
    private final List<MenuItem> items = new ArrayList<>();

    public Order(String customer) {
        if (customer.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer name cannot be empty.");
        }
        this.customer = customer.trim();
    }

    public String getCustomer() {
        return customer;
    }

    public void add(MenuItem item) {
        items.add(item);
    }

    // Returns true if the item was in the order and got removed.
    public boolean remove(MenuItem item) {
        return items.remove(item);
    }

    public double getTotal() {
        double total = 0;
        for (MenuItem item : items) {
            total = total + item.finalPrice();
        }
        return total;
    }

    // Gives a copy, so nobody can change our real list.
    public List<MenuItem> getItems() {
        return new ArrayList<>(items);
    }
}