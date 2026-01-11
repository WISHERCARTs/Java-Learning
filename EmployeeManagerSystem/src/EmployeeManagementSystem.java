

import java.util.ArrayList;
import java.util.List;

import EmployeeManagementSystem.FullTimeEmployee;
import EmployeeManagementSystem.PartTimeEmployee;

public class EmployeeManagementSystem {

    public static void main(String[] args) {
        // Create an ArrayList to store employee objects
        List<Employee> employees = new ArrayList<>();

        // Adding fixed employees (no input required)
        employees.add(new FullTimeEmployee("John", 101, 5000, "HR"));
        employees.add(new PartTimeEmployee("Alice", 102, 20, 15, "Marketing"));
        employees.add(new FullTimeEmployee("Sarah", 104, 5500, "Finance"));
        employees.add(new PartTimeEmployee("Tom", 105, 18, 25, "Sales"));

        // Print employee info and salary details
        System.out.println("--- Employee Information ---");
        double totalSalaries = 0;
        for (Employee employee : employees) {
            employee.displayInfo();
            totalSalaries += employee.calculateSalary();
            System.out.println("--------------------------------");
        }

        // Calculate total salaries
        System.out.println("\nTotal salaries for all employees: $" + totalSalaries);
    }
}
