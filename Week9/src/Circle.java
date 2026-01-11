//Name: Wish Nakthong
//ID: 6787074
//Section: 2


public class Circle extends Shape{
	
	private double radius;
   
	public Circle() {
		this.radius = 0;
	}
	
	public Circle(String color ,double radius) {
		super(color);
		this.radius = radius;
	}
	
	// Overload Method ที่รับ base และ height
	public double getArea(double radius) {
		return 3.14 * (radius * radius); //Math.PI
	}
//	Overloading vs Overriding
//	Feature	Overloading	Overriding
//	อยู่ในคลาสเดียวกัน	✅ ใช่	❌ ไม่ใช่ (ต้องมีการสืบทอด)
//	ใช้ชื่อเมทอดเหมือนกัน	✅ ใช่	✅ ใช่
//	พารามิเตอร์ต้องแตกต่างกัน	✅ ใช่	❌ ไม่ใช่ (ต้องเหมือนกันเป๊ะ)
//	return type ต้องเหมือนกัน	❌ ไม่จำเป็น	✅ ต้องเหมือนกัน
//	ใช้ @Override ได้ไหม	❌ ไม่ได้ใช้	✅ ควรใช้

	
	@Override
	public double getArea() {
		return 3.14 * (radius * radius);
	}
	public String toString() {
		return "Circle[radius=" + radius + "," + super.toString() + "]";
	}
}