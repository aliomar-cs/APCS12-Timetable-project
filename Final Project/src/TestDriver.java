import java.io.*;

public class TestDriver {

	private static final int LAST_ID = 1869;

	public static void main(String[] args) throws IOException {

		// Explains what the SystemManager parameters are
		boolean preMadeTable = true;
		boolean includeAlternates = false;

		double prevBest = 0;

		BufferedReader in = new BufferedReader(new FileReader("src/Final Project Data/output.txt"));
		String[] lines = in.lines().toArray(String[]::new);
		prevBest = Double.parseDouble(lines[0]);
		
//		SystemManager s = new SystemManager(preMadeTable, includeAlternates);
//		
//		System.out.println(s.getStudentTables());
//		System.out.println(s.percentStudentsSatisfied(8, false));
		
		SystemManager s = new SystemManager(preMadeTable, includeAlternates);
		s.printTable();
		
		
		for (int j = 0; j < 00; j++) {
						
			SystemManager sm = new SystemManager(preMadeTable, includeAlternates);
			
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
				myWriter.write(sm.getFormattedTable() + "\n");
				myWriter.write(sm.getWaste() + "\n");
				myWriter.write(sm.removeInvalidSections(includeAlternates));

				myWriter.write(sm.getTimetable().getTimetable().toString());

				myWriter.close();

				prevBest = sm.percentStudentsSatisfied(8, false);

				myWriter = new FileWriter("src/Final Project Data/output_students.txt");

				myWriter.write(sm.getStudentTables());

				myWriter.close();

			} // if

			// sm.printOneStudentTable(1499);

			// sm.printEights();
		} // for j
	} // main

} // SchoolTimetable
