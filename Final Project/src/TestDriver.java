import java.io.*;

public class TestDriver {
	
	private static final int LAST_ID = 1869;

	public static void main(String[] args) throws IOException {
		
		int[] studentsWithNCourses = new int[8];
		
		SystemManager sm = new SystemManager(true);
		sm.initializeStudentTables();
		
		System.out.println("Requested courses placed: " + sm.percentCoursesSatisfied() + "%");
		for (int i = 8; i >= 0; i--) {
			System.out.println(i + "/8: " + sm.percentStudentsSatisfied(i, false) + "%");
		}
		System.out.println("8/8 Including Alternates: " + sm.percentStudentsSatisfied(8, true) + "%");
		sm.printTable();
		
		sm.printOneStudentTable(1499);
		
	} // main
 
} // SchoolTimetable