package Fitness;

public class YogaClass implements Schedule {
	private String time;
    private String day;
    private String instructor;
    
    public YogaClass(String time, String day, String instructor) {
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
		return "Yoga Class: " + day + " at " + time + " with Instructor: " +  instructor;
	}
}
