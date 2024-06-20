import java.io.*;

public class TestDriver {

	private static final int LAST_ID = 1869;

	public static void main(String[] args) throws IOException {

		// Explains what the SystemManager parameters are
		boolean preMadeTable = true;
		boolean includeAlternates = false;
		boolean changeTable = false;

		double prevBest = 0;

		BufferedReader in = new BufferedReader(new FileReader("src/Final Project Data/output.txt"));
		String[] lines = in.lines().toArray(String[]::new);
		prevBest = Double.parseDouble(lines[0]);
		
//		SystemManager s = new SystemManager(preMadeTable, includeAlternates, changeTable);
//		
//		System.out.println(s.getStudentTables());
//		System.out.println(s.percentStudentsSatisfied(8, false));
		
//		for (int i = 8; i >= 0; i--) {
//			System.out.print(i + "/8: " + s.percentStudentsSatisfied(i, false) + "%\n");
//		} // for
//		
//		System.out.println(s.percentStudentsSatisfied(0, 5, false, true));
//		System.out.println(s.percentStudentsSatisfied(6, 7, false, true));
//		System.out.println();
		
//		for (int i = 8; i >= 0; i--) {
//			System.out.print(i + "/8: " + s.percentStudentsSatisfied(i, false) + "%\n");
//		} // for
//		
//		s.printTable();
		
		for (int j = 0; j < 1000; j++) {
						
			SystemManager sm = new SystemManager(preMadeTable, includeAlternates, changeTable);
			
			sm.removeInvalidSections(false);
			sm.fillGapsWithAlts();
			
			System.out.println("---------------------------------------------------------------");
			System.out.println(sm.percentStudentsSatisfied(8, false));
			System.out.println("---------------------------------------------------------------");
			
			if (sm.percentStudentsSatisfied(8, false) > prevBest) {

				FileWriter myWriter = new FileWriter("src/Final Project Data/output.txt");

				myWriter.write("" + sm.percentStudentsSatisfied(8, false));

				myWriter.write("\n\nRequested courses placed: " + sm.percentCoursesSatisfied(false) + "%\n");
				myWriter.write(
						"Requested courses placed including alternates: " + sm.percentCoursesSatisfied(true) + "%\n");
				myWriter.write("8/8: " + sm.percentStudentsSatisfied(8, false) + "%\n");
				myWriter.write("8/8 Including Alternates: " + sm.percentStudentsSatisfied(8, true) + "%\n");

				for (int i = 7; i >= 0; i--) {
					myWriter.write(i + "/8: " + sm.percentStudentsSatisfied(i, false) + "%\n");
				} // for
				
				myWriter.write("\n");
				myWriter.write("" + sm.percentStudentsSatisfied(0, 5, false, true) + "\n");
				myWriter.write("" + sm.percentStudentsSatisfied(0, 5, false, true) + "\n");
				myWriter.write(sm.getFormattedTable() + "\n");
				myWriter.write(sm.getWaste() + "\n");
				myWriter.write(sm.removeInvalidSections(includeAlternates));

				myWriter.write(sm.getTimetable().getTimetable().toString());

				myWriter.close();

				prevBest = sm.percentStudentsSatisfied(8, false);

				myWriter = new FileWriter("src/Final Project Data/output_students.txt");

				myWriter.write(sm.getStudentTables());

				myWriter.close();
				
				myWriter = new FileWriter("src/Final Project Data/changedTable");
				myWriter.write(sm.getReadableTable());
				myWriter.close();

			} // if
			
			changeTable = true;

			// sm.printOneStudentTable(1499);

			// sm.printEights();
		} // for j
	} // main

} // SchoolTimetable
