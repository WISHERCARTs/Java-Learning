
//Name: Wish Nakthong
//ID: 6787074
//Section: 2


import java.time.LocalTime;

public class TimeRestrictedProduct extends Product {
	private LocalTime startTime;
	private LocalTime endTime;
	
	//constructor รับค่าชื่อสินค้า ราคา และช่วงเวลาที่ซื้อได้
	public TimeRestrictedProduct(String name, double price, LocalTime startTime, LocalTime endTime) {
		super(name, price); // เรียก constructor ของ Product
		this.startTime = startTime;
		this.endTime = endTime;
		System.out.println("Time-restricted product is created ...");
		}
		
		// ตรวจสอบว่าสามารถซื้อได้หรือไม่ โดยเช็คว่าเวลาปัจจุบันอยู่ในช่วงเวลาขายหรือไม่
	public boolean isAvailable(LocalTime currentTime) {
	    return !currentTime.isBefore(startTime) && !currentTime.isAfter(endTime);
	    }
	    
	    // Override toString() เพื่อแสดงเวลาที่ซื้อได้
	    
	public String toString() {
	    return super.toString() + ", Available from: " + startTime + " to " + endTime;
	    
	    
	}
	
}
