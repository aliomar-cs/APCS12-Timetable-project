import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class SystemManager {

	private static final int LAST_ID = 1869;
	private ArrayList<Student> students;
	private ArrayList<Courses> courses;
	private Timetable timetable;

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

		//table.initializePreMade(); // initializes the pre made table. switch back to tables.initialize() after the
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
				//System.out.println(temp[1]);
			} else if (temp[0].equals("Course")) {
				continue;
			} else {
				tempList.add(temp[0] + " " + temp[11]);
			} // else

		} // for i

		//String temp = "";
		//for (String line : tempList) {
		//	try {
		//		Integer.parseInt(line);
		//	} catch (Exception e) {
		//		temp += line + " ";
		//		continue;
		//	} // catch
		//	studentCourses.add(temp);
		//	temp = "";
		//} // for each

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
		for(int i = 0; i < tempList.size(); i++) {
			if((!tempList.get(i).contains("Y") && !tempList.get(i).contains("N")) && i != 0) {
				students.add(createStudent(id, tempMap));
				tempMap = new HashMap<String, Boolean>();
				id = Integer.parseInt(tempList.get(i));
			} else if (i == 0){
				id = Integer.parseInt(tempList.get(0));
			} else if(i == tempList.size() - 1){
				String [] temp = tempList.get(i).split(" ");
				boolean isAlternative = temp[1].equals("Y");
				tempMap.put(temp[0], isAlternative);
				students.add(createStudent(id, tempMap));
			} else {
				String [] temp = tempList.get(i).split(" ");
				boolean isAlternative = temp[1].equals("Y");
				tempMap.put(temp[0], isAlternative);
			} // else
		} // for i

		return students;
	} // initStudents

	public void printTable() {
		System.out.println(timetable);
	}

	// Returns the percent of course requests fulfilled
	public double percentSatisfied() {
		int requests = 0; // number of courses requested
		int fills = 0; // number of requests satisfied

		for (Student i : students) {

			// HashMap for each loop copied from StackOverflow
			// Loops over all courses this student requested
			for (Map.Entry<String, Boolean> entry : i.getCourses().entrySet()) {

				requests++;

				// If this course is not an alternate and the student got it
				if (!entry.getValue()
						&& true /* Replace with condition that checks if this student is in this course */) {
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

			// Skip students who did not request 8 courses for this dataset
			if (i.getCourses().size() != 8) {
				break;
			} // if

			studentNum++;
			int fills = 0; // number of requested courses this student got

			// HashMap for each loop copied from StackOverflow
			// Loops over all courses this student requested
			for (Map.Entry<String, Boolean> entry : i.getCourses().entrySet()) {

				// If this course is not an alternate and the student got it
				if (!entry.getValue()
						&& true /* Replace with condition that checks if this student is in this course */) {
					fills++;
				} // if

			} // for

			if (fills >= n) {
				satisfied++;
			} // if
		} // for

		return (double) satisfied / studentNum * 100;
	} // percentStudentsSatisfied

	public void initializeStudentTables() {
		for (int i = 0; i < students.size(); i++) {
			students.get(i).createTable(timetable, courses);
		} // for
	} // for

	public void printStudentTables() {
		int count = 0;
		for (Student student : students) {
			System.out.println(student.getId());
			student.printStudentTable();
			if(student.getStudentTimetable().getStudentTable().size() == 0) {
				count++;
			}
			System.out.println(count);
			System.out.println();
		} // for each
	} // printStudentTables
	
	public void printStudentOne() {
		System.out.println(students.get(0).getId() + "\n" + students.get(0).getCourses());
	}

} // SystemManager