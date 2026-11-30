#  Crust Crusaders — Restaurant Ordering System

A console-based restaurant ordering system built in **Java** to practice Object-Oriented Programming (OOP) principles including classes, objects, constructors, methods, object aggregation, and `ArrayList` collections.

---

###  Features

* **Interactive Menu Display:** Browse available restaurant items and prices.
* **Dynamic Order Management:** Add or remove items from an active customer order and review current selections anytime.
* **Automated Billing & Checkout:** Calculates subtotal, tax, grand total, and customer change upon payment.
* **Formatted Receipt Generation:** Outputs a detailed itemized receipt at the end of checkout.

---

###  Built With

* **Language:** Java (JDK)
* **Core Concepts:** Object-Oriented Programming (OOP), Class Aggregation, Constructors & Methods
* **Data Structures & I/O:** `ArrayList`, `Scanner`, `switch` statements, and control loops

---

###  Project Structure

| File | Responsibility |
| :--- | :--- |
| `MainResto.java` | Entry point; controls program flow and main menu navigation |
| `Restaurant.java` | Stores and displays the restaurant menu |
| `MenuItem.java` | Models an individual food item and its price |
| `Order.java` | Manages customer order items, totals, and payment processing |
| `Customer.java` | Stores customer profile/name details |
| `Receipt.java` | Formats and prints the final itemized receipt |

---

###  Sample Console Flow

```text
Welcome to Crust Crusaders
Enter Customer Name:
Asher

Main Menu
1. View Menu
2. Add Item to Order
3. Remove Item from Order
4. View Current Order
5. Checkout
6. Exit
