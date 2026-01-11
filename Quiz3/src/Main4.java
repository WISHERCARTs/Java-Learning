public class Main4 {
	public static void main(String[]agrs) {
		
	
	TrainTicket[] tickets = new TrainTicket[3];
	
	try {
		tickets[0] = new RegularTicket("Alice", 100);
	} catch (IllegalArgumentException e) {
		System.out.println("Error: " + e.getMessage());
	}
	
	try {
		tickets[1] = new StudentTicket("Bob", 80);
	} catch (IllegalArgumentException e) {
		System.out.println("Error: " + e.getMessage());
	}
	
	try {
		tickets[2] = new StudentTicket("BYNA", -120);
	} catch (IllegalArgumentException e) {
		System.out.println("Error: " + e.getMessage());
	}
	
	for (TrainTicket ticket : tickets) {
		if (ticket != null) {
			System.out.println("Passenger:" + ticket.passengerName + " -> " + ticket.getFinalPrice() + " Baht");
		}
	}
	
	}
} 