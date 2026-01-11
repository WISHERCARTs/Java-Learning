package Schooldev;

public class Course {
	private String title;
	private String description;
	private double price;
	private char level;
	
	public Course(String title, String description, double price, char level) {
		this.title = title;
		this.description = description;
		this.price = price;
		this.level = level;
		
	}
	
	public String getTitle() {
		return this.title;
	}
	
	public String getDescription() {
		return this.description;
	}
	
	public double getPrice() {
		return this.price;
	}
	
	public char getLevel() {
		return this.level;
	}
	
	public void setTitle(String title) {
		this.title = title;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	
	public void setPrice(double price) {
		this.price = price;
	}
	
	public void setLevel(char level) {
		this.level = level;
	}
	
	public String toString() {
		return "[title: " + title + " description: " + description  + "price: " + price + "level" + level +"]";
	}
}
