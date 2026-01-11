//Wish Nakthong
//6787074
//sec2

public class Laptop extends Product {

    private String processor;

    // TODO: เพิ่ม Constructor สำหรับกำหนดค่า name, price และ processor
    public Laptop(String name, double price, String processor) {
        super(name, price);
        this.processor = processor;
    }
    
    // TODO: เพิ่ม Getter และ Setter สำหรับ processor
    
    public void setProcessor(String processor) {
        this.processor = processor;
    }
    public String getProcessor() {
        return processor;
    }
    // TODO: Override เมธอด displayInfo() เพื่อแสดงข้อมูลสินค้า
    
    @Override
    
//    public void displayInfo() {
//        
//        return super.displayInfo();
//    }
    
    public void displayInfo() {
        System.out.println("Product ID: " + getProductId() + ", Name: " + getName() + ", Price: " + getPrice() + ", processor : " + processor);
    }

}