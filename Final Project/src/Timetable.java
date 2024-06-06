import java.io.*;
import java.util.*;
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
		ArrayList<Courses> coursesClone = (ArrayList<Courses>) courses.clone();
//		for (int i = 0; i < 8; i++) {
//			ArrayList<Integer> blocks = new ArrayList<Integer>();
//			blocks.add(i + 1);
//			timetable.put(courses.get(i).getCourse(), blocks);
//		} // for i
		int currentBlock = 1;
		for (int i = coursesClone.size() - 1; i >= 0; i--) {
			int minValue = Integer.MAX_VALUE;
			int minCourse = -1;
			if (coursesClone.get(i).getSize() == 1) {
				i = coursesClone.size() - 1;
				System.out.println("here");
				// Fix MinCourse algorithm
				// Make clone of courses array
				for (int j = 1; j < coursesClone.size(); j++) {
					if (minValue > coursesClone.get(0).compareStudents(coursesClone.get(j), students)) {
						minValue = coursesClone.get(0).compareStudents(coursesClone.get(j), students);
						minCourse = j;
					} // if
				} // for j
				
				if (coursesClone.get(i).getNumClasses() > 1) {
					ArrayList<Integer> blocks = new ArrayList<Integer>();
					int temp = currentBlock;
					for (int k = 1; k <= coursesClone.get(i).getNumClasses(); k++) {
						if (k == 1) {
							blocks.add(temp);
							if (temp > 4) {
								temp = temp - 4;
							} else {
								temp = temp + 4;
							} // else
						} // if
						if (k > 1) {
							blocks.add(temp);
							temp = (int) (Math.random() * 8) + 1;
						} // if
					} // for
					timetable.put(coursesClone.get(i).getCourse(), blocks);
					timetable.put(coursesClone.get(minCourse).getCourse(), blocks);
				} else {
					ArrayList<Integer> blocks = new ArrayList<Integer>();
					blocks.add(currentBlock);
					timetable.put(coursesClone.get(i).getCourse(), blocks);
					timetable.put(coursesClone.get(minCourse).getCourse(), blocks);
				} // else
				
				coursesClone.remove(i);
				coursesClone.remove(minCourse);
				
			} else {
				
				if (coursesClone.get(i).getNumClasses() > 1) {
					ArrayList<Integer> blocks = new ArrayList<Integer>();
					int temp = currentBlock;
					for (int k = 1; k <= coursesClone.get(i).getNumClasses(); k++) {
						if (k == 1) {
							blocks.add(temp);
							if (temp > 4) {
								temp = temp - 4;
							} else {
								temp = temp + 4;
							} // else
						} // if
						if (k > 1) {
							blocks.add(temp);
							temp = (int) (Math.random() * 8) + 1;
						} // if
					} // for
					timetable.put(coursesClone.get(i).getCourse(), blocks);
				} else {
					ArrayList<Integer> blocks = new ArrayList<Integer>();
					blocks.add(currentBlock);
					timetable.put(coursesClone.get(i).getCourse(), blocks);
				} // else
				
				coursesClone.remove(i);
				
			} // else
			currentBlock++;
			if (currentBlock == 9) {
				currentBlock = 1;
			} // if
		} // i
		// assign alternate courses to blocks that null meaning that no main courses was
		// assigned
		for (int i = 0; i < students.size(); i++) {
			for (int j = 0; j < students.get(i).getStudentTimetable().getStudentTable().size(); j++) {
				if (students.get(i).getStudentTimetable().getStudentTable() == null) {
				}
			} // for j
		} // for i
	} // initialize
	
	public void check50Percent() {
		for(Map.Entry<String, ArrayList<Integer>> entry : this.timetable.entrySet()) {
			for(int i = 0; i < entry.getValue().size(); i++) {
				for(int j = 0; j < courses.size(); j++) {
					if(courses.get(j).getCourse().equals(entry.getValue())) {
						if(courses.get(j).getSectionEnrolled().get(i).intValue() < ((double) courses.get(j).getSize())/2) {
							timetable.values().remove(i);
						}
					}
				}
			}
		}
	}
	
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

