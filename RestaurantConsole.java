import java.util.Scanner;

// The only class that reads input and prints.
public class RestaurantConsole {

    private final Restaurant restaurant = new Restaurant("My Restaurant");
    private final Scanner scanner = new Scanner(System.in);

    public void run() {
        loadSampleData();
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose: ");
            try {
                switch (choice) {
                    case 1:
                        showMenu();
                        break;
                    case 2:
                        startOrder();
                        break;
                    case 3:
                        addToOrder();
                        break;
                    case 4:
                        removeFromOrder();
                        break;
                    case 5:
                        showBill();
                        break;
                    case 6:
                        addMenuItem();
                        break;
                    case 0:
                        running = false;
                        break;
                    default:
                        System.out.println("That option does not exist.");
                        break;
                }
            } catch (IllegalArgumentException e) {
                // The model classes throw this when something is not allowed.
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.println("Goodbye!");
    }

    private void showMenu() {
        System.out.println("--- Menu ---");
        for (MenuItem item : restaurant.getMenu()) {
            System.out.println(item);
        }
    }

    private void addMenuItem() {
        System.out.println("--- Add a NEW item to the menu ---");
        int type = readInt("1 = Drink, 2 = Dish: ");
        String code = readLine("Code: ");
        String name = readLine("Name: ");
        double price = readDouble("Price: ");
        if (type == 1) {
            int s = readInt("Size (1 = small, 2 = medium, 3 = large): ");
            Size size;
            if (s == 1) {
                size = Size.SMALL;
            } else if (s == 2) {
                size = Size.MEDIUM;
            } else if (s == 3) {
                size = Size.LARGE;
            } else {
                throw new IllegalArgumentException("Size must be 1, 2 or 3.");
            }
            restaurant.addMenuItem(new Drink(code, name, price, size));
        } else if (type == 2) {
            int portions = readInt("Portions: ");
            restaurant.addMenuItem(new Dish(code, name, price, portions));
        } else {
            throw new IllegalArgumentException("Type must be 1 or 2.");
        }
        System.out.println("Added to the menu.");
    }

    private void startOrder() {
        String customer = readLine("Customer name: ");
        int number = restaurant.startOrder(customer);
        System.out.println("Started order number " + number + ".");
        showMenu();
        // Keep asking for items until the user types done.
        while (true) {
            String code = readLine("Item code (or done to finish): ");
            if (code.trim().equalsIgnoreCase("done")) {
                break;
            }
            try {
                restaurant.addToOrder(number, code);
                System.out.println("Added.");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        printBill(number);
    }

    private void addToOrder() {
        int number = readInt("Order number: ");
        restaurant.getOrder(number); // stops here with an error if the order does not exist
        showMenu();
        String code = readLine("Item code: ");
        restaurant.addToOrder(number, code);
        System.out.println("Added.");
    }

    private void removeFromOrder() {
        int number = readInt("Order number: ");
        System.out.println("--- Items in order " + number + " ---");
        for (MenuItem item : restaurant.getOrder(number).getItems()) {
            System.out.println(item);
        }
        String code = readLine("Item code: ");
        restaurant.removeFromOrder(number, code);
        System.out.println("Removed.");
    }

    private void showBill() {
        int number = readInt("Order number: ");
        printBill(number);
    }

    private void printBill(int number) {
        Order order = restaurant.getOrder(number);
        System.out.println("--- Bill for " + order.getCustomer() + " (order " + number + ") ---");
        for (MenuItem item : order.getItems()) {
            System.out.println(item);
        }
        System.out.println("TOTAL: " + String.format("%.2f", order.getTotal()));
    }

    private void printMenu() {
        System.out.println();
        System.out.println("=== " + restaurant.getName() + " ===");
        System.out.println("1. See the menu");
        System.out.println("2. Start a new order and pick items");
        System.out.println("3. Add an item to an order");
        System.out.println("4. Remove an item from an order");
        System.out.println("5. Show a bill");
        System.out.println("6. Add a NEW item to the menu");
        System.out.println("0. Quit");
    }

    private String readLine(String question) {
        System.out.print(question);
        return scanner.nextLine();
    }

    // Asks again until the user types a whole number.
    private int readInt(String question) {
        while (true) {
            try {
                return Integer.parseInt(readLine(question).trim());
            } catch (NumberFormatException e) {
                System.out.println("Please type a whole number.");
            }
        }
    }

    // Asks again until the user types a number like 2.5
    private double readDouble(String question) {
        while (true) {
            try {
                return Double.parseDouble(readLine(question).trim());
            } catch (NumberFormatException e) {
                System.out.println("Please type a number like 2.5");
            }
        }
    }

    // A few items so the menu is not empty at the start.
    private void loadSampleData() {
        restaurant.addMenuItem(new Drink("D1", "Cola", 2.0, Size.MEDIUM));
        restaurant.addMenuItem(new Dish("M1", "Pasta", 7.0, 1));
        restaurant.addMenuItem(new Dish("M2", "Pizza", 6.0, 2));
    }
}