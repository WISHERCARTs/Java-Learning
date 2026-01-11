public abstract class ParcelService {
	public String serviceName;
	public double weightInKg;
	
	public ParcelService(String serviceName , double weightInKg) {
		if (weightInKg < 0) {
			throw new IllegalArgumentException("Invalid weight: " + weightInKg);
		}
		this.serviceName = serviceName;
		this.weightInKg = weightInKg;
	
	}
	public abstract double getRatePerKg();
}