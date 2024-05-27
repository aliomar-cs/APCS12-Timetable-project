import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.util.HashMap;

public class Timetable {
	private boolean [][] timeTable; // // in the format [block][courses]
	private ArrayList<Courses> courses = new ArrayList<Courses>();
	
	public Timetable(ArrayList<Courses> courses) {
		this.courses = courses;
		this.timeTable = new String [8][courses.size()];
	} // Timetable
	
	public void initialize() {
		int minValue = Integer.MAX_VALUE;
		int minCourse = -1;
		for(int i = 0; i < courses.size(); i++) {
			for(int j = 0 ; j < courses.size(); j++) {
				if(i != j) {
					if(minValue > courses.get(i).compareStudents(courses.get(j))) {
						minValue = courses.get(j).getNumber();
					} // if
				} // if
			} // for j
		} // i
		
	} // initialize
	
	
} // Timetable
