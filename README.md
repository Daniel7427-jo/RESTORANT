# Restaurant Orders

A console program for a small restaurant. You can see the menu, add your own
items to it, start orders for customers, add and remove items, and print a bill.


## How to run

You need Java 8 or newer.

From the command line:

```
git clone https://github.com/Abdul077-1/<repository-name>.git
cd <repository-name>/src
javac *.java
java Main
```

In Eclipse: File, Import, Existing Projects into Workspace, choose the cloned
folder, then right-click `Main.java`, Run As, Java Application.

## Menu

1. See the menu
2. Start a new order and pick items
3. Add an item to an order
4. Remove an item from an order
5. Show a bill
6. Add a NEW item to the menu
0. Quit

A few sample menu items are created when the program starts. Orders are
created by the user.

## Classes

| Class | What it does |
|---|---|
| `MenuItem` (abstract) | code, name, price; each subclass works out its own `finalPrice()` |
| `Drink` | a menu item with a `Size`; the size changes the price |
| `Dish` | a menu item with portions; the portions change the price |
| `Size` (enum) | SMALL, MEDIUM, LARGE, each with a label and an extra price |
| `Order` | one customer's order; owns the list of items and the total |
| `Restaurant` | owns the menu and the orders |
| `RestaurantConsole` | the only class that reads input and prints |

## Class diagram

```mermaid
classDiagram
    class MenuItem {
        <<abstract>>
        -String code
        -String name
        -double basePrice
        +finalPrice() double
    }
    class Drink { -Size size }
    class Dish { -int portions }
    class Size {
        <<enumeration>>
        SMALL
        MEDIUM
        LARGE
    }
    class Order {
        -String customer
        -List~MenuItem~ items
        +getTotal() double
    }
    class Restaurant {
        -List~MenuItem~ menu
        -List~Order~ orders
    }
    class RestaurantConsole
    MenuItem <|-- Drink
    MenuItem <|-- Dish
    Drink --> Size
    Order o-- MenuItem
    Restaurant o-- Order
    Restaurant o-- MenuItem
    RestaurantConsole --> Restaurant
```

## Who built what

- Abdul Makishti (Abdul077-1): `Size`, `MenuItem`, `Drink`, `Dish`
- Daniel Rami (Daniel7427-jo): `Order`, `Restaurant`, `RestaurantConsole`, `Main`
- Both: README and class diagram

