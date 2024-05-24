import java.util.*;

public class Student {
	
	private int id; 
	private HashMap<String, Boolean> courses = new HashMap<String, Boolean>(); // Courses this student wants
	private StudentTimetable timetable;
	
	public Student (int id, HashMap<String, Boolean> courses) {
		this.id = id;
		this.courses = courses;
	} // Student
	
	public HashMap<String, Boolean> getCourses() {
		return courses;
	}
	
}