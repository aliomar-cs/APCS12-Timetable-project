import java.util.*;
import java.util.Map.Entry;
import java.io.*;

public class StudentTimetable {
	private HashMap<String, Integer> studentTable; // Courses this student is in, with what block they have it in
	private Student student;
	
	public StudentTimetable(Student student) {
		this.studentTable = new HashMap<String, Integer>();
		this.student = student;
	} // Timetable

	public void createStudentTable(Timetable timetable, ArrayList<Courses> courses) {
		
		ArrayList<Section>[] table = timetable.getTimetable();
		
		// Add non alternate classes
		for (Map.Entry<String, Boolean> entry : student.getCourses().entrySet()) {
			for (int i = 0; i < 8; i++) {
				for (Section j : table[i]) {
					if (j.getName().equals(entry.getKey()) && j.hasSpace() && !entry.getValue()) {
						studentTable.put(j.getName(), i + 1);
						j.addStudent();
						
						if (studentTable.size() == 8) {
							return;
						}
					} // if
				} // for
			} // for
		} // for
		
		// Add alternate classes if needed
		for (Map.Entry<String, Boolean> entry : student.getCourses().entrySet()) {
			for (int i = 0; i < 8; i++) {
				for (Section j : table[i]) {
					if (j.getName().equals(entry.getKey()) && j.hasSpace() && entry.getValue()) {
						studentTable.put(j.getName(), i + 1);
						j.addStudent();
						
						if (studentTable.size() == 8) {
							return;
						}
					} // if
				} // for
			} // for
		} // for
		
	} // createStudentTable

	public String toString() {
		String output = "--------------------------------------\n";
		for (Map.Entry<String, Integer> course : studentTable.entrySet()) {
			output += course.getKey() + " | " + course.getValue() + "\n";
		} // for

		return output;
	} // toString

	public HashMap<String, Integer> getStudentTable() {
		return studentTable;
	}

	public void setStudentTable(HashMap<String, Integer> studentTable) {
		this.studentTable = studentTable;
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}
	
	
	public boolean inCourse(String name) {
		return studentTable.containsKey(name);
	}
	
} // studentTimeTable
