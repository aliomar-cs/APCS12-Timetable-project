import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class SystemManager {

	private static final int LAST_ID = 1869;
	private ArrayList<Student> students;
	private ArrayList<Courses> courses;
	private Timetable timetable;

	public SystemManager(boolean preMadeTable, boolean inclAlts, boolean changeTable) throws IOException {
		students = initStudents();
		courses = initCourses();
		timetable = createTable(preMadeTable, changeTable);

		initializeStudentTables(inclAlts);

		// longer time but gives one of the best results
		// in a linear fashion
		// initializeStudentTablesIterative(inclAlts);

		// removeInvalidSections(inclAlts);
		// fillGapsWithAlts();
	}

	// Constructs a SystemManager without using a premade table by default
	public SystemManager() throws IOException {
		this(false, false, false);
	}

	public void changeTimetable() {

	}

	public Timetable getTimetable() {
		return this.timetable;
	}

	private Timetable createTable(boolean preMade, boolean changeTable) throws IOException {
		Timetable table = new Timetable(courses, students);

		if (preMade) {
			table.initializePreMade(changeTable); // initializes the pre made table. switch back to tables.initialize()
													// after the
			// timetable class has been modified
		} else {
			table.initialize();
			// System.out.println(table);
		}

		return table;
	}

	private ArrayList<Courses> initCourses() throws IOException {
		ArrayList<Courses> courses = new ArrayList<Courses>();

		BufferedReader in = new BufferedReader(new FileReader("src/Final Project Data/Course Information (tally).csv"));
		String[] lines = in.lines().toArray(String[]::new);

		int num = 0;
		for (int i = 5; i < lines.length; i++) {
			String[] temp = lines[i].split(",");
			for (int j = 0; j < temp.length; j++) {
				if (j == 1 && temp[j] != ""
						&& (temp[j].contains("M") || temp[j].contains("A") || temp[j].contains("X"))) {
					int creds = 4;
					if (temp[2].contains("AP")) {
						creds = 8;
					}
					courses.add(new Courses(temp[1], creds, Integer.parseInt(temp[11]), Integer.parseInt(temp[7]),
							Integer.parseInt(temp[8]), Integer.parseInt(temp[13]), num));
					num++;
				} // if
			} // for j
		} // for i

		return courses;
	} // initCourses

	private ArrayList<Student> initStudents() throws IOException {
		ArrayList<Student> students = new ArrayList<Student>();

		BufferedReader in = new BufferedReader(new FileReader("src/Final Project Data/cleanedstudentrequests.csv"));
		String[] lines = in.lines().toArray(String[]::new);

		ArrayList<String> tempList = new ArrayList<String>();

		for (int i = 0; i < lines.length; i++) {
			String[] temp = lines[i].split(",");
			if (temp[0].equals("ID")) {
				tempList.add(temp[1]);
				// System.out.println(temp[1]);
			} else if (temp[0].equals("Course")) {
				continue;
			} else {
				tempList.add(temp[0] + " " + temp[11]);
			} // else

		} // for i

		int id = -1;
		HashMap<String, Boolean> tempMap = new HashMap<String, Boolean>();
		for (int i = 0; i < tempList.size(); i++) {
			if ((!tempList.get(i).contains("Y") && !tempList.get(i).contains("N")) && i != 0) {
				students.add(new Student(id, tempMap));
				tempMap = new HashMap<String, Boolean>();
				id = Integer.parseInt(tempList.get(i));
			} else if (i == 0) {
				id = Integer.parseInt(tempList.get(0));
			} else if (i == tempList.size() - 1) {
				String[] temp = tempList.get(i).split(" ");
				boolean isAlternative = temp[1].equals("Y");
				tempMap.put(temp[0], isAlternative);
				students.add(new Student(id, tempMap));
			} else {
				String[] temp = tempList.get(i).split(" ");
				boolean isAlternative = temp[1].equals("Y");
				tempMap.put(temp[0], isAlternative);
			} // else
		} // for i

		return students;
	} // initStudents

	private void initializeStudentTables(boolean inclAlts) {
		for (int i = 0; i < 8; i++) {
			for (int j = 0; j < students.size(); j++) {
				students.get(j).createTableForBlock(timetable, courses, i, inclAlts);
			} // for
		} // for
	} // initializeStudentTables

	@SuppressWarnings("unchecked")
	private void initializeStudentTablesIterative(boolean inclAlts) throws IOException {
		double currentPercentage = -1;
		ArrayList<Student> bestList = new ArrayList<Student>();
		int size = students.size();

		for (int j = 0; j < size; j++) {
			for (int i = 0; i < 8; i++) {
				for (int k = 0; k < size; k++) {
					students.get((j + k) % students.size()).createTableForBlock(timetable, courses, i, inclAlts);
				} // for k

			} // for i
			if (currentPercentage < percentStudentsSatisfied(8, false)) {
				currentPercentage = percentStudentsSatisfied(8, false);
				bestList = (ArrayList<Student>) students.clone();
			} // if
			students = initStudents();
		} // for j

		students = bestList;

	} // initializeStudentTables

//	private void checkPercentages(ArrayList<Student>[] studentLists) {
//		double bestPercentage = -1;
//		ArrayList<Student> bestList = new ArrayList<Student>();
//		for(int i = 0; i < studentLists.length; i++) {
//			students = studentLists[i];
//			if(percentStudentsSatisfied(8, false) > bestPercentage) {
//				bestPercentage = percentStudentsSatisfied(8, false);
//				bestList = (ArrayList<Student>) students.clone();
//			} // if
//		} // for i
//		
//		students = bestList;
//	} // checkPercentages

	// Remove course sections that are less than half full
	public String removeInvalidSections(boolean reassignToAlts) {
		ArrayList<Section>[] table = timetable.getTimetable();

		String output = "";

		for (int i = 0; i < 8; i++) {
			for (int j = 0; j < table[i].size(); j++) {
				if (!table[i].get(j).isValid()) {
					output += (table[i].get(j).getName() + " in block " + i + " was removed for low capacity.\n");
					ejectStudents(table[i].get(j), i, reassignToAlts);
					table[i].remove(j);
				} // if
			} // for
		} // for

		timetable.setTimetable(table);

		return output;
	} // removeInvalidSections

	// Remove this section from the timetables of all students
	// reassignToAlts - whether or not to include alternate courses in the
	// reassignment after being removed from a course
	private void ejectStudents(Section sec, int block, boolean reassignToAlts) {
		HashMap<Section, Integer> removeTgt = new HashMap<Section, Integer>();

		for (Student i : students) {

			// Iterate through all courses this student is in
			for (Map.Entry<Section, Integer> entry : i.getStudentTimetable().getStudentTable().entrySet()) {

				// If this section has the same name as the given section and is in the same
				// block, mark for removal
				// Can't remove the course here because it causes a
				// ConcurrentModificationException
				if (entry.getKey().getName().equals(sec.getName()) && entry.getValue() == block) {
					removeTgt.put(entry.getKey(), entry.getValue());
				} // if
			} // for

			// Remove all courses marked by removeTgt and reassign the student a course for
			// each block removed
			for (Map.Entry<Section, Integer> entry : removeTgt.entrySet()) {
				i.getStudentTimetable().getStudentTable().remove(entry.getKey(), entry.getValue());
				i.createTableForBlock(timetable, courses, entry.getValue(), reassignToAlts);
			} // for

			removeTgt.clear();
		} // for

	}

	// If a student doesn't have a course in a block, check if you can assign an
	// alternate there
	public void fillGapsWithAlts() {
		HashMap<Section, Integer> inCourses = null;

		for (Student i : students) {
			inCourses = i.getStudentTimetable().getStudentTable();
			for (int j = 0; j < 8; j++) {
				if (!inCourses.containsValue(j)) {
					i.createTableForBlock(timetable, courses, j, true);
				} // if
			} // for
		} // for

	}

	// Prints the master timetable in tabular form
	public void printTable() {

		ArrayList<Section>[] table = timetable.getTimetable();
		boolean hasCourses = true;
		boolean[] hasBlock = new boolean[8];

		// Print header
		System.out.printf("%-25.25s|%-25.25s|%-25.25s|%-25.25s|%-25.25s|%-25.25s|%-25.25s|%-25.25s%n", "S1 A", "S1 B",
				"S1 C", "S1 D", "S2 A", "S2 B", "S2 C", "S2 D");
		// %-30.30s meaning:
		// % to start a thing
		// - to left align it
		// 30 to say min 30 characters
		// other 30 to say max 30 characters
		// s to say string

		// Print horizontal rule
		for (int i = 0; i < 207; i++) { // print (length of each column) * 8 + 7 (lines separating columns) "-"s
			System.out.print("-");
		} // for
		System.out.println();

		// Print courses
		int i = 0; // i iterates through courses
		String[] printBlock = new String[8]; // What to print for each block in each column
		while (hasCourses) {

			// j iterates through blocks
			hasCourses = false; // Stops the loop if no more courses are found
			for (int j = 0; j < 8; j++) {

				// If there is still a course left in this block's ArrayList
				if (table[j].size() > i) {
					hasBlock[j] = true;
					hasCourses = true;
					printBlock[j] = String.format("%-12.12s%-13.13s", table[j].get(i).getName(),
							"Students: " + table[j].get(i).getEnrolled());
				} else {
					printBlock[j] = "";
				} // else
			} // for

			System.out.printf("%-25.25s|%-25.25s|%-25.25s|%-25.25s|%-25.25s|%-25.25s|%-25.25s|%-25.25s%n",
					printBlock[0], printBlock[1], printBlock[2], printBlock[3], printBlock[4], printBlock[5],
					printBlock[6], printBlock[7]);

			i++;
		} // while

	}

	// Prints the master timetable in tabular form
	public String getReadableTable() {

		String output = "";

		ArrayList<Section>[] table = timetable.getTimetable();
		boolean hasCourses = true;
		boolean[] hasBlock = new boolean[8];

		// Print courses
		int i = 0; // i iterates through courses
		String[] printBlock = new String[8]; // What to print for each block in each column
		while (hasCourses) {

			// j iterates through blocks
			hasCourses = false; // Stops the loop if no more courses are found
			for (int j = 0; j < 8; j++) {

				// If there is still a course left in this block's ArrayList
				if (table[j].size() > i) {
					hasBlock[j] = true;
					hasCourses = true;
					printBlock[j] = table[j].get(i).getName() + " " + table[j].get(i).getEnrolled();
				} else {
					printBlock[j] = "* *";
				} // else
			} // for

			output += printBlock[0] + " " + printBlock[1] + " " + printBlock[2] + " " + printBlock[3] + " "
					+ printBlock[4] + " " + printBlock[5] + " " + printBlock[6] + " " + printBlock[7] + "\n";

			i++;
		} // while

		return output;

	} // getReadableTable

	// Prints the master timetable in tabular form
	public String getFormattedTable() {

		ArrayList<Section>[] table = timetable.getTimetable();
		boolean hasCourses = true;
		boolean[] hasBlock = new boolean[8];
		String output = "";

		// Print header
		output = String.format("%-25.25s|%-25.25s|%-25.25s|%-25.25s|%-25.25s|%-25.25s|%-25.25s|%-25.25s%n", "S1 A",
				"S1 B", "S1 C", "S1 D", "S2 A", "S2 B", "S2 C", "S2 D");
		// %-30.30s meaning:
		// % to start a thing
		// - to left align it
		// 30 to say min 30 characters
		// other 30 to say max 30 characters
		// s to say string

		// Print horizontal rule
		for (int i = 0; i < 207; i++) { // print (length of each column) * 8 + 7 (lines separating columns) "-"s
			output += ("-");
		} // for
		output += "\n";

		// Print courses
		int i = 0; // i iterates through courses
		String[] printBlock = new String[8]; // What to print for each block in each column
		while (hasCourses) {

			// j iterates through blocks
			hasCourses = false; // Stops the loop if no more courses are found
			for (int j = 0; j < 8; j++) {

				// If there is still a course left in this block's ArrayList
				if (table[j].size() > i) {
					hasBlock[j] = true;
					hasCourses = true;
					printBlock[j] = String.format("%-12.12s%-13.13s", table[j].get(i).getName(),
							"Students: " + table[j].get(i).getEnrolled());
				} else {
					printBlock[j] = "";
				} // else
			} // for

			output += String.format("%-25.25s|%-25.25s|%-25.25s|%-25.25s|%-25.25s|%-25.25s|%-25.25s|%-25.25s%n",
					printBlock[0], printBlock[1], printBlock[2], printBlock[3], printBlock[4], printBlock[5],
					printBlock[6], printBlock[7]);

			i++;
		} // while

		return output;

	}

	// Returns the percent of course requests fulfilled
	// Stats including alternates are weird, likely because including alternates
	// means each student is requesting more courses than they can take
	public double percentCoursesSatisfied(boolean inclAlts) {
		int requests = 0; // number of courses requested
		int fills = 0; // number of requests satisfied

		for (Student i : students) {

			// HashMap for each loop copied from StackOverflow
			// Loops over all courses this student requested
			for (Map.Entry<String, Boolean> entry : i.getCourses().entrySet()) {

				// If this course is not an alternate OR we include alternates
				if (inclAlts || !entry.getValue()) {
					requests++;

					// if the student got this course
					if (i.inCourse(entry.getKey())) {
						fills++;
					} // if
				} // if

			} // for
		} // for

		return (double) fills / requests * 100;
	}

	// Returns the percent of students with n or more course requests fulfilled
	// n = minimum number of requested courses a student must get to be considered
	// satisfied.
	// Precondition: 0 <= n <= 8
	public double percentStudentsSatisfied(int n, boolean inclAlts) {
		int studentNum = 0; // number of students
		int satisfied = 0; // number of students satisfied

		for (Student i : students) {

			// Skip students who did not request 8 non alternate courses for this dataset
			int requests = 0;
			// HashMap for each loop copied from StackOverflow
			// Loops over all courses this student requested
			for (Map.Entry<String, Boolean> entry : i.getCourses().entrySet()) {

				// If this course is not an alternate OR if we should include alternates
				if (inclAlts || !entry.getValue()) {
					requests++;
				} // if

			} // for
			if (requests < 8) { // TEMPORARY change. Used to be != 8 but many people have more than 8 courses
				continue;
			} // if

			studentNum++;
			int fills = 0; // number of requested courses this student got

			// HashMap for each loop copied from StackOverflow
			// Loops over all courses this student requested
			for (Map.Entry<String, Boolean> entry : i.getCourses().entrySet()) {

				// If this course is not an alternate and the student got it OR if we include
				// alternates
				if ((inclAlts || !entry.getValue()) && i.inCourse(entry.getKey())) {
					fills++;
				} // if

			} // for

			if (fills >= n) {
				satisfied++;
			} // if
		} // for
//		System.out.println("\nTotal Students: " + students.size() + "\tStudents with 8 or more requests"
//		+ (inclAlts ? " including alternates " : "") + ": " + studentNum + "\tStudents with "
//		+ n + "/8 or more " + (inclAlts ? "including alternates " : "") + ": " + satisfied);
		return (double) satisfied / studentNum * 100;
	} // percentStudentsSatisfied

	// Returns the percent of students with between n and max course requests
	// fulfilled
	// n = minimum number of requested courses a student must get to be considered
	// satisfied.
	// Precondition: 0 <= n <= 8
	public double percentStudentsSatisfied(int n, int max, boolean inclAlts, boolean print) {
		int studentNum = 0; // number of students
		int satisfied = 0; // number of students satisfied

		for (Student i : students) {

			// Skip students who did not request 8 non alternate courses for this dataset
			int requests = 0;
			// HashMap for each loop copied from StackOverflow
			// Loops over all courses this student requested
			for (Map.Entry<String, Boolean> entry : i.getCourses().entrySet()) {

				// If this course is not an alternate OR if we should include alternates
				if (inclAlts || !entry.getValue()) {
					requests++;
				} // if

			} // for
			if (requests < 8) { // TEMPORARY change. Used to be != 8 but many people have more than 8 courses
				continue;
			} // if

			studentNum++;
			int fills = 0; // number of requested courses this student got

			// HashMap for each loop copied from StackOverflow
			// Loops over all courses this student requested
			for (Map.Entry<String, Boolean> entry : i.getCourses().entrySet()) {

				// If this course is not an alternate and the student got it OR if we include
				// alternates
				if ((inclAlts || !entry.getValue()) && i.inCourse(entry.getKey())) {
					fills++;
				} // if

			} // for

			if (fills >= n && fills <= max) {
				satisfied++;
			} // if
		} // for

		if (print) {
			System.out.println("\nTotal Students: " + students.size() + "\tStudents with 8 or more requests"
					+ (inclAlts ? " including alternates " : "") + ": " + studentNum + "\tStudents with between " + n
					+ "/8 and " + max + "/8 " + (inclAlts ? "including alternates " : "") + ": " + satisfied);
		} // if

		return (double) satisfied / studentNum * 100;
	} // percentStudentsSatisfied

	// Returns whether the number of courses in each block exceeds 3
	public boolean validVariance() {

		for (int i = 0; i < 7; i++) {
			if (Math.abs(timetable.getTimetable()[i].size() - timetable.getTimetable()[i + 1].size()) > 3) {
				return false;
			} // if
		} // for

		return true;
	}

	public int printStudentTables(int n) { // prints and returns number of students with n courses
		int count = 0;
		for (Student student : students) {
			System.out.println(student.getId());
			student.printStudentTable();
			if (student.getStudentTimetable().getStudentTable().size() == n) {
				count++;
				System.out.println("Student with " + n + " courses:\nWants:");
				for (Map.Entry<String, Boolean> entry : student.getCourses().entrySet()) {
					System.out.println(entry.getKey() + " Alternate? " + entry.getValue());
				}
				System.out.println("In:");
				student.printStudentTable();
			}
			System.out.println(count);
			System.out.println();
		} // for each
		return count;
	} // printStudentTables

	public String getStudentTables() { // prints and returns number of students with n courses
		String output = "";

		for (Student student : students) {
			output += student.getId() + "\n\n";
			for (Map.Entry<Section, Integer> entry : student.getStudentTimetable().getStudentTable().entrySet()) {
				output += entry.getKey().getName() + " " + entry.getValue() + "\n";
			} // for each
			output += "-------------------------\n";
		} // for each

		return output;

	} // printStudentTables

	// prints and returns timetable of student with the given id
	public void printOneStudentTable(int id) {
		for (Student student : students) {
			if (student.getId() == id) {
				student.printStudentTable();
				System.out.println();
			}
		} // for each
	}

	// prints the total number of slots for students and the number of slots wasted
	public void printWaste() {
		int waste = 0;
		int total = 0;
		ArrayList<Section>[] table = timetable.getTimetable();

		for (ArrayList<Section> i : table) {
			for (Section j : i) {
				waste += j.getMax() - j.getEnrolled();
				total += j.getMax();
			} // for
		} // for

		System.out.println("Total slots: " + total);
		System.out.println("Wasted slots: " + waste);
	}

	public String getWaste() {
		int waste = 0;
		int total = 0;
		String output = "";

		ArrayList<Section>[] table = timetable.getTimetable();

		for (ArrayList<Section> i : table) {
			for (Section j : i) {
				waste += j.getMax() - j.getEnrolled();
				total += j.getMax();
			} // for
		} // for

		output += ("Total slots: " + total + "\n");
		output += ("Wasted slots: " + waste);

		return output;
	}

	// prints all students with 8/8 requested (NON ALTERNATE) courses
	public void printEights() {
		HashMap<Section, Integer> tempTable = null;
		boolean print = true;
		for (Student i : students) {
			tempTable = i.getStudentTimetable().getStudentTable();
			if (tempTable.size() == 8) {
				for (Map.Entry<Section, Integer> entry : tempTable.entrySet()) {

					// If any one of the courses this student is in is an alternate
					if (!i.wantsCourse(entry.getKey().getName(), false)) {
						print = false;
					} // if
				} // for

				if (print) {
					System.out.println(i.getStudentTimetable());
				} // if

				print = true;
			} // if
		} // for
	}

} // SystemManager