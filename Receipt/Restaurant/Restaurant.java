package Aggregation.RestaurantFolder;
import java.util.*;


public class Restaurant {
    private ArrayList<MenuItem> menu = new ArrayList<>();

    Restaurant(){
        loadMenu();
    }

    private void loadMenu(){
        //Burgers   
        menu.add(new MenuItem("[1] Classic Burger", 5.99, "Burger"));
        menu.add(new MenuItem("[2] Cheeseburger", 6.99, "Burger"));
        menu.add(new MenuItem("[3] Double Bacon Cheese Burger", 8.49, "Burger"));

        //Pizzas
        menu.add(new MenuItem("[4] Pepperoni Pizza", 10.99, "Pizza"));
        menu.add(new MenuItem("[5] Hawaiian Pizza", 11.49, "Pizza"));
        menu.add(new MenuItem("[6] Double Spinach Pizza", 13.59, "Pizza"));
        menu.add(new MenuItem("[7] Supreme Pizza", 16.99, "Pizza"));
        
        //Wings
        menu.add(new MenuItem("[8] Buffalo", 7.99, "Wings"));
        menu.add(new MenuItem("[9] Soy Garlic", 7.99, "Wings"));
        menu.add(new MenuItem("[10] Honey Butter", 7.99, "Wings"));
        menu.add(new MenuItem("[11] BBQ", 7.99, "Wings"));
        
        //Drinks
        menu.add(new MenuItem("[12] Coke", 1.99, "Drink"));
        menu.add(new MenuItem("[13] Coke Zero", 1.99, "Drink"));
        menu.add(new MenuItem("[14] Iced Tea", 1.99, "Drink"));
        menu.add(new MenuItem("[15] Iced Coffee", 2.49, "Drink"));
        menu.add(new MenuItem("[16] Latte", 2.49, "Drink"));
        menu.add(new MenuItem("[17] Americano", 2.49, "Drink"));
        menu.add(new MenuItem("[18] Cappuchino", 2.49, "Drink"));
        menu.add(new MenuItem("[19] Vanilla Protein Shake", 3.99, "Drink"));
        menu.add(new MenuItem("[20] Chocolate Protein Shake", 3.99, "Drink"));
        menu.add(new MenuItem("[21] Caramel Protein Shake", 3.99, "Drink"));
        menu.add(new MenuItem("[22] Matcha Protein Shake", 3.99, "Drink"));

        //Desserts
        menu.add(new MenuItem("[23] Cookies & Cream Ice Cream", 2.49, "Dessert"));
        menu.add(new MenuItem("[24] Strawberry Cake", 2.49, "Dessert"));
        menu.add(new MenuItem("[25] Halo-Halo", 2.49, "Dessert"));
        menu.add(new MenuItem("[26] Leche Flan", 2.49, "Dessert"));
    }

    public int displayMenu(){
        Scanner input = new Scanner(System.in);

        System.out.println("===============================================\n");
        System.out.println("\t\tFOOD MENU");
        System.out.println("\n===============================================");

        System.out.println("\nBURGERS");
        System.out.println("--------------------");
        for(MenuItem item: menu){
            if(item.category == "Burger"){
                System.out.println(item.name + "- $" + item.price);
            }
        }
        System.out.println("\nPIZZAS");
        System.out.println("--------------------");
        for(MenuItem item : menu){
            if(item.category == "Pizza"){
                System.out.println(item.name + "- $" + item.price);
            }
        }
        System.out.println("\nWINGS");
        System.out.println("--------------------");
        for(MenuItem item : menu){
            if(item.category == "Wings"){
                System.out.println(item.name + "- $" + item.price);
            }
        }
        System.out.println("\nDRINKS");
        System.out.println("--------------------");
        for(MenuItem item : menu){
            if(item.category == "Drink"){
                System.out.println(item.name + "- $" + item.price);
            }
        }
        System.out.println("\nDESSERTS");
        System.out.println("--------------------");
        for(MenuItem item : menu){
            if(item.category == "Dessert"){
                System.out.println(item.name + "- $" + item.price);
            }
        }
        System.out.println();
        System.out.println("---------------------------------------------------------");
        System.out.println("0. Return to Main Menu");
        System.out.println("---------------------------------------------------------");

        System.out.print("\nSelect an Item:");
        return input.nextInt();

    }
        public MenuItem getMenuItem(int choice){
            return menu.get(choice - 1);
        }
}
