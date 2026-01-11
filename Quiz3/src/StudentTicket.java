public class StudentTicket extends TrainTicket {
	
	//con
	public StudentTicket(String passengerName, double baseFare) {
		super(passengerName , baseFare);
	}
	
	@Override
	public double getFinalPrice() {
		return baseFare * 0.8;
	}
}