


//Wish Nakthong
//6787074
//sec2

import java.util.ArrayList;

public class Cart {
  private ArrayList<Product> items;

  public Cart() {
      items = new ArrayList<>();
  }

  public void addItem(Product p) {
      items.add(p);
  }

  // TODO: เพิ่มเมธอด displayOrder() เพื่อแสดงสินค้าทั้งหมดที่ถูกเพิ่มเข้ามา
  public void displayOrder() {
      for (Product a : items )
          a.displayInfo(); 
  }

  // TODO: เพิ่มเมธอด calculateTotal() เพื่อคำนวณราคารวมของสินค้าทั้งหมดในตะกร้า
  public double calculateTotal() {
      double totalPrice = 0;
      for(int i =0; i< items.size(); i++) {
          totalPrice += items.get(i).getPrice();
      }

      return totalPrice;
  }

  public void clear() {
      items.clear();
      System.out.println("Shopping Cart is cleared ... ");
  }
}