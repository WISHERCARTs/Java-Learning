//Name: Wish Nakthong
//ID: 6787074
//Section: 2


public class Triangle extends Shape{
	
	private double base;
	private double height;
   
	public Triangle() {
		this.base = 0;
		this.height = 0;
	}
	
	public Triangle(String color ,double base ,double height) {
		super(color);
		this.base = base;
		this.height = height;
	}
	
	// Overload Method ที่รับ base และ height
	public double getArea(double base, double height) {
		return 0.5 * base * height;
	}
	
	@Override
	public double getArea() {
		return 0.5 * base * height;
	}
	public String toString() {
		return "Triangle[base=" + base + ",height=" + height + "," + super.toString() + "]";
	}
}