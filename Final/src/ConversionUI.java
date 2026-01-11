import java.util.InputMismatchException;
import java.util.Scanner;

public class ConversionUI {
	
	public double getInput(String prompt) {
		System.out.print(prompt);
		Scanner scanner = new Scanner(System.in);
		if (!scanner.hasNextDouble()) {
            throw new InputMismatchException();
        }
        return scanner.nextDouble();
		
	}
	
	public void displayResult(String result) {
		System.out.println(result);
	}
	
	public static void main(String[] args) {
        UnitConverter converter = new UnitConverter();
        ConversionUI ui = new ConversionUI();

        try {
            System.out.println("Choose unit to convert:");
            System.out.println("1. Celsius to Fahrenheit");
            System.out.println("2. Meters to Feet");
            System.out.println("3. Kilograms to Pounds");

            Scanner sc = new Scanner(System.in);
            int choice = sc.nextInt();

            double value;
            double result;

            switch (choice) {
                case 1:
                    value = ui.getInput("Enter temperature in Celsius: ");
                    result = converter.celsiusToFahrenheit(value);
                    ui.displayResult(value + " Celsius is equal to " + result + " Fahrenheit");
                    break;
                case 2:
                    value = ui.getInput("Enter distance in meters: ");
                    result = converter.metersToFeet(value);
                    ui.displayResult(value + " meters is equal to " + result + " feet");
                    break;
                case 3:
                    value = ui.getInput("Enter weight in kilograms: ");
                    result = converter.kilogramsToPounds(value);
                    ui.displayResult(value + " kilograms is equal to " + result + " pounds");
                    break;
                default:
                    System.out.println("Invalid option selected.");
            }

        } catch (InputMismatchException e) {
            System.out.println("Input is invalid");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Program execution completed.");
        }
    }
}
