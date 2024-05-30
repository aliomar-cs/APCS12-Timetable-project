import java.io.*;
import java.util.*;

public class SchoolTimetable {

	public static void main(String[] args) throws IOException {
		
		ArrayList<Integer> ids = new ArrayList<Integer>();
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
		
		
		
		SystemManager sm = new SystemManager();
		sm.initRules();
		

	} // main
 
} // SchoolTimetable
