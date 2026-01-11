//Name: Wish Nakthong
//ID: 6787074
//Section: 2


public class Rectangle extends Shape{
	
	private double length;
	private double width;
	
	// Default Constructor
	public Rectangle() {
		super();
		length = 0;
		width = 0;
	}
	// Constructor ที่รับค่า color, length, width
	public Rectangle(String color, double length, double width) {
	   super(color);
	   this.length = length;
	   this.width = width;
	   
	}
	
	// Overload Method ที่รับ length และ width
	public double getArea(double length, double width) {
		return length * width;
	}
	
	
	// Override getArea()
	@Override
	public double getArea() {
		return length * width;
	}
	
	// Override toString()
	public String toString() {
		return "Rectangle[length=" + length + ",width=" + width + "," + super.toString() + "]";
	}
}