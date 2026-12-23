
package pizzadelivery;

public class Customer {
    private int customerId;
    private String fullName;
    private int age;
    private String phoneNumber;
    private int loyaltyPoints;

    public Customer() {
        this(0, "Unknown Customer", 18, "Not provided", 0);
    }

    public Customer(int customerId, String fullName, int age, String phoneNumber, int loyaltyPoints) {
        setCustomerId(customerId);
        setFullName(fullName);
        setAge(age);
        setPhoneNumber(phoneNumber);
        setLoyaltyPoints(loyaltyPoints);
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        if (customerId >= 0) {
            this.customerId = customerId;
        }
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        if (fullName != null && !fullName.trim().isEmpty()) {
            this.fullName = fullName;
        }
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 1 && age <= 120) {
            this.age = age;
        }
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber != null && !phoneNumber.trim().isEmpty()) {
            this.phoneNumber = phoneNumber;
        }
    }

    public int getLoyaltyPoints() {
        return loyaltyPoints;
    }

    public void setLoyaltyPoints(int loyaltyPoints) {
        if (loyaltyPoints >= 0) {
            this.loyaltyPoints = loyaltyPoints;
        }
    }

    public boolean isEligibleForDiscount() {
        return loyaltyPoints >= 100;
    }

    public void addLoyaltyPoints(int points) {
        if (points > 0) {
            loyaltyPoints += points;
            System.out.println("Added " + points + " loyalty points.");
        }
    }

    public boolean redeemLoyaltyPoints(int points) {
        if (points > 0 && points <= loyaltyPoints) {
            loyaltyPoints -= points;
            System.out.println("Successfully redeemed " + points + " points.");
            return true;
        }

        System.out.println("Not enough loyalty points.");
        return false;
    }

    public void displayInfo() {
        System.out.println("Customer ID: " + customerId);
        System.out.println("Name: " + fullName);
        System.out.println("Age: " + age);
        System.out.println("Phone: " + phoneNumber);
        System.out.println("Loyalty points: " + loyaltyPoints);
        System.out.println("Discount eligible: " + isEligibleForDiscount());
    }
}
