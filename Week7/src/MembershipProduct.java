//Name: Wish Nakthong
//ID: 6787074
//Section: 2

public class MembershipProduct extends Product {
    private boolean requiresMembership; // ระบุว่าสินค้าต้องเป็นสมาชิกหรือไม่

    // Constructor กำหนดชื่อสินค้า ราคา และสถานะว่าต้องเป็นสมาชิกหรือไม่
    public MembershipProduct(String name, double price, boolean requiresMembership) {
        super(name, price);
        this.requiresMembership = requiresMembership;
        System.out.println("Membership-restricted product is created ...");
    }

    // ตรวจสอบว่าลูกค้าเป็นสมาชิกหรือไม่
    public boolean canPurchase(boolean isMember) {
        return !requiresMembership || isMember; // ถ้าไม่ต้องเป็นสมาชิก หรือเป็นสมาชิกอยู่แล้ว ให้ซื้อได้
    }

    // Override toString() เพื่อแสดงว่าสินค้าต้องใช้สมาชิกหรือไม่
    public String toString() {
        return super.toString() + ", Requires Membership: " + requiresMembership;
    }
}

