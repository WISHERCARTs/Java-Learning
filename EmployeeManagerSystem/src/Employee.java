

public class Employee {
	String name;
	int id;
	double salary;
	String department;
	
	//con
	public Employee(String name, int id, double salary, String department) {
		this.name = name;
		this.id = id;
		this.salary = salary;
		this.department = department;
	}
	
	public void displayInfo() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + id);
        System.out.println("Department: " + department);
        System.out.println("Salary: $" + salary);
    }
	
	public double calculateSalary() {
        return salary;
	}
}