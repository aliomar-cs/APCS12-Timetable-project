import java.util.*;

public class Student {
	private int id;
	private HashMap<String, Boolean> courses = new HashMap<String, Boolean>(); // Courses this student requested. Boolean true = alternate, false = not alternate
	private StudentTimetable studentTable;
	
	public Student (int id, HashMap<String, Boolean> courses) {
		this.id = id;
		this.courses = courses;
		studentTable = new StudentTimetable(this);
	} // Student

	public int getId() {
		return id;
	}

	public HashMap<String, Boolean> getCourses() {
		return courses;
	}

	public StudentTimetable getStudentTimetable() {
		return studentTable;
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setCourses(HashMap<String, Boolean> courses) {
		this.courses = courses;
	}

	public void setTimetable(StudentTimetable timetable) {
		this.studentTable = timetable;
	}
	
	public void createTable(Timetable masterTable, ArrayList<Courses> courses) {
		studentTable.createStudentTable(masterTable, courses);
	}
	
	public void printStudentTable() {
		System.out.println(studentTable);
	}
	
	
	public boolean inCourse(String name) {
		return studentTable.inCourse(name);
	}
	
} // Student
