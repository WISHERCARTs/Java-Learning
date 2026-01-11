package SportGame;

public class Product {
    private static int nextProductId = 1;
    private int productId;
    private String name;
    private double price;

    public Product(String name, double price) {
        this.productId = nextProductId++;
        this.name = name;
        this.price = price;
    }

    public int getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void displayInfo() {
        System.out.println("Product ID: " + productId + ", Name: " + name + ", Price: " + price);
    }
}
