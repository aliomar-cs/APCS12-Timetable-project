import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.util.HashMap;
import java.util.Map;

public class Timetable {
	private static HashMap<String, ArrayList<Integer>> timetable; // Course name, blocks this course is in (numbered 1-8)
	private ArrayList<Courses> courses;
	private ArrayList<Student> students;
	
	public Timetable(ArrayList<Courses> courses, ArrayList<Student> students) {
		this.courses = courses;
		this.timetable = new HashMap<String, ArrayList<Integer>>();
		this.students = students;
	} // Timetable
	
	public void initialize() {
		for(int i = 0; i < 8; i++) {
			ArrayList<Integer> blocks = new ArrayList<Integer>();
			blocks.add(i+1);
			timetable.put(courses.get(i).getCourse(), blocks);
		}
		
		int currentBlock = 1;
		for(int i = 8; i < courses.size(); i++) {
			int minValue = Integer.MAX_VALUE;
			int minCourse = -1;
			for(int j = 0; j < courses.size(); j++) {
				if(i != j) {
					if(minValue > courses.get(i).compareStudents(courses.get(j),students)) {
						minValue = courses.get(i).compareStudents(courses.get(j),students);
						minCourse = i;
					} // if
				} // if
			} // for j
			
			if(timetable.containsKey(courses.get(minCourse).getCourse())) {
				timetable.get(courses.get(minCourse).getCourse()).add(currentBlock);
			} else {
				ArrayList<Integer> blocks = new ArrayList<Integer>();
				blocks.add(currentBlock);
				timetable.put(courses.get(minCourse).getCourse(), blocks);
			} // else
			
			currentBlock++;

			if(currentBlock == 9) {
				currentBlock = 1;
			} // if
			
		} // i
		
	} // initialize
	
	public String toString() {
		String output = "";
		for(Map.Entry<String, ArrayList<Integer>> entry: timetable.entrySet()) {
			output += entry.getKey() + " in block " + entry.getValue() + "\n";
		} // for
		
		return output;
	} // toString
	
	
} // Timetable
