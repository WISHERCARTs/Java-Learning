public class ProductManager {
	
	public static void main(String[] args) {
		ProductReader.reader("stock.txt");
		if(ProductReader.getStock().size() != 0) {
			System.out.println("รายการสินค้า:");
			for(String a:ProductReader.getStock()) {
				System.out.println(a);
			}
			
		}else {
			System.out.println("ไม่พบไฟล์สินค้า");
		}
		
		System.out.println("จำนวนสินค้าทั้งหมด: " + ProductReader.getStock().size() + " ชิ้น");
	}
}