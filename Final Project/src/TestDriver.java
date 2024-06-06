import java.io.*;

public class TestDriver {
	
	private static final int LAST_ID = 1869;

	public static void main(String[] args) throws IOException {
		
		int[] studentsWithNCourses = new int[8];
		
		SystemManager sm = new SystemManager(true); // boolean meaning do we read a premade master table or make a new one. True for do, false for don't
		sm.initializeStudentTables();
		
		System.out.println("Requested courses placed: " + sm.percentCoursesSatisfied(false) + "%");
		System.out.println("Requested courses placed including alternates: " + sm.percentCoursesSatisfied(true) + "%");
		for (int i = 8; i >= 0; i--) {
			System.out.println(i + "/8: " + sm.percentStudentsSatisfied(i, false) + "%");
		}
		
		System.out.println("8/8 Including Alternates: " + sm.percentStudentsSatisfied(8, true) + "%");
		System.out.println();
		
		sm.printTable();
		
		sm.printWaste();
		
		// sm.printOneStudentTable(1499);
		
		sm.printEights();
		
	} // main
 
} // SchoolTimetable