import java.util.*;

public class StudentTimetable {
	private HashMap<String, Integer> studentTable; // Courses this student is in, with what block they have it in
	private Student student;
	
	public StudentTimetable(Student student) {
		this.studentTable = new HashMap<String, Integer>();
		this.student = student;
	} // Timetable

	
	public void createStudentTable(Timetable timetable, ArrayList<Courses> courses) {
		
		@SuppressWarnings("unchecked")
		ArrayList<Section>[] removableTable = (ArrayList<Section>[])new ArrayList[8];
		for (int i = 0; i < 8; i++) {
			removableTable[i] = (ArrayList<Section>) timetable.getTimetable()[i].clone();
		} // for
		
		// Remove every course in the removableTable that this student does not want
		for (int i = 0; i < 8; i++) {
			for (int j = removableTable[i].size() - 1; j >= 0; j--) {
				boolean exclAlts = student.getCourses().containsKey(removableTable[i].get(j).getName()) // if this student wants this course and has it as an
						&& student.getCourses().get(removableTable[i].get(j).getName());				// alternate, exclude it
				
				// If this course is not contained in the list of courses this student wants (EXCLUDING ALTERNATES)
				if (!student.getCourses().containsKey(removableTable[i].get(j).getName()) || exclAlts) {
					removableTable[i].remove(j);
				} // if
			} // for
		} // for
		
		studentTable = recursiveTableMaker(0, removableTable, new HashMap<String, Integer>());
		
		/*
		ArrayList<Section>[] table = timetable.getTimetable();
		
		// Add non alternate classes
		// Iterate through every block
		for (int i = 0; i < 8; i++) {
			
			// Iterate through all courses this student wants
			wants:
			for (Map.Entry<String, Boolean> entry : student.getCourses().entrySet()) {
				
				// Iterate through every section in this block
				for (Section j : table[i]) {
					if (j.getName().equals(entry.getKey()) && j.hasSpace() && !entry.getValue()) {
						studentTable.put(j.getName(), i + 1);
						j.addStudent();
						break wants; // if we put a course in this block then break to the next block
					} // if
				} // for
			} // for
		} // for
		*/
		
		// System.out.println(this);
		
	} // createStudentTable
	
	// Returns the timetable for this student that has the most classes INCLUDING ALTERNATES
	private HashMap<String, Integer> recursiveTableMaker(int block, ArrayList<Section>[] masterTable, HashMap<String, Integer> currentTable) {
		
		if (block == 8) {
			return currentTable;
		} // if
		
		HashMap<String, Integer> tempTable = new HashMap<String, Integer>();
		HashMap<String, Integer> bestTable = (HashMap<String, Integer>) currentTable.clone();
		
		// For each section this student wants, test the branch where we take it
		for (Section i : masterTable[block]) {
			
			// if this section is available and the student doesn't already have it
			if (i.hasSpace() && !currentTable.containsKey(i.getName())) {
				tempTable = recursiveTableMaker(block + 1, masterTable, currentTable);
				tempTable.put(i.getName(), block);
				
				// if the best table with this course is better than the best one without it
				if (tempTable.size() > currentTable.size()) {
					currentTable = tempTable;
					i.addStudent();
				} // if
			} // if
		} // for
		
		// Try doing nothing with this block
		tempTable = recursiveTableMaker(block + 1, masterTable, currentTable);
		if (tempTable.size() > currentTable.size()) {
			currentTable = tempTable;
		} // if
		
		return currentTable;
	}

	public String toString() {
		String output = student.getId() + "\n--------------------------------------\n";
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
