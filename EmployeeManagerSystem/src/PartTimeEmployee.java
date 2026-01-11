

public class PartTimeEmployee extends Employee{
	
	double hourlyRate;
	int hoursWorked;
	
	public PartTimeEmployee(String name, int id, double hourlyRate, int hoursWorked, String department) {
        super(name, id, 0.0, department);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }
	
	@Override
	public void displayInfo() {
        super.displayInfo();
        System.out.println("Hourly Rate: $" + hourlyRate);
        System.out.println("Hours Worked: " + hoursWorked);
        System.out.println("Type: Part-Time Employee");
    }
	
	@Override
    public double calculateSalary() {
        return hourlyRate * hoursWorked;
    }
	
}
