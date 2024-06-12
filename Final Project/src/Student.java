import java.util.*;

public class Student {
	private int id;
	private HashMap<String, Boolean> courses = new HashMap<String, Boolean>(); // Courses this student wants. Boolean true = alternate, false = not alternate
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
	
	public void createTableForBlock(Timetable masterTable, ArrayList<Courses> courses, int block, boolean inclAlts) {
		studentTable.createStudentTableForBlock(masterTable, courses, block, inclAlts);
	}
	
	public void printStudentTable() {
		System.out.println(studentTable);
	}
	
	
	public boolean inCourse(String name) {
		return studentTable.inCourse(name);
	}
	
	// Returns if this student wants the given course
	// Inclusion of alternates is determined by inclAlts, true = include and false = exclude
	// Boolean expression is that the student must have requested the course, and either it is not an alternate or we include alternates
	public boolean wantsCourse(String name, boolean inclAlts) {
		return courses.containsKey(name) && (!courses.get(name) || inclAlts);
	}
	
	// Returns if this student can enter this section
	// Means this student wants this course, and the section has space, and the student is not already in this course
	public boolean canEnter(Section s, boolean inclAlts) {
		return wantsCourse(s.getName(), inclAlts) && s.hasSpace() && !inCourse(s.getName());
	}
	
	
	// Puts this student in this section
	public void assignSection(Section s, int block) {
		s.addStudent();
		studentTable.getStudentTable().put(s, block);
	}
	
} // Student