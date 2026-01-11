package Schooldev;

import java.util.ArrayList;

public class School extends Course{
	 // Attributes
	private String name;
	private String location;
	private double balance;
	ArrayList<Course> courseList;
	
	
	//Constructor
	public School(String name, String location, double balance){
		ArrayList<Course> courseList = new ArrayList<>();
		this.name = name;
		this.location = location;
		this.balance = balance;
	}
	
	public void addCourse(Course t) {
		this.courseList.add(t);
	}
	
	public void removeCourse(String title) {
		for (Course course : courseList) {
			if (title.equals(course)) {
				System.out.println( title +  " is sucessfully removed");
			}
		}
	}
	
	public void printCourseInfo() {
		System.out.println(courseList);
	}
	
	
}
