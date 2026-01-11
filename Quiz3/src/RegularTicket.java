public class RegularTicket extends TrainTicket {
	
	//con
	public RegularTicket(String passengerName, double baseFare) {
		super(passengerName , baseFare);
	}
	
	@Override
	public double getFinalPrice() {
		return baseFare;
	}
}