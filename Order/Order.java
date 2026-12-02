package Aggregation.RestaurantFolder;
import java.util.*;


public class Order{
    ArrayList<MenuItem> orderedItems = new ArrayList<>();
    Receipt receipt = new Receipt();
    Scanner input = new Scanner(System.in);

    String customerName;

    public Order(String customerName) {
        this.customerName = customerName;
    }

    public void addItem(MenuItem item){
        
        orderedItems.add(item);
        System.out.println("========================================");
        System.out.println("✅" + item.name + " added to your order!");
        System.out.println();

        boolean choosing = true;

        while(choosing){
            System.out.println("-------------------------------------------------------");
            System.out.println("1. Order Another Item");
            System.out.println("2. View Current Order");
            System.out.println("3. Checkout");
            System.out.println("4. Return to Main Menu");
            System.out.println("-------------------------------------------------------");

            System.out.print("Choice: ");
            int choice = input.nextInt();

            switch(choice){
                case 1:
                    choosing = false;      // Go back to Restaurant
                    break;

                case 2:
                    displayOrder();       // View current order/Display Order
                    break;

                case 3:
                    System.out.println("Total: $" + calculateTotal());
                    processPayment();
                    choosing = false;
                    break;

                case 4:
                    choosing = false;
                    break;

            default:
                System.out.println("Invalid choice.");
            }
        }
    }
/* 
    public void displayOrder(){
        if(orderedItems.isEmpty()){
            System.out.println("No items ordered.");
            return;
        }
        System.out.println("\n=========== CURRENT ORDER ==========");
        for(MenuItem item:orderedItems){
            System.out.println(item.name + " - $" + item.price);
        }
    }
*/
public void displayOrder() {

    if (orderedItems.isEmpty()) {
        System.out.println("No items in your order.");
        return;
    }

        double subtotal = 0;

        System.out.println("=========================================================");
        System.out.println("                   CURRENT ORDER");
        System.out.println("=========================================================");
        System.out.println();
        System.out.println("---------------------------------------------------------");
        System.out.println("Item\t\t\t\t\t\tPrice");
        System.out.println("---------------------------------------------------------");
        System.out.println("Customer: " + customerName);

    for (MenuItem item : orderedItems) {

        System.out.println(item.name + "\t\t\t\t$" + item.price);

        subtotal = subtotal + item.price;
    }

        double tax = subtotal * 0.10;
        double total = subtotal + tax;

        System.out.println("---------------------------------------------------------");
        System.out.println("Subtotal:\t\t\t\t\t$" + subtotal);
        System.out.println("Tax (10%):\t\t\t\t\t$" + tax);
        System.out.println("---------------------------------------------------------");
        System.out.println("TOTAL:\t\t\t\t\t$" + total);
        System.out.println("=========================================================");
    }

    public double calculateTotal(){
        double total = 0;
        System.out.println("=========================================================");
        System.out.println("\t\t\tCHECKOUT");
        System.out.println("=========================================================");
        for (MenuItem item: orderedItems){
            System.out.println(item.name + " - $" + item.price);
            total += item.price;
        }
        return total;
    }

    public void removeItem(int choice) {
        orderedItems.remove(choice - 1);
    }

    public void processPayment(){
        displayOrder();

        double total = calculateTotal();

        System.out.print("Enter payment: $");
        double payment = input.nextDouble();

        receipt.printReceipt(this, payment);

        if(payment >= total){
            double change = payment - total;
            System.out.println("Payment Successful!");
            System.out.println("Change $" + change);
        } else {
            System.out.println("Insufficient Payment");
        }
    }
}
