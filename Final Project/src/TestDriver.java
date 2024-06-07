import java.io.*;

public class TestDriver {
	
	private static final int LAST_ID = 1869;

	public static void main(String[] args) throws IOException {
		
		// Explains what the SystemManager parameters are
		boolean preMadeTable = true;
		boolean includeAlternates = true;
		
		SystemManager sm = new SystemManager(preMadeTable, includeAlternates);
		
		System.out.println("\nRequested courses placed: " + sm.percentCoursesSatisfied(false) + "%");
		System.out.println("Requested courses placed including alternates: " + sm.percentCoursesSatisfied(true) + "%");
		for (int i = 8; i >= 4; i--) {
			System.out.println(i + "/8: " + sm.percentStudentsSatisfied(i, false) + "%");
		}
		
		System.out.println("8/8 Including Alternates: " + sm.percentStudentsSatisfied(8, true) + "%");
		System.out.println();
		
		sm.printTable();
		
		sm.printWaste();
		System.out.println();
		
		// sm.printOneStudentTable(1499);
		
		sm.printEights();
		
	} // main
 
} // SchoolTimetable