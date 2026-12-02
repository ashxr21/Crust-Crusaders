package Aggregation.RestaurantFolder;

public class Receipt {

    public void printReceipt(Order order, double payment) {

        double subtotal = 0;

        System.out.println("=========================================================");
        System.out.println("                  CRUST CRUSADERS");
        System.out.println("=========================================================");
        System.out.println();

        System.out.println("Customer: " + order.customerName);
        System.out.println();

        System.out.println("---------------------------------------------------------");
        System.out.println("Item\t\t\t\tPrice");
        System.out.println("---------------------------------------------------------");

        for (MenuItem item : order.orderedItems) {
            System.out.println(item.name + "\t\t$" + item.price);
            subtotal += item.price;
        }

        double tax = subtotal * 0.10;
        double total = subtotal + tax;
        double change = payment - total;

        System.out.println("---------------------------------------------------------");
        System.out.println("Subtotal:\t\t$" + subtotal);
        System.out.println("Tax (10%):\t\t$" + tax);
        System.out.println("TOTAL:\t\t\t$" + total);
        System.out.println("Payment:\t\t$" + payment);
        System.out.println("Change:\t\t\t$" + change);

        System.out.println();
        System.out.println("=========================================================");
        System.out.println("\t\tTHANK YOU FOR DINING WITH US!");
        System.out.println("=========================================================");
    }
}
