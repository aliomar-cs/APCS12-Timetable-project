import java.io.*;

public class TestDriver {
	
	private static final int LAST_ID = 1869;

	public static void main(String[] args) throws IOException {
		
		// Explains what the SystemManager parameters are
		boolean preMadeTable = true;
		boolean includeAlternates = false;
		boolean evolves = true;
		
		SystemManager sm = new SystemManager(preMadeTable, includeAlternates, evolves);
		
		System.out.println("\nRequested courses placed: " + sm.percentCoursesSatisfied(false) + "%");
		System.out.println("Requested courses placed including alternates: " + sm.percentCoursesSatisfied(true) + "%");
		
		System.out.println("8/8: " + sm.percentStudentsSatisfied(8, false, true) + "%");
		System.out.println("8/8 Including Alternates: " + sm.percentStudentsSatisfied(8, true, true) + "%");
		
		for (int i = 7; i >= 0; i--) {
			System.out.println(i + "/8: " + sm.percentStudentsSatisfied(i, false, true) + "%");
		} // for
		System.out.println();
		
		sm.printTable();
		
		sm.printWaste();
		System.out.println();
		
		sm.printOneStudentTable(1537);
		
		// sm.printEights();
		
		sm.printFileTable();
		
	} // main
 
} // SchoolTimetable