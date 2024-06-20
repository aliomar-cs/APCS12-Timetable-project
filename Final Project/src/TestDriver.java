import java.io.*;

public class TestDriver {
	
	private static final int LAST_ID = 1869;

	public static void main(String[] args) throws IOException {
		
		// Explains what the SystemManager parameters are
		boolean preMadeTable = true;
		boolean includeAlternates = false;
		boolean evolves = false;
		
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
		
		// sm.printOneStudentTable(1537);
		
		// sm.printEights();
		
		System.out.println("6/8 to 7/8: " + sm.percentStudentsSatisfied(6, 7, true, true));
		System.out.println("0/8 to 3/8: " + sm.percentStudentsSatisfied(0, 5, true, true));
		
		System.out.println(sm.validVariance());
		sm.printColumnLengths();
		
		// sm.printFileTable();
		
	} // main
 
} // SchoolTimetable