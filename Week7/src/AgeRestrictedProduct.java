//Name: Wish Nakthong
//ID: 6787074
//Section: 2

/**
 * 
 * Modify this class to inherit from Product class
 *
 */

public class AgeRestrictedProduct extends Product { // TODO 1: สืบทอดจาก Product
	private int minimumAge;

	// TODO 1: constructor
	public AgeRestrictedProduct(String name, double price, int minAge) {
		super(name, price); // เรียก constructor ของ superclass (Product)
		this.minimumAge = minAge;
		//
		System.out.println("Age-restricted product is created ...");
	}
	
	// TODO 2: setter and getter
	public void setMinimumAge(int age) {
		this.minimumAge = age;
		//
		//
	}
	
	public int getMinimumAge() {
		return this.minimumAge;
		//
		//
	}
	
	// TODO 3: check eligibility 
	public boolean isEligible(int age) {
		return age >= this.minimumAge;
		//
		//
		// return false;
	}

	// TODO 4: toString method
	@Override
	public String toString() {
		return super.toString() + ", Minimum Age: " + this.minimumAge;
		//
		//
		// return null; ใหออกมาจะเป็น ไม่มีค่า
	}
}