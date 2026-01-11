
public class UnitConverter {
	
	public double celsiusToFahrenheit(double celsius) {
		if (celsius < -273.15)
			throw new IllegalArgumentException("Temperature below absolute zero");
		return celsius * 9 / 5 + 32;
	}
	
	public double metersToFeet(double meters) {
		if (meters < 0)
			throw new IllegalArgumentException("metersToFeet cannot be negative");
		return meters * 3.28084 ;
	}
	
	public double kilogramsToPounds(double kilograms) {
		if (kilograms < 0)
			throw new IllegalArgumentException("kilogramsToPounds cannot be negative");
		return kilograms * 2.20462 ;
	}
	
}
