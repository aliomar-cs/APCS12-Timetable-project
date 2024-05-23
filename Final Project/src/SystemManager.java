import java.io.IOException;
import java.util.*;

public class SystemManager {
	
	public Student createStudent (int id, HashMap<String, Integer[]> courses) {
		return new Student(id, courses);
	} // createStudent
	
	public Timetable createTable(String [] courses) {
		Timetable table = new Timetable(courses.length);
		
		table.initialize();
		
		return table;
		
	}
	
	public Timetable createTable(ArrayList<String> courses) {
		Timetable table = new Timetable(courses.size());
		
		table.initialize();
		
		return table;
		
	}
	
	public void initRules() throws IOException {
		Rules.initialize();
	}
	
	
}