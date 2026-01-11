
public class EMSService extends ParcelService implements Billable{
	
	public EMSService(double weightInKg) {
		super("EMSService", weightInKg);
	}
	@Override
	public double getRatePerKg() {
        return 50.0;
	}
	
	@Override
	public double calculateBill() {
		return weightInKg * getRatePerKg();
	}
	
	@Override
	public String toString() {
		return serviceName + ": " + weightInKg + " kg → " + calculateBill() + " Baht";
	}
	
}
