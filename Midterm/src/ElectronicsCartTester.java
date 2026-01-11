//Wish Nakthong
//6787074
//sec2

public class ElectronicsCartTester {
    public static void main(String[] args) {
        Cart cart = new Cart();

        // TODO: สร้างอ็อบเจกต์ของ Laptop (MacBook Air และ Dell XPS) และเพิ่มลงใน Cart
        Laptop MacBook_Ai = new Laptop("mac",5555,"m1");
        Laptop Dell_XPS = new Laptop("mac",5555,"m1");
        cart.addItem(MacBook_Ai);
        cart.addItem(Dell_XPS);
        // TODO: เรียกใช้เมธอด displayOrder() และ calculateTotal() เพื่อแสดงผลสินค้าและราคารวม
        cart.displayOrder();
        System.out.println();

        // TODO: สร้างอ็อบเจกต์ของ Smartphone (iPhone 13 และ Samsung S22) และเพิ่มลงใน Cart
        Smartphone iPhone_13 = new Smartphone("iPhone",5555.0,20.0);
        Smartphone Samsung_S22 = new Smartphone("Samsung",5555.0,20.00);
        cart.addItem(iPhone_13);
        cart.addItem(Samsung_S22);
        cart.displayOrder();
        // TODO: เรียกใช้เมธอด displayOrder() และ calculateTotal() เพื่อแสดงผลสินค้าและราคารวมอีกครั้ง
        cart.displayOrder();
        System.out.println("a");
    }
}