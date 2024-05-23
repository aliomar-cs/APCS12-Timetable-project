import java.io.*;
import java.util.*;

public class TestDriver {
	
	private static final int LAST_ID = 1869;

	public static void main(String[] args) throws IOException {
		
		
		
		SystemManager sm = new SystemManager();
		sm.initRules();
		ArrayList<Courses> courses = sm.initCourses();
		ArrayList<Student> students = sm.initStudents();

	} // main
 
} // SchoolTimetable