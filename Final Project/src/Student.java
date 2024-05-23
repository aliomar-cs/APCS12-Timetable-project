import java.util.*;

public class Student {
	private int id;
	private HashMap<String, Integer[]> courses = new HashMap<String, Integer[]>();
	private String timetable;
	
	public Student (int id, HashMap<String, Integer[]> courses) {
		this.id = id;
		this.courses = courses;
	} // Student
	
	
	
}