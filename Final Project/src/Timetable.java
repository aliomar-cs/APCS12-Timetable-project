import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.util.HashMap;
import java.util.Map;

public class Timetable {
	private HashMap<String, ArrayList<Integer>> timetable;
	private ArrayList<Courses> courses;
	private ArrayList<Student> students;

	public Timetable(ArrayList<Courses> courses, ArrayList<Student> students) {
		this.courses = courses;
		this.timetable = new HashMap<String, ArrayList<Integer>>();
		this.students = students;
	} // Timetable

	public void initializePreMade() throws IOException {

		// ------------------------------------------------------------------------
		// this is where the csv or txt file with the timetable we already made
		// will be read in and saved in the timetable hashmap in order to
		// improve efficiency
		// ------------------------------------------------------------------------

		BufferedReader in = new BufferedReader(new FileReader("src/Final Project Data/masterTable.csv"));
		String[] lines = in.lines().toArray(String[]::new);

		for (int i = 0; i < lines.length; i++) {
			String[] temp = lines[i].split(", ");
			timetable.put(temp[0], new ArrayList<Integer>());
			for (int j = 1; j < temp.length; j++) {
				timetable.get(temp[0]).add(Integer.parseInt(temp[j]));
			} // for
		} // for i

	} // initializePreMade

	public void initialize() throws IOException {
		Rules rules = new Rules();

		for (int i = 0; i < 8; i++) {
			ArrayList<Integer> blocks = new ArrayList<Integer>();
			blocks.add(i + 1);
			timetable.put(courses.get(i).getCourse(), blocks);
		} // for i

		int currentBlock = 1;
		for (int i = 8; i < courses.size(); i++) {
			int minValue = Integer.MAX_VALUE;
			int minCourse = -1;
			// Fix MinCourse algorithm
			// Make clone of courses array
			for (int j = 8; j < courses.size(); j++) {
				if (i != j) {
					if (minValue > courses.get(i).compareStudents(courses.get(j), students)) {
						minValue = courses.get(i).compareStudents(courses.get(j), students);
						minCourse = j;
					} // if
				} // if
			} // for j

			// not sure what was happening here, we will have to come back to this and
			// see if we can figure it out. i think we were trying to incorporate the block
			// rules but we'll do that after we get our timetables working without the rules
			if (rules.getBlockRules().containsKey(courses.get(minCourse).getCourse())) {
				if (timetable.containsKey(courses.get(minCourse).getCourse())) {

				} // if
			} // if

			if (courses.get(i).getNumClasses() > 1) {
				ArrayList<Integer> blocks = new ArrayList<Integer>();
				int temp = currentBlock;
				for (int k = 1; k <= courses.get(i).getNumClasses(); k++) {
					if (k == 1) {
						blocks.add(temp);
						if (temp > 4) {
							temp = temp - 4;
						} else {
							temp = temp + 4;
						} // else
					}
					if (k > 1) {
						blocks.add(temp);
						temp = (int)(Math.random() * 8) + 1;
					} // if
				} // for
				timetable.put(courses.get(i).getCourse(), blocks);

			} else {
				ArrayList<Integer> blocks = new ArrayList<Integer>();
				blocks.add(currentBlock);

				timetable.put(courses.get(i).getCourse(), blocks);
			} // else

//			else {
//				ArrayList<Integer> blocks = new ArrayList<Integer>();
//				if (courses.get(minCourse).getNumClasses() > 1) {
//					int temp = currentBlock;
//					for (int k = 1; k < courses.get(minCourse).getNumClasses(); k++) {
//						if (k == 1) {
//							blocks.add(temp);
//							if (temp > 4) {
//								temp = temp - 4;
//							} else {
//								temp = temp + 4;
//							} // else
//						}
//						if (k > 1) {
//							blocks.add(temp);
//							if (temp > 4) {
//								temp--;
//							} else {
//								temp++;
//							} // else
//						} // if
//					} // for
//					timetable.put(courses.get(minCourse).getCourse(), blocks);
//				} // if
//				else {
//					blocks.add(currentBlock);
//					timetable.put(courses.get(minCourse).getCourse(), blocks);
//				} // else
//			} // else

			currentBlock++;

			if (currentBlock == 9) {
				currentBlock = 1;
			} // if
			
		} // i
		
		// assign alternate courses to blocks that null meaning that no main courses was assigned
		for(int i = 0; i < students.size(); i++) {
			for(int j = 0; j < students.get(i).getStudentTimetable().getStudentTable().size(); j++) {
				if(students.get(i).getStudentTimetable().getStudentTable() == null) {
					
				}
			} // for j
		} // for i
		
	} // initialize

	public HashMap<String, ArrayList<Integer>> getTimetable() {
		return this.timetable;
	}

	public String toString() {
		String output = "";
		int count = 1;

		for (Map.Entry<String, ArrayList<Integer>> entry : timetable.entrySet()) {
			String blocks = "";
			for (int block : entry.getValue()) {
				blocks += block + ", ";
			} // for
			output += entry.getKey() + ", " + blocks.substring(0, blocks.length() - 2) + "\n";
			count++;
		} // for

		return output;
	} // toString

} // Timetable