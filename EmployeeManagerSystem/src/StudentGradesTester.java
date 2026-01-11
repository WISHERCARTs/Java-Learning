

//DO NOT MODIFY

import java.util.Arrays;
import java.util.List;

public class StudentGradesTester {
    public static void main(String[] args) {
        // Create an instance of StudentGrades
        StudentGrades studentGrades = new StudentGrades();

        // List of student names and their corresponding grades
        List<String> names = Arrays.asList("John", "Mary", "Tom", "Anna", "James", "Sophia", "Daniel", "Olivia", "Lucas", "Emma");
        List<Integer> grades = Arrays.asList(85, 92, 78, 88, 90, 95, 77, 80, 86, 91);

        // Adding students to the studentGrades object using a loop
        for (int i = 0; i < names.size(); i++) {
            studentGrades.addStudent(names.get(i), grades.get(i));
        }

        // Call methods to calculate and print results with names
        String average = studentGrades.calculateAverage();
        String highest = studentGrades.findHighest();
        String lowest = studentGrades.findLowest();

        // Print the results
        System.out.println("--- Grade Report ---");
        System.out.println(average);
        System.out.println(highest);
        System.out.println(lowest);
    }
}
