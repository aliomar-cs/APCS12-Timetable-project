import java.io.*;

public class SchoolTimetable {

	public static void main(String[] args) throws IOException {
		
		BufferedReader in = new BufferedReader(new FileReader("src/Final Project Data/Course Information (tally).csv"));
		String[] lines = in.lines().toArray(String[]::new);
		
		for(String line:lines) {
			System.out.println(line);
		}
		
		String [] courses = new String [lines.length];
		

	}

}
