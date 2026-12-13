# Project card 

## Team

Team name: Restaurant

| Name | GitHub username |
|------|-----------------|
| Abdul Makishti | Abdul077-1 |
| Daniel Rami | Daniel7427-jo |

Repository: https://github.com/Daniel7427-jo/RESTORANT

## The idea

What the program does, in two sentences:

A console program for a small restaurant that keeps a menu of drinks and dishes and the orders customers make from it. Staff can add new items to the menu, take an order, change it, and print the bill with the total.

Who uses it, and what they want to get done:

Restaurant staff, such as a waiter or a cashier, who want to take a customer's order quickly and give them a correct bill.

## Classes

| Class | What it is responsible for, in one sentence |
|-------|---------------------------------------------|
| MenuItem | Keeps the code, name and price of one thing on the menu, and works out its final price. |
| Drink | A menu item with a size, which changes its price. |
| Dish | A menu item with a number of portions, which changes its price. |
| Size | The sizes a drink can have, each with a label and an extra price. |
| Order | Keeps one customer's items and works out the total. |
| Restaurant | Keeps the menu and the orders, and checks that every action is allowed. |

## Relationships

- Hierarchy: abstract class MenuItem with subclasses Drink and Dish.
  The method each subclass does differently: finalPrice(). A drink adds the extra price of its size, and a dish multiplies the price by its portions.
- Owns a list: Order holds a list of MenuItem and is the only class that changes it.
- Enum: Size with the constants SMALL, MEDIUM and LARGE, each carrying a label and an extra price.

## Menu

At least four actions:

1. See the menu
2. Start a new order and pick items
3. Add an item to an order
4. Remove an item from an order
5. Show a bill
6. Add a new item to the menu

## Sprint 2

What the finished program will do that this version will not, in one sentence:

Orders will be saved to a file and show a date and time, and staff will use a window instead of the console.

## Who builds what first

| Member | The part they build first |
|--------|---------------------------|
| Abdul Makishti | Size, MenuItem, Drink and Dish |
| Daniel Rami | Order, Restaurant and the console | 



