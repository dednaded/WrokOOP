
package pizzadelivery;

public class Order {

    private int orderId;
    private Customer customer;
    private Pizza pizza;
    private int quantity;
    private String deliveryAddress;
    private double totalPrice;
    private boolean delivered;

    // No-argument constructor
    public Order() {
        this(0, new Customer(), new Pizza(),
                0, "Unknown address", 0.0, false);
    }

    // Parameterized constructor
    public Order(int orderId, Customer customer, Pizza pizza,
                 int quantity, String deliveryAddress,
                 double totalPrice, boolean delivered) {

        setOrderId(orderId);
        setCustomer(customer);
        setPizza(pizza);
        setQuantity(quantity);
        setDeliveryAddress(deliveryAddress);
        setTotalPrice(totalPrice);
        setDelivered(delivered);
    }

    // Getters and setters
    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        if (orderId >= 0) {
            this.orderId = orderId;
        }
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        if (customer != null) {
            this.customer = customer;
        }
    }

    public Pizza getPizza() {
        return pizza;
    }

    public void setPizza(Pizza pizza) {
        if (pizza != null) {
            this.pizza = pizza;
        }
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity >= 0) {
            this.quantity = quantity;
        }
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        if (deliveryAddress != null &&
                !deliveryAddress.trim().isEmpty()) {
            this.deliveryAddress = deliveryAddress;
        }
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        if (totalPrice >= 0) {
            this.totalPrice = totalPrice;
        }
    }

    public boolean isDelivered() {
        return delivered;
    }

    public void setDelivered(boolean delivered) {
        this.delivered = delivered;
    }

    // Method 1: Calculate order price
    public double calculateTotal() {
        if (pizza == null) {
            return 0;
        }

        return pizza.getPrice() * quantity;
    }

    // Method 2: Place an order
    public boolean placeOrder() {

        if (customer == null || pizza == null ||
                quantity <= 0 || deliveryAddress == null ||
                deliveryAddress.trim().isEmpty()) {

            System.out.println("Invalid order information!");
            return false;
        }

        if (delivered) {
            System.out.println("Order already delivered!");
            return false;
        }

        if (!pizza.isInStock() ||
                pizza.getStockQuantity() < quantity) {

            System.out.println("Not enough pizzas in stock!");
            return false;
        }

        totalPrice = calculateTotal();

        // Reduce pizza stock
        pizza.setStockQuantity(
                pizza.getStockQuantity() - quantity
        );

        // Give loyalty points
        customer.addLoyaltyPoints((int) (totalPrice / 1000));

        System.out.println("Order placed successfully!");
        return true;
    }

    // Method 3: Complete delivery
    public void completeDelivery() {
        if (!delivered && totalPrice > 0) {
            delivered = true;
            System.out.println("Pizza delivered successfully!");
        } else {
            System.out.println("Delivery cannot be completed!");
        }
    }

    // Display order information
    public void displayInfo() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customer.getFullName());
        System.out.println("Pizza: " + pizza.getName());
        System.out.println("Quantity: " + quantity);
        System.out.println("Address: " + deliveryAddress);
        System.out.println("Total price: " + totalPrice + " KZT");
        System.out.println("Delivered: " + delivered);
        System.out.println("-------------------------");
    }
}
