public class Main3 {
	public static void main(String[] agrs) {
		Billable[] x = new Billable[3];
		
		try {
			x[0] = new EMSService(2.0);
		} catch (IllegalArgumentException e) {
			System.out.println("Error: " + e.getMessage());
		}
		
		try {
			x[1] = new FlashService(2.0);
		} catch (IllegalArgumentException e) {
			System.out.println("Error: " + e.getMessage());
		}
		
		try {
			x[2] = new FlashService(-3.0);
		} catch (IllegalArgumentException e) {
			System.out.println("Error: " + e.getMessage());
		}
		
		for (Billable xi : x) {
			if (xi != null) {
				System.out.println(xi);
			}
		}
	}
}