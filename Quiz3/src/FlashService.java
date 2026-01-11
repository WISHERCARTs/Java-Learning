public class FlashService extends ParcelService implements Billable {
	
	 public FlashService(double weightInKg) {
		 super("FlashService" , weightInKg);
	 }
	 
	 @Override
	 public double getRatePerKg() {
		 return 35.0;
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