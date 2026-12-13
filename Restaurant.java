import java.util.ArrayList;
import java.util.List;

// Keeps the menu and the orders. Order numbers start at 1.
public class Restaurant {

    private final String name;
    private final List<MenuItem> menu = new ArrayList<>();
    private final List<Order> orders = new ArrayList<>();

    public Restaurant(String name) {
        if (name.trim().isEmpty()) {
            throw new IllegalArgumentException("Restaurant name cannot be empty.");
        }
        this.name = name.trim();
    }

    public String getName() {
        return name;
    }

    public void addMenuItem(MenuItem item) {
        if (menu.contains(item)) {
            throw new IllegalArgumentException("The code " + item.getCode() + " is already used.");
        }
        menu.add(item);
    }

    public MenuItem findItem(String code) {
        for (MenuItem item : menu) {
            if (item.getCode().equals(code.trim().toUpperCase())) {
                return item;
            }
        }
        throw new IllegalArgumentException("There is no item with code " + code + ".");
    }

    public Order getOrder(int number) {
        if (number < 1 || number > orders.size()) {
            throw new IllegalArgumentException("There is no order number " + number + ".");
        }
        return orders.get(number - 1);
    }

    // Creates the order and returns its number.
    public int startOrder(String customer) {
        orders.add(new Order(customer));
        return orders.size();
    }

    public void addToOrder(int number, String code) {
        getOrder(number).add(findItem(code));
    }

    public void removeFromOrder(int number, String code) {
        boolean removed = getOrder(number).remove(findItem(code));
        if (!removed) {
            throw new IllegalArgumentException("That item is not in order " + number + ".");
        }
    }

    public List<MenuItem> getMenu() {
        return new ArrayList<>(menu);
    }
}