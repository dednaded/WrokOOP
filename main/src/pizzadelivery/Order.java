
package pizzadelivery;

public class Order {
    private int orderId;
    private Customer customer;
    private Pizza pizza;
    private int quantity;
    private String deliveryAddress;
    private double totalPrice;
    private boolean delivered;
    private boolean placed;

    public Order() {
        this(0, new Customer(), new Pizza(), 0, "Not provided", 0.0, false, false);
    }

    public Order(int orderId, Customer customer, Pizza pizza, int quantity,
                 String deliveryAddress, double totalPrice, boolean delivered, boolean placed) {
        setOrderId(orderId);
        setCustomer(customer);
        setPizza(pizza);
        setQuantity(quantity);
        setDeliveryAddress(deliveryAddress);
        setTotalPrice(totalPrice);
        setDelivered(delivered);
        setPlaced(placed);
    }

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
        if (deliveryAddress != null && !deliveryAddress.trim().isEmpty()) {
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

    public boolean isPlaced() {
        return placed;
    }

    public void setPlaced(boolean placed) {
        this.placed = placed;
    }

    public double calculateTotal() {
        if (pizza == null || quantity <= 0) {
            return 0.0;
        }

        double total = pizza.getPrice() * quantity;

        if (customer != null && customer.isEligibleForDiscount()) {
            total = total * 0.9;
        }

        return total;
    }

    public boolean placeOrder() {
        if (placed) {
            System.out.println("This order has already been placed.");
            return false;
        }

        if (customer == null || pizza == null || quantity <= 0
                || deliveryAddress == null || deliveryAddress.trim().isEmpty()) {
            System.out.println("Invalid order information.");
            return false;
        }

        if (!pizza.isInStock() || pizza.getStockQuantity() < quantity) {
            System.out.println("Not enough pizza in stock.");
            return false;
        }

        totalPrice = calculateTotal();
        pizza.setStockQuantity(pizza.getStockQuantity() - quantity);

        if (pizza.getStockQuantity() == 0) {
            pizza.setAvailable(false);
        }

        customer.addLoyaltyPoints((int) totalPrice / 100);
        placed = true;

        System.out.println("Order successfully placed!");
        return true;
    }

    public void completeDelivery() {
        if (placed && !delivered) {
            delivered = true;
            System.out.println("Order #" + orderId + " has been delivered.");
        } else {
            System.out.println("Order cannot be delivered.");
        }
    }

    public void displayInfo() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customer.getFullName());
        System.out.println("Pizza: " + pizza.getName());
        System.out.println("Quantity: " + quantity);
        System.out.println("Address: " + deliveryAddress);
        System.out.println("Total price: " + totalPrice + " KZT");
        System.out.println("Placed: " + placed);
        System.out.println("Delivered: " + delivered);
    }
}
