import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class SystemManager {

	private static final int LAST_ID = 1869;
	private static final String[] BLOCK_NAMES = {"S1 A", "S1 B", "S1 C", "S1 D", "S2 A", "S2 B", "S2 C", "S2 D"};
	private ArrayList<Student> students;
	private ArrayList<Courses> courses;
	private Timetable timetable;

	public SystemManager(boolean preMadeTable, boolean inclAlts, boolean evolveTable) throws IOException {
		students = initStudents();
		courses = initCourses();
		timetable = createTable(preMadeTable);
		initRules();
		initializeStudentTables(inclAlts, evolveTable);
		
		// timetable = new Timetable(courses, students);
		// badTablesInit();
	}
	
	// Constructs a SystemManager without using a premade table by default
	public SystemManager() throws IOException {
		this(false, false, false);
	}
	
	
	// Initializes both the master and student timetables at the same time such that each student has a course in each block
	// (theoretically)
	private void badTablesInit() {
		
		@SuppressWarnings("unchecked")
		ArrayList<Courses> removable = (ArrayList<Courses>) courses.clone(); // copy of courses with references to the same objects but allows us
																			 // to remove entries from it without affecting the courses ArrayList
		// Add all courses
		while(!removable.isEmpty()) {
			for (int block = 0; block < 8; block++) {
				for (Student student : students) {
					
					// If we cannot currently assign this student a course in this block and we are still below 50% good
					if (!timetable.assignStudent(student, block) && percentStudentsSatisfied(block + 1, true, false) < 50) {
						
						// Add the most popular course this student wants into this block
						//----------------------------------------------------------------------
						// Find the most popular course this student wants
						Courses bestCourse = null;
						String bestName = null; // name of the best course
						int bestPop = -1; // popularity of the best course
						for (Map.Entry<String, Boolean> entry : student.getCourses().entrySet()) {
							
							// If this course is in removable and it's more popular than the current most popular
							if (hasCourse(entry.getKey(), removable) && getCoursePopularity(entry.getKey()) > bestPop) {
								bestName = entry.getKey();
							} // if
						} // for
						
						// If this student wants a course that has any popularity at all????
						if (bestName != null) {
							bestCourse = findCourse(bestName, removable);
							
							// If we still have this course
							if (bestCourse != null) {
								
								// Add the selected course to both the student and master timetables
								timetable.addCourse(bestCourse, block);
								timetable.assignStudent(student, block);
								
								// Remove courses that are now out of sections
								trimCourses(removable);
							} // if
						} // if
					} // if
				} // for
			} // for
		} // while
	}
	
	private boolean hasCourse(String name, ArrayList<Courses> list) {
		for (Courses i : list) {
			if (name.equals(i.getCourse())) {
				return true;
			} // if
		} // for
		return false; // section is not in courses
	}
	
	private int getCoursePopularity(String course) {
		for (Courses i : courses) {
			
			if (course.equals(i.getCourse())) {
				return i.getRequested();
			} // if
		} // for
		return -1; // section is not in courses
	}
	
	// Returns a course, given its name and it exists in the list given (which may be a subset of the overall courses list)
	private Courses findCourse(String name, ArrayList<Courses> list) {
		for (Courses i : list) {
			if (name.equals(i.getCourse())) {
				return i;
			} // if
		} // for
		return null; // section is not in courses
	}
	
	// Removes courses with no sections left from the given ArrayList
	private void trimCourses(ArrayList<Courses> removable) {
		
		// Iterate backwards because of ArrayList item removal
		for (int i = removable.size() - 1; i >= 0; i--) {
			if (!removable.get(i).sectionLeft()) {
				removable.remove(i);
			} // if
		} // for
	}
	

	private Timetable createTable(boolean preMade) throws IOException {
		Timetable table = new Timetable(courses, students);
		
		if (preMade) {
			table.initializePreMade(); // initializes the pre made table. switch back to tables.initialize() after the
										// timetable class has been modified
		} else {
			table.initialize();
			System.out.println(table);
		}
		
		return table;
	}

	private void initRules() throws IOException {
		Rules.initialize();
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
					if (Integer.parseInt(temp[13]) > 0) {
						courses.add(new Courses(temp[1], creds, Integer.parseInt(temp[11]), Integer.parseInt(temp[7]),
								Integer.parseInt(temp[8]), Integer.parseInt(temp[13]), num));
						num++;
					} // if
				} // if
			} // for j
		} // for i

		/*
		 * int count = 0; for(Courses course:courses) { System.out.println(course);
		 * if(course.getNumClasses() == 1) { count++; } } // for each
		 */

		// System.out.println(count);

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
				//System.out.println(temp[1]);
			} else if (temp[0].equals("Course")) {
				continue;
			} else {
				tempList.add(temp[0] + " " + temp[11]);
			} // else

		} // for i
		
		int id = -1;
		HashMap<String, Boolean> tempMap = new HashMap<String, Boolean>();
		for(int i = 0; i < tempList.size(); i++) {
			if((!tempList.get(i).contains("Y") && !tempList.get(i).contains("N")) && i != 0) {
				students.add(new Student(id, tempMap));
				tempMap = new HashMap<String, Boolean>();
				id = Integer.parseInt(tempList.get(i));
			} else if (i == 0){
				id = Integer.parseInt(tempList.get(0));
			} else if(i == tempList.size() - 1){
				String [] temp = tempList.get(i).split(" ");
				boolean isAlternative = temp[1].equals("Y");
				tempMap.put(temp[0], isAlternative);
				students.add(new Student(id, tempMap));
			} else {
				String [] temp = tempList.get(i).split(" ");
				boolean isAlternative = temp[1].equals("Y");
				tempMap.put(temp[0], isAlternative);
			} // else
		} // for i

		return students;
	} // initStudents
	
	
	// Initializes student tables and evolves the master timetable
	// I just realized my evolution process isn't really swapping as much as it is moving so swap is incorrect.
	private void initializeStudentTables(boolean inclAlts, boolean evolve) {
		
		double bestEights = -1; // Best % of students with 8/8 courses including alternates
		double tempEights = 0;
		double netChange = 0;
		Section swapSection = null;
		int tempFrom = 0;
		int tempTo = 0;
		Move swap = null;
		ArrayList<Section>[] table = null;
		ArrayList<Section>[] oldTable = null;
		ArrayList<Move> repeats = new ArrayList<Move>(); // Stores moves we've already tried
		boolean repeating = false;
		
		long lastTime = 0; // The last time the metric improved
		long tableTime = 0; // How long we're spending on this table
		
		do {
			
			// Assigns all students to sections
			for (int i = 0; i < 8; i++) {
				for (int j = 0; j < students.size(); j++) {
					students.get(j).createTableForBlock(timetable, courses, i, inclAlts);
				} // for
			} // for
			
			
			// Give the option to easily run without evolving the table
			if (!evolve) {
				break;
			} // if
			
			
			// Save pre-50%-cull timetable
			table = (ArrayList<Section>[]) new ArrayList[8];
			for (int i = 0; i < 8; i++) {
				table[i] = (ArrayList<Section>) timetable.getTimetable()[i].clone(); // Clone ArrayList so section references are the same but not array refs
			} // for
			
			removeInvalidSections(inclAlts, false);
			fillGapsWithAlts();
			
			
			// Get metrics
			tempEights = percentStudentsSatisfied(8, false, false);
			
			if (tempEights > bestEights) {
				
				// Only print every full percent change
				netChange += tempEights - bestEights;
				if (netChange >= 1) {
					System.out.println("Improved from " + bestEights + "% to " + tempEights + "% 8/8 without alts");
					netChange = 0;
				} // if
				
				lastTime = System.currentTimeMillis();
				
				// Revert removal
				timetable.setTimetable(table);
				
				// Save this timetable
				oldTable = (ArrayList<Section>[]) new ArrayList[8];
				for (int i = 0; i < 8; i++) {
					oldTable[i] = (ArrayList<Section>) timetable.getTimetable()[i].clone(); // Clone section references are the same but not array refs
				} // for
				
				repeats.clear();
				
				// Stop if the metric exceeds 50%
				bestEights = tempEights;
				if (bestEights > 50) {
					break;
				} // if
				
			} else if (swap != null) { // if this isn't the first run through
				
				// Revert table
				timetable.setTimetable(oldTable);
				
			} // else
			
			
			// Break if it's been too long since the last improvement (30s)
			if (System.currentTimeMillis() - lastTime > 30000) {
				break;
			} // if
			
			
			// Pick a swap move randomly that has not been tried on this table before
			/*
			table = timetable.getTimetable();
			tableTime = System.currentTimeMillis();
			do {
				tempFrom = (int)(Math.random() * 8);
				do {
					tempTo = (int)(Math.random() * 8);
				} while (tempFrom == tempTo);
				
				swap = new Move(tempFrom, tempTo, (int)(Math.random() * table[tempFrom].size()));
				
				// See if this random choice has already been tried before
				repeating = false;
				for (Move i : repeats) {
					if (i.equals(swap)) {
						repeating = true;
						break;
					} // if
				} // for
				
				// If we're stuck picking moves for 30 seconds then break
				if (System.currentTimeMillis() - tableTime > 30000) {
					System.out.println("Dead end!");
					break;
				}
			} while(!repeating);
			swapSection = table[swap.getFrom()].remove(swap.getIndex());
			table[swap.getTo()].add(swapSection);
			*/
			
			// Make 10 random swaps
			for (int i = 0; i < 10; i++) {
				table = timetable.getTimetable();
				tempFrom = (int)(Math.random() * 8);
				do {
					tempTo = (int)(Math.random() * 8);
				} while (tempFrom == tempTo);
				swap = new Move(tempFrom, tempTo, (int)(Math.random() * table[tempFrom].size()));
				
				// i guess because sometimes we swap everything out of a block?
				// OK for some reason this makes it remove all the courses and never put them back so I give up on this for now
				if (table[swap.getFrom()].size() > 0) {
					swapSection = table[swap.getFrom()].remove(swap.getIndex());
					table[swap.getTo()].add(swapSection);
				} // if
			} // for
			
			
			// Clear all courses capacities
			for (ArrayList<Section> i : table) {
				for (Section j : i) {
					j.reset();
				} // for
			} // for
			
			// Clear all student tables
			for (Student i : students) {
				i.getStudentTimetable().getStudentTable().clear();
			} // for
		} while(true);
		
		// Final remove
		removeInvalidSections(inclAlts, true);
		fillGapsWithAlts();
	}
	
	// Remove course sections that are less than half full
	private void removeInvalidSections(boolean reassignToAlts, boolean print) {
		ArrayList<Section>[] table = timetable.getTimetable();
		Section ejectFrom = null;
		
		for (int i = 0; i < 8; i++) {
			for (int j = 0; j < table[i].size(); j++) {
				if (!table[i].get(j).isValid()) {
					
					if (print) {
						System.out.println(table[i].get(j).getName() + " in block " + i + " was removed for low capacity.");
					} // if
					ejectFrom = table[i].remove(j);
					ejectStudents(ejectFrom, i, reassignToAlts);
				} // if
			} // for
		} // for
	}
	
	// Remove this section from the timetables of all students
	// reassignToAlts - whether or not to include alternate courses in the reassignment after being removed from a course
	private void ejectStudents(Section sec, int block, boolean reassignToAlts) {
		HashMap<Section, Integer> removeTgt = new HashMap<Section, Integer>();
		
		for (Student i : students) {
			
			// Iterate through all courses this student is in
			for (Map.Entry<Section, Integer> entry : i.getStudentTimetable().getStudentTable().entrySet()) {
				
				// If this section has the same name as the given section and is in the same block, mark for removal
				// Can't remove the course here because it causes a ConcurrentModificationException
				if (entry.getKey().getName().equals(sec.getName()) && entry.getValue() == block) {
					removeTgt.put(entry.getKey(), entry.getValue());
				} // if
			} // for
			
			// Remove all courses marked by removeTgt and reassign the student a course for each block removed
			for (Map.Entry<Section, Integer> entry : removeTgt.entrySet()) {
				i.getStudentTimetable().getStudentTable().remove(entry.getKey(), entry.getValue());
				i.createTableForBlock(timetable, courses, entry.getValue(), reassignToAlts);
			} // for
			
			// Empty removeTgt
			removeTgt.clear();
		} // for
		
	}
	
	// If a student doesn't have a course in a block, check if you can assign an alternate there
	private void fillGapsWithAlts() {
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
		System.out.printf("%-25.25s|%-25.25s|%-25.25s|%-25.25s|%-25.25s|%-25.25s|%-25.25s|%-25.25s%n"
				, "S1 A", "S1 B", "S1 C", "S1 D", "S2 A", "S2 B", "S2 C", "S2 D");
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
		while(hasCourses) {
			
			// j iterates through blocks
			hasCourses = false; // Stops the loop if no more courses are found
			for (int j = 0; j < 8; j++) {
				
				// If there is still a course left in this block's ArrayList
				if (table[j].size() > i) {
					hasBlock[j] = true;
					hasCourses = true;
					printBlock[j] = String.format("%-12.12s%-13.13s", table[j].get(i).getName(), "Students: " + table[j].get(i).getEnrolled());
				} else {
					printBlock[j] = "";
				} // else
			} // for
			
			System.out.printf("%-25.25s|%-25.25s|%-25.25s|%-25.25s|%-25.25s|%-25.25s|%-25.25s|%-25.25s " + (i + 1) + "%n"
					, printBlock[0], printBlock[1], printBlock[2], printBlock[3], printBlock[4], printBlock[5], printBlock[6], printBlock[7]);
			
			i++;
		} // while
		
	}

	// Returns the percent of course requests fulfilled
	// Stats including alternates are weird, likely because including alternates means each student is requesting more courses than they can take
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
	public double percentStudentsSatisfied(int n, boolean inclAlts, boolean print) {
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
				
				// If this course is not an alternate and the student got it OR if we include alternates
				if ((inclAlts || !entry.getValue()) && i.inCourse(entry.getKey())) {
					fills++;
				} // if
				
			} // for

			if (fills >= n) {
				satisfied++;
			} // if
		} // for
		
		if (print) {
			System.out.println("\nTotal Students: " + students.size() + "\tStudents with 8 or more requests"
			+ (inclAlts ? " including alternates " : "") + ": " + studentNum + "\tStudents with "
			+ n + "/8 or more " + (inclAlts ? "including alternates " : "") + ": " + satisfied);
		} // if
		
		return (double) satisfied / studentNum * 100;
	} // percentStudentsSatisfied
	
	// Returns the percent of students with between n and max course requests fulfilled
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
				
				// If this course is not an alternate and the student got it OR if we include alternates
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
			+ (inclAlts ? " including alternates " : "") + ": " + studentNum + "\tStudents with between "
			+ n + "/8 and " + max + "/8 " + (inclAlts ? "including alternates " : "") + ": " + satisfied);
		} // if
		
		return (double) satisfied / studentNum * 100;
	} // percentStudentsSatisfied
	
	
	// Returns whether the variance in number of courses in each block exceeds 3 (false if it does and true if it doesn't)
	public boolean validVariance() {
		int biggest = Integer.MIN_VALUE;
		int smallest = Integer.MAX_VALUE;
		
		int bInd = 0;
		int sInd = 0;
		
		for (int i = 0; i < 8; i++) {
			biggest = Math.max(biggest, timetable.getTimetable()[i].size());
			smallest = Math.min(smallest, timetable.getTimetable()[i].size());
			
			if (biggest == Math.max(biggest, timetable.getTimetable()[i].size())) {
				bInd = i;
			}
			if (smallest == Math.min(smallest, timetable.getTimetable()[i].size())) {
				sInd = i;
			}
			// System.out.println(timetable.getTimetable()[i].size());
		} // for
		
		// System.out.println(biggest + " " + bInd + "|" + smallest + " " + sInd);
		return !(biggest - smallest > 3);
	}
	
	public void printColumnLengths() {
		for (int i = 0; i < 8; i++) {
			System.out.println("Block " + BLOCK_NAMES[i] + " has " + timetable.getTimetable()[i].size() + " courses");
		} // for
	}
	

	public int printStudentTables(int n) { // prints and returns number of students with n courses
		int count = 0;
		for (Student student : students) {
			System.out.println(student.getId());
			student.printStudentTable();
			if(student.getStudentTimetable().getStudentTable().size() == n) {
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
	
	
	public void printFileTable() {
		System.out.println(timetable);
	}

} // SystemManager