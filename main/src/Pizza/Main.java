
package pizzadelivery;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("   PIZZA DELIVERY SYSTEM");
        System.out.println("================================");

        System.out.println("\n--- CUSTOMER REGISTRATION ---");

        System.out.print("Enter customer ID: ");
        int customerId = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter full name: ");
        String fullName = scanner.nextLine();

        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter phone number: ");
        String phoneNumber = scanner.nextLine();

        Customer customer = new Customer(customerId, fullName, age, phoneNumber, 0);

        Customer defaultCustomer = new Customer();

        System.out.println("\nDefault customer:");
        defaultCustomer.displayInfo();

        System.out.println("\nRegistered customer:");
        customer.displayInfo();

        System.out.println("\n--- CUSTOMER METHODS ---");

        System.out.println("Eligible for discount: " + customer.isEligibleForDiscount());

        customer.addLoyaltyPoints(150);

        System.out.println("Eligible for discount: " + customer.isEligibleForDiscount());

        customer.redeemLoyaltyPoints(50);

        System.out.println("Customer points: " + customer.getLoyaltyPoints());

        System.out.println("\n--- CUSTOMER GETTERS AND SETTERS ---");

        System.out.println("Old phone number: " + customer.getPhoneNumber());

        customer.setPhoneNumber("+77001234567");

        System.out.println("New phone number: " + customer.getPhoneNumber());

        System.out.println("\n--- PIZZA MENU ---");

        Pizza defaultPizza = new Pizza();

        Pizza pizza1 = new Pizza(1, "Margherita", "Small", 2500, 10, true);
        Pizza pizza2 = new Pizza(2, "Pepperoni", "Medium", 3500, 15, true);
        Pizza pizza3 = new Pizza(3, "Four Cheese", "Large", 4500, 8, true);

        Pizza[] pizzas = {pizza1, pizza2, pizza3};

        for (Pizza pizza : pizzas) {
            System.out.println("\n----------------");
            pizza.displayInfo();
            System.out.println("Inventory value: " + pizza.getInventoryValue());
            System.out.println("In stock: " + pizza.isInStock());
        }

        System.out.println("\n--- PIZZA METHODS ---");

        pizza1.restock(5);

        System.out.println("Updated stock: " + pizza1.getStockQuantity());

        System.out.println("\n--- PIZZA GETTERS AND SETTERS ---");

        System.out.println("Old price: " + pizza1.getPrice());

        pizza1.setPrice(2700);

        System.out.println("New price: " + pizza1.getPrice());

        System.out.println("\n--- ORDER CREATION ---");

        Order defaultOrder = new Order();

        System.out.println("Default order:");
        defaultOrder.displayInfo();

        System.out.println("\nAvailable pizzas:");

        for (Pizza pizza : pizzas) {
            System.out.println(
                    pizza.getPizzaId() + ". " +
                            pizza.getName() + " - " +
                            pizza.getPrice() + " KZT"
            );
        }

        System.out.print("\nEnter pizza ID: ");
        int selectedPizzaId = scanner.nextInt();

        System.out.print("Enter quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter delivery address: ");
        String address = scanner.nextLine();

        Pizza selectedPizza = null;

        for (Pizza pizza : pizzas) {
            if (pizza.getPizzaId() == selectedPizzaId) {
                selectedPizza = pizza;
                break;
            }
        }

        if (selectedPizza == null) {
            System.out.println("Pizza not found.");
        } else {
            Order order = new Order(
                    101,
                    customer,
                    selectedPizza,
                    quantity,
                    address,
                    0.0,
                    false,
                    false
            );

            System.out.println("\nOrder before placing:");
            order.displayInfo();

            System.out.println("\nCalculated total: " + order.calculateTotal() + " KZT");

            boolean success = order.placeOrder();

            if (success) {
                System.out.println("\nOrder after placing:");
                order.displayInfo();

                System.out.println("\nUpdated pizza stock:");
                System.out.println(selectedPizza.getStockQuantity());

                System.out.println("\nUpdated customer points:");
                System.out.println(customer.getLoyaltyPoints());

                System.out.println("\n--- DELIVERY ---");

                order.completeDelivery();

                System.out.println("\nFinal order information:");
                order.displayInfo();
            }
        }

        System.out.println("\n--- STATIC METHOD ---");

        System.out.println("Total Pizza objects created: " + Pizza.getTotalPizzas());

        System.out.println("\n================================");
        System.out.println("       PROGRAM FINISHED");
        System.out.println("================================");

        scanner.close();
    }
}
