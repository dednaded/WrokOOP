
package pizzadelivery;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("====================================");
        System.out.println("   PIZZA DELIVERY MANAGEMENT SYSTEM");
        System.out.println("====================================");

        // PART 1: CREATE PIZZA OBJECTS

        System.out.println("\n--- PIZZA MENU ---");

        // No-argument constructor
        Pizza defaultPizza = new Pizza();

        // Parameterized constructors
        Pizza pizza1 = new Pizza(
                1, "Margherita", "Medium",
                2500, 20, true
        );

        Pizza pizza2 = new Pizza(
                2, "Pepperoni", "Large",
                4000, 15, true
        );

        Pizza pizza3 = new Pizza(
                3, "Four Cheese", "Small",
                3000, 10, true
        );

        defaultPizza.displayInfo();

        // Getter and setter demonstration
        System.out.println("Old price: " + pizza1.getPrice());

        pizza1.setPrice(2700);

        System.out.println("New price: " + pizza1.getPrice());

        // Pizza methods
        System.out.println("Available: " + pizza1.isInStock());

        System.out.println("Inventory value: "
                + pizza1.getInventoryValue());

        pizza1.restock(5);

        System.out.println("Updated stock: "
                + pizza1.getStockQuantity());


        // PART 2: CUSTOMER CREATION

        System.out.println("\n--- CUSTOMER REGISTRATION ---");

        Customer defaultCustomer = new Customer();
        defaultCustomer.displayInfo();

        System.out.print("Enter customer ID: ");
        int customerId = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter your full name: ");
        String fullName = scanner.nextLine();

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter phone number: ");
        String phone = scanner.nextLine();

        Customer customer1 = new Customer(
                customerId, fullName, age, phone, 50
        );

        System.out.println("\nCustomer information:");
        customer1.displayInfo();

        // Demonstrate state modification
        System.out.println("Old name: "
                + customer1.getFullName());

        customer1.setFullName("Updated " + fullName);

        System.out.println("New name: "
                + customer1.getFullName());

        // Customer methods
        System.out.println("Discount eligible: "
                + customer1.isEligibleForDiscount());

        customer1.addLoyaltyPoints(100);

        customer1.redeemLoyaltyPoints(30);

        System.out.println("Current points: "
                + customer1.getLoyaltyPoints());


        // PART 3: PIZZA ARRAY AND LOOP

        System.out.println("\n--- PIZZA MENU LIST ---");

        Pizza[] pizzas = {pizza1, pizza2, pizza3};

        for (int i = 0; i < pizzas.length; i++) {

            System.out.println("\nPizza number: " + (i + 1));

            pizzas[i].displayInfo();

            System.out.println("Inventory value: "
                    + pizzas[i].getInventoryValue());
        }


        // PART 4: CREATE ORDER

        System.out.println("\n--- NEW DELIVERY ORDER ---");

        // No-argument constructor
        Order defaultOrder = new Order();

        defaultOrder.displayInfo();

        System.out.print("Choose pizza ID (1-3): ");
        int selectedId = scanner.nextInt();

        System.out.print("Enter quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter delivery address: ");
        String address = scanner.nextLine();

        // Find selected pizza
        Pizza selectedPizza = null;

        for (int i = 0; i < pizzas.length; i++) {

            if (pizzas[i].getPizzaId() == selectedId) {
                selectedPizza = pizzas[i];
                break;
            }
        }

        if (selectedPizza != null) {

            Order order1 = new Order(
                    101,
                    customer1,
                    selectedPizza,
                    quantity,
                    address,
                    0.0,
                    false
            );

            System.out.println("\nOrder before placing:");
            order1.displayInfo();

            System.out.println("Calculated price: "
                    + order1.calculateTotal() + " KZT");

            // Place order
            boolean success = order1.placeOrder();

            if (success) {

                System.out.println("\nOrder after placing:");
                order1.displayInfo();

                System.out.println("Updated stock: "
                        + selectedPizza.getStockQuantity());

                System.out.println("Customer points: "
                        + customer1.getLoyaltyPoints());

                // Complete delivery
                order1.completeDelivery();

                System.out.println("\nFinal order status:");
                order1.displayInfo();
            }

        } else {
            System.out.println("Pizza not found!");
        }


        // PART 5: STATIC METHOD

        System.out.println("\n--- SYSTEM INFORMATION ---");

        // Static method accessed through class name
        System.out.println("Total created pizzas: "
                + Pizza.getTotalPizzas());


        // END
        System.out.println("\n====================================");
        System.out.println("       THANK YOU FOR ORDERING!");
        System.out.println("====================================");

        scanner.close();
    }
}
