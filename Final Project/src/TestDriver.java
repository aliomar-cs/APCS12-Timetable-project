import java.io.*;
import java.util.*;

public class TestDriver {
	
	private static final int LAST_ID = 1869;

	public static void main(String[] args) throws IOException {
		
		ArrayList<Student> students = new ArrayList<Student>();
		ArrayList<String> courses = new ArrayList<String>();
		
		BufferedReader in = new BufferedReader(new FileReader("src/Final Project Data/Course Information (tally).csv"));
		String[] lines = in.lines().toArray(String[]::new);
		
		for(int i = 5; i < lines.length; i++) {
			String [] temp = lines[i].split(",");
			for(int j = 0; j < temp.length; j++) {
				if(j == 1 && temp[j] != "" && (temp[j].contains("M") || temp[j].contains("A") || temp[j].contains("X"))) {
					courses.add(temp[j]);
				} // if
			} // for j
		} // for i
		
		in = new BufferedReader(new FileReader("src/Final Project Data/cleanedstudentrequests.csv"));
		lines = in.lines().toArray(String[]::new);
		
		int id = 0;
		ArrayList<String> tempList = new ArrayList<String>();
		
		for(int i = 0; i < lines.length; i++) {
			String [] temp = lines[i].split(",");
			if(temp[0].equals("ID")) {
				tempList.add(temp[1]);
			} else if (temp[0].equals("Course")){
				continue;
			} else {
				tempList.add(temp[0]);
			} // else
			
		} // for i
		
		for(String line:tempList) {
			System.out.println(line);
		}
		
		
		SystemManager sm = new SystemManager();
		sm.initRules();
		
		for(int i = 1000; i <= LAST_ID; i++) {
			//students.add(sm.createStudent(i, ));
		}
		

	} // main
 
} // SchoolTimetable