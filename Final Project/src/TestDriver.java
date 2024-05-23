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
		
		FileWriter writer = new FileWriter("output.txt"); 
		for(String str: courses) {
		  writer.write(str + System.lineSeparator());
		}
		writer.close();
		
		in = new BufferedReader(new FileReader("src/Final Project Data/cleanedstudentrequests.csv"));
		lines = in.lines().toArray(String[]::new);
		
		ArrayList<String> tempList = new ArrayList<String>();
		
		for(int i = 1; i < lines.length; i++) {
			String [] temp = lines[i].split(",");
			if(temp[0].equals("ID")) {
				tempList.add(temp[1]);
			} else if (temp[0].equals("Course")){
				continue;
			} else {
				tempList.add(temp[0] + " " + temp[11]);
			} // else
			
		} // for i
		
		ArrayList<String> studentCourses = new ArrayList<String>();
		String temp = "";
		for(String line:tempList) {
			try {
				Integer.parseInt(line);
			}catch(Exception e) {
				temp += line + " ";
				continue;
			} // catch
			studentCourses.add(temp);
			temp = "";
		} // for each
		
		/*
		 * FileWriter writer = new FileWriter("output.txt"); for(String str:
		 * studentCourses) { writer.write(str + System.lineSeparator()); }
		 * writer.close();
		 */
		
		SystemManager sm = new SystemManager();
		sm.initRules();
		
		for(int i = 1000; i <= LAST_ID; i++) {
			HashMap<String, Boolean> tempMap = new HashMap<String, Boolean>();
			for(int j = 0; j < studentCourses.size(); j++) {
				boolean alternative = false;
				if(studentCourses.get(j).contains("Y")) {
					alternative = true;
				} // if
				tempMap.put(studentCourses.get(j).split(" ")[0], alternative);
			} // for j
			students.add(sm.createStudent(i, tempMap));
		} // for i
		

	} // main
 
} // SchoolTimetable