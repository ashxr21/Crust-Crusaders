package Aggregation.RestaurantFolder;

import java.util.Scanner;

public class MainResto {
    public static void main(String[]args){

        Scanner input = new Scanner(System.in);


        System.out.println("===============================================\n");
        System.out.println("\t\tCrust Crusaders");
        System.out.println("\n===============================================");
        System.out.println();
        System.out.println("\t\t🐔🍗MAIN MENU");
        System.out.println("\n-----------------------------------------------");
        System.out.println();

        System.out.print("Enter Customer Name: ");
        String customerName = input.nextLine();

        Restaurant resto = new Restaurant();
        Receipt receipt = new Receipt();
        Order order = new Order(customerName);

        boolean running = true;
        while (running) {
        System.out.println("\n-----------------------------------------\n");
        
        System.out.println("""
                            1.View Menu
                            2. Add Item to Order
                            3. Remove Item from Order
                            4. View Current Order
                            5. Checkout
                            6. Exit
                            """);
        
        System.out.println("-----------------------------------------");

        System.out.print("Enter Choice: ");
        int choice = input.nextInt();

        switch(choice){
            case 1:
                resto.displayMenu();
                break;
            case 2:
                int itemChoice = resto.displayMenu();
                MenuItem selected = resto.getMenuItem(itemChoice);
                order.addItem(selected);
                break;
            case 3:
                order.displayOrder();
                System.out.println("Select an item to remove: ");
                int removeChoice = input.nextInt();
                order.removeItem(removeChoice);
                break;
            case 4:
                order.displayOrder();
                break;
            case 5:
                order.processPayment();
                System.out.println("Total: $" + order.calculateTotal());
                order.processPayment();
                break;
            case 6:
                running = false;
                break;
            default:
                System.out.println("Invalid Choice");
                break;
        }

    }
        input.close();
    }
}
