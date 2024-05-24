import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class SystemManager {

	private static final int LAST_ID = 1869;

	public Student createStudent(int id, HashMap<String, Boolean> courses) {
		return new Student(id, courses);
	} // createStudent

	public Timetable createTable(String[] courses) {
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
					if(Integer.parseInt(temp[13]) > 0) {
						courses.add(
								new Courses(temp[1], creds, Integer.parseInt(temp[11]), Integer.parseInt(temp[7]), Integer.parseInt(temp[8]),Integer.parseInt(temp[13]), num));
						num++;
					} // if
				} // if
			} // for j
		} // for i
		
		int count = 0;
		for(Courses course:courses) {
			System.out.println(course);
			if(course.getNumClasses() == 1) {
				count++;
			}
		} // for each
		
		System.out.println(count);

		return courses;
	} // initCourses

	public ArrayList<Student> initStudents() throws IOException {
		ArrayList<Student> students = new ArrayList<Student>();

		BufferedReader in = new BufferedReader(new FileReader("src/Final Project Data/cleanedstudentrequests.csv"));
		String[] lines = in.lines().toArray(String[]::new);

		ArrayList<String> tempList = new ArrayList<String>();

		for (int i = 1; i < lines.length; i++) {
			String[] temp = lines[i].split(",");
			if (temp[0].equals("ID")) {
				tempList.add(temp[1]);
			} else if (temp[0].equals("Course")) {
				continue;
			} else {
				tempList.add(temp[0] + " " + temp[11]);
			} // else

		} // for i

		ArrayList<String> studentCourses = new ArrayList<String>();
		String temp = "";
		for (String line : tempList) {
			try {
				Integer.parseInt(line);
			} catch (Exception e) {
				temp += line + " ";
				continue;
			} // catch
			studentCourses.add(temp);
			temp = "";
		} // for each

		for (int i = 1000; i <= LAST_ID; i++) {
			HashMap<String, Boolean> tempMap = new HashMap<String, Boolean>();
			for (int j = 0; j < studentCourses.size(); j++) {
				boolean alternative = false;
				if (studentCourses.get(j).contains("Y")) {
					alternative = true;
				} // if
				tempMap.put(studentCourses.get(j).split(" ")[0], alternative);
			} // for j
			students.add(createStudent(i, tempMap));
		} // for i

		return students;
	} // initStudents

} // SystemManager