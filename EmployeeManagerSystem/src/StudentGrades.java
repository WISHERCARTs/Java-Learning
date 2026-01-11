

import java.util.ArrayList;
import java.util.List;

public class StudentGrades {
	private List<Student> students;
	
	
	
	public StudentGrades() {
		 students = new ArrayList<>();
	}
	
	public void addStudent(String name, int grade) {
		// addStudentintolist
		students.add(new Student(name, grade));
	}
	
	public String calculateAverage() {
		if (students.isEmpty()) return "Average Grade: 0";
		double sum = 0;
		for (Student s : students) {
			sum += s.getGrade();
		}
		double average = sum / students.size();
		return String.format("Average Grade: %.1f", average);  // คืนค่าเฉลี่ยในรูปแบบทศนิยม 1 ตำแหน่ง
	}
	
	public String findHighest() {
		// return the Highest grade with their name (Highest Grade: name - grade)
		if (students.isEmpty()) return "Highest Grade: None";
		Student highest = students.get(0); // กำหนดให้คนแรกเป็นคนที่มีคะแนนสูงสุดในตอนแรก
		for (Student s : students) {
			if (s.getGrade() > highest.getGrade()) { // ตรวจสอบว่าคะแนนของนักเรียนคนนี้สูงกว่าคนที่สูงสุดก่อนหน้านี้หรือไม่
				highest = s;
			}
		}
		return "Highest Grade: " + highest.getName() + " - " + highest.getGrade();  // คืนค่าชื่อนักเรียนที่มีคะแนนสูงสุด
		
	}
	
	public String findLowest() {
		// return the Highest grade with their name (Highest Grade: name - grade)
		if (students.isEmpty())return "Lowest Grade : None";
		Student lowest = students.get(0);
		for (Student s : students) {
			if (s.getGrade() < lowest.getGrade()) {
				lowest = s;
			}
		}
		
		return "Lowest Grade: " + lowest.getName() + " - " + lowest.getGrade();  // คืนค่าชื่อนักเรียนที่มีคะแนนต่ำสุด
	}
	
}
