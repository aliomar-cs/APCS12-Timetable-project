import java.util.*;

public class Student {
	private int id;
	private HashMap<String, Boolean> courses = new HashMap<String, Boolean>();
	private String [] timetable;
	
	public Student (int id, HashMap<String, Boolean> courses) {
		this.id = id;
		this.courses = courses;
		this.timetable = new String [8];
	} // Student

	public int getId() {
		return id;
	}

	public HashMap<String, Boolean> getCourses() {
		return courses;
	}

	public String[] getTimetable() {
		return timetable;
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setCourses(HashMap<String, Boolean> courses) {
		this.courses = courses;
	}

	public void setTimetable(String [] timetable) {
		this.timetable = timetable;
	}
} // Student