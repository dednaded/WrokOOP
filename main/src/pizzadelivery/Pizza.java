
package pizzadelivery;

public class Pizza {
    private int pizzaId;
    private String name;
    private String size;
    private double price;
    private int stockQuantity;
    private boolean available;

    private static int totalPizzas = 0;

    public Pizza() {
        this(0, "Unknown Pizza", "Medium", 0.0, 0, false);
    }

    public Pizza(int pizzaId, String name, String size, double price, int stockQuantity, boolean available) {
        setPizzaId(pizzaId);
        setName(name);
        setSize(size);
        setPrice(price);
        setStockQuantity(stockQuantity);
        setAvailable(available);
        totalPizzas++;
    }

    public int getPizzaId() {
        return pizzaId;
    }

    public void setPizzaId(int pizzaId) {
        if (pizzaId >= 0) {
            this.pizzaId = pizzaId;
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        }
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        if (size != null && (size.equalsIgnoreCase("Small")
                || size.equalsIgnoreCase("Medium")
                || size.equalsIgnoreCase("Large"))) {
            this.size = size;
        }
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        }
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
        if (stockQuantity >= 0) {
            this.stockQuantity = stockQuantity;
        }
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public boolean isInStock() {
        return available && stockQuantity > 0;
    }

    public double getInventoryValue() {
        return price * stockQuantity;
    }

    public void restock(int quantity) {
        if (quantity > 0) {
            stockQuantity += quantity;
            available = true;
            System.out.println(name + " restocked. New quantity: " + stockQuantity);
        } else {
            System.out.println("Invalid restock quantity.");
        }
    }

    public void displayInfo() {
        System.out.println("Pizza ID: " + pizzaId);
        System.out.println("Name: " + name);
        System.out.println("Size: " + size);
        System.out.println("Price: " + price + " KZT");
        System.out.println("Stock: " + stockQuantity);
        System.out.println("Available: " + isInStock());
    }

    public static int getTotalPizzas() {
        return totalPizzas;
    }
}
