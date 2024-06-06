import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class SystemManager {

	private static final int LAST_ID = 1869;
	private ArrayList<Student> students;
	private ArrayList<Courses> courses;
	private Timetable timetable;

	public Timetable getTimetable() {
		return timetable;
	}
	
	public SystemManager() throws IOException {
		students = initStudents();
		courses = initCourses();
		timetable = createTable();
		initRules();
	}

	public Student createStudent(int id, HashMap<String, Boolean> courses) {
		return new Student(id, courses);
	} // createStudent

	public Timetable createTable() throws IOException {
		Timetable table = new Timetable(courses, students);

		// table.initializePreMade(); // initializes the pre made table. switch back to
		// tables.initialize() after the
		// timetable class has been modified

		table.initialize();

		return table;
	}

	public void initRules() throws IOException {
		Rules.initialize();
	}

	public ArrayList<Courses> initCourses() throws IOException {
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

	public ArrayList<Student> initStudents() throws IOException {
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

		// String temp = "";
		// for (String line : tempList) {
		// try {
		// Integer.parseInt(line);
		// } catch (Exception e) {
		// temp += line + " ";
		// continue;
		// } // catch
		// studentCourses.add(temp);
		// temp = "";
		// } // for each

//		for (int i = 1000; i <= LAST_ID; i++) {
//			HashMap<String, Boolean> tempMap = new HashMap<String, Boolean>();
//			for (int j = 0; j < studentCourses.size(); j++) {
//				boolean alternative = false;
//				if (studentCourses.get(j).contains("Y")) {
//					alternative = true;
//				} // if
//				tempMap.put(studentCourses.get(j).split(" ")[0], alternative);
//			} // for j
//			students.add(createStudent(i, tempMap));
//		} // for i

		int id = -1;
		HashMap<String, Boolean> tempMap = new HashMap<String, Boolean>();
		for (int i = 0; i < tempList.size(); i++) {
			if ((!tempList.get(i).contains("Y") && !tempList.get(i).contains("N")) && i != 0) {
				students.add(createStudent(id, tempMap));
				tempMap = new HashMap<String, Boolean>();
				id = Integer.parseInt(tempList.get(i));
			} else if (i == 0) {
				id = Integer.parseInt(tempList.get(0));
			} else if (i == tempList.size() - 1) {
				String[] temp = tempList.get(i).split(" ");
				boolean isAlternative = temp[1].equals("Y");
				tempMap.put(temp[0], isAlternative);
				students.add(createStudent(id, tempMap));
			} else {
				String[] temp = tempList.get(i).split(" ");
				boolean isAlternative = temp[1].equals("Y");
				tempMap.put(temp[0], isAlternative);
			} // else
		} // for i

		return students;
	} // initStudents

	// Prints the master timetable in tabular form
	public void printTable() {

		@SuppressWarnings("unchecked")
		ArrayList<String>[] formattedCourses = (ArrayList<String>[]) new ArrayList[8];
		HashMap<String, ArrayList<Integer>> table = timetable.getTimetable();
		boolean hasCourses = true;
		boolean[] hasBlock = new boolean[8];

		// Initialize formattedCourses
		for (int i = 0; i < 8; i++) {
			formattedCourses[i] = new ArrayList<String>();
		} // for

		// Put all courses into ArrayList for printing
		for (Map.Entry<String, ArrayList<Integer>> entry : table.entrySet()) {
			for (int i : entry.getValue()) {
				Courses temp = new Courses();
				for(Courses course : courses) {
					if(course.getCourse().equals(entry.getValue())) {
						temp = course;
					}
				}
				formattedCourses[i - 1].add(entry.getKey() + " Students enrolled: " + temp.getSectionEnrolled().get(i));
			} // for
		} // for

		// Print header
		System.out.printf("%-30.30s|%-30.30s|%-30.30s|%-30.30s|%-30.30s|%-30.30s|%-30.30s|%-30.30s%n", "S1 A", "S1 B",
				"S1 C", "S1 D", "S2 A", "S2 B", "S2 C", "S2 D");
		// %-10.10s meaning:
		// % to start a thing
		// - to left align it
		// 10 to say min 10 characters
		// other 10 to say max 10 characters
		// s to say string

		// Print horizontal rule
		for (int i = 0; i < 87; i++) {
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
				if (formattedCourses[j].size() > i) {
					hasBlock[j] = true;
					hasCourses = true;
					printBlock[j] = formattedCourses[j].get(i);
				} else {
					printBlock[j] = "";
				} // else
			} // for

			System.out.printf("%-30.30s|%-30.30s|%-30.30s|%-30.30s|%-30.30s|%-30.30s|%-30.30s|%-30.30s%n",
					printBlock[0], printBlock[1], printBlock[2], printBlock[3], printBlock[4], printBlock[5],
					printBlock[6], printBlock[7]);

			i++;
		} // while

	}

	// Returns the percent of course requests fulfilled
	public double percentCoursesSatisfied() {
		int requests = 0; // number of courses requested
		int fills = 0; // number of requests satisfied

		for (Student i : students) {

			// HashMap for each loop copied from StackOverflow
			// Loops over all courses this student requested
			for (Map.Entry<String, Boolean> entry : i.getCourses().entrySet()) {

				requests++;

				// If this course is not an alternate and the student got it
				if (!entry.getValue() && i.inCourse(entry.getKey())) {
					fills++;
				} // if

			} // for
		} // for

		return (double) fills / requests * 100;
	}

	// Returns the percent of students with n or more course requests fulfilled
	// n = minimum number of requested courses a student must get to be considered
	// satisfied.
	// Precondition: 0 <= n <= 8
	public double percentStudentsSatisfied(int n) {
		int studentNum = 0; // number of students
		int satisfied = 0; // number of students satisfied

		for (Student i : students) {

			// Skip students who did not request 8 non alternate courses for this dataset
			int requests = 0;
			// HashMap for each loop copied from StackOverflow
			// Loops over all courses this student requested
			for (Map.Entry<String, Boolean> entry : i.getCourses().entrySet()) {

				// If this course is not an alternate
				if (!entry.getValue()) {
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

				// If this course is not an alternate and the student got it
				if (!entry.getValue() && i.inCourse(entry.getKey())) {
					fills++;
				} // if

			} // for

			if (fills >= n) {
				satisfied++;
			} // if
		} // for
		System.out.println("\nTotal Students: " + students.size() + "\tStudents with 8 or more requests: " + studentNum
				+ "\tStudents with " + n + "/8 or more: " + satisfied);
		return (double) satisfied / studentNum * 100;
	} // percentStudentsSatisfied

	public void initializeStudentTables() {
		for (int i = 0; i < students.size(); i++) {
			students.get(i).createTable(timetable, courses);
		} // for
	} // for

	public int printStudentTables(int n) { // prints and returns number of students with n courses
		int count = 0;
		for (Student student : students) {
			if (student.getStudentTimetable().getStudentTable().size() == n) {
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
			}
		} // for each
		return count;
	} // printStudentTables

	// prints and returns timetable of student with the given id
	public void printOneStudentTable(int id) {
		for (Student student : students) {
			if (student.getId() == id) {
				System.out.println(student.getId());
				student.printStudentTable();
				System.out.println();
			}
		} // for each
	}

	public void printMilestone2() {

		for (Student student : students) {

			if (student.getStudentTimetable().getStudentTable().size() == 8) {
				boolean run = true;
				for (Map.Entry<String, Integer> tableEntry : student.getStudentTimetable().getStudentTable().entrySet()) {
					for (Map.Entry<String, Boolean> courseEntry : student.getCourses().entrySet()) {
						if (tableEntry.getKey().equals(courseEntry.getKey()) && courseEntry.getValue()) {
							run = false;
						}
					}
				}
				if(run) {
					System.out.println(student.getId());
					for (Map.Entry<String, Integer> entry : student.getStudentTimetable().getStudentTable().entrySet()) {
						System.out.println(entry.getKey());
					} // for each
				} // if
			} // if
		} // for each

	} // printMilestone2

} // SystemManager