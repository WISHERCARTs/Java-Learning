package Fitness;

public class BoxingClass implements Schedule {
	private String time;
	private String day;
	private String instructor;
	
	public BoxingClass(String time, String day, String instructor) {
    	this.time = time;
    	this.day = day;
    	this.instructor = instructor;
    }
	
	@Override
	public String getTime() {
		return time;
	}
	
	@Override
	public String getDay() {
		return day;
	}
	
	public String getInstructor() {
        return instructor;
    }
	
	public String toString() {
		return " Boxing Class: " + day + " at " + time + " with Instructor: " +  instructor;
	}
}
