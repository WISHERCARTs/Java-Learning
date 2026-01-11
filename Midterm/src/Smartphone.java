// Smartphone.java
// Wish Nakthong
// 6787074
// sec2

public class Smartphone extends Product {
    private double batteryLife;

    // Constructor
    public Smartphone(String name, double price, double batteryLife) {
        super(name, price);
        this.batteryLife = batteryLife;
    }

    // Getter and Setter for batteryLife
    public double getBatteryLife() {
        return batteryLife;
    }

    public void setBatteryLife(double batteryLife) {
        this.batteryLife = batteryLife;
    }

    // Override displayInfo() to include battery life
    @Override
    public void displayInfo() {
        System.out.println("Product ID: " + getProductId() + ", Name: " + getName() + ", Price: " + getPrice() + ", Battery Life: " + batteryLife + " hours");
    }
}
