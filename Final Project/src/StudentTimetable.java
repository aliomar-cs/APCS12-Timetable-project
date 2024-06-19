import java.util.*;
import java.util.Map.Entry;

public class StudentTimetable {
	private HashMap<Section, Integer> studentTable; // Courses this student is in, with what block they have it in
	private Student student; // the student with this student timetable

	public StudentTimetable(Student student) {
		this.studentTable = new HashMap<Section, Integer>();
		this.student = student;
	} // Timetable

	// Assigns this student the least popular course they requested that is
	// available in the given block
	// timetable - master timetable
	// courses - ArrayList of all courses being run
	// block - number (0-7) of block to assign a course for this student to
	// inclAlts - whether or not to include alternates in the search
	public void createStudentTableForBlock(Timetable timetable, ArrayList<Courses> courses, int block,
			boolean inclAlts) {

		ArrayList<Section> blockTable = timetable.getTimetable()[block];
		ArrayList<Section> invalidCourses = new ArrayList<Section>();
		Section best = null;
		int bestPop = Integer.MAX_VALUE;
		int tempPop = 0;

		// if the student already has a course in the
		// given block exit the method
		if (studentTable.containsValue(block)) {
			return;
		} // if

		while (true) {
			best = null;
			for (Section i : blockTable) {

				// If this student wants this course, and the section has space, and the student
				// is not already in this course
				if (student.wantsCourse(i.getName(), inclAlts) && i.hasSpace() && !inCourse(i.getName()) && !invalidCourses.contains(i)) {
					tempPop = getSectionPopularity(i, courses);
					
					if (tempPop < bestPop) {
						best = i;
						bestPop = tempPop;
					} // if
				} // if
			} // for

			if (best != null) {
				boolean linearIsValid = true;
				if (best.getName().contains("-L")) {
					linearIsValid = false;
					if (block < 4) {
						for (int i = 4; i < 8; i++) {
							for (Section section : timetable.getTimetable()[i]) {
								if (section.getName().equals(best.getName()) && section.hasSpace()) {
									section.addStudent();
									studentTable.put(section, i);
									
									student.setFulfilledReqs(student.getFulfilledReqs() + 1);
									if(!inclAlts) {
										student.setFulfilledPrimaryReqs(student.getFulfilledPrimaryReqs() + 1);
									} // if
									
									linearIsValid = true;
									break;
								} // if
							} // for each
						} // for
					} else {
						for (int i = 0; i < 4; i++) {
							for (Section section : timetable.getTimetable()[i]) {
								if (section.getName().equals(best.getName()) && section.hasSpace()) {
									section.addStudent();
									studentTable.put(section, i);
									
									student.setFulfilledReqs(student.getFulfilledReqs() + 1);
									if(!inclAlts) {
										student.setFulfilledPrimaryReqs(student.getFulfilledPrimaryReqs() + 1);
									} // if
									
									linearIsValid = true;
									break;
								} // if
							} // for each
						} // for
					} // else
				} // if
				
				if (linearIsValid) {
					best.addStudent();
					studentTable.put(best, block);
					
					student.setFulfilledReqs(student.getFulfilledReqs() + 1);
					if(!inclAlts) {
						student.setFulfilledPrimaryReqs(student.getFulfilledPrimaryReqs() + 1);
					} // if
					
					break;
				} else {
					invalidCourses.add(best);
				} // else
			} else {
				break;
			} // else
		} // while
	} // createStudentTable

	private int getSectionPopularity(Section sec, ArrayList<Courses> courses) {
		for (Courses i : courses) {
			if (sec.getName().equals(i.getCourse())) {
				return i.getRequested();
			} // if
		} // for
		return -1; // section is not in courses
	}

	// Increments the student count on all sections this student is in
	private void addStudentToSections() {
		for (Map.Entry<Section, Integer> entry : studentTable.entrySet()) {
			entry.getKey().addStudent();
		} // for
	}

	public String toString() {
		String output = student.getId() + "\n--------------------------------------\n";
		HashMap<Integer, Section> reverse = new HashMap<Integer, Section>();

		for (Map.Entry<Section, Integer> course : studentTable.entrySet()) {
			reverse.put(course.getValue(), course.getKey());
		} // for

		for (int i = 0; i < studentTable.size(); i++) {
			if (reverse.get(i) != null) {
				output += reverse.get(i).getName() + " | " + i + "\n";
			}
		} // for

		return output;
	} // toString

	public HashMap<Section, Integer> getStudentTable() {
		return studentTable;
	}

	public void setStudentTable(HashMap<Section, Integer> studentTable) {
		this.studentTable = studentTable;
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

	// Returns whether or not this student is in a course with this name
	public boolean inCourse(String name) {
		return inCourseGeneral(name, studentTable);
	}

	// Returns whether or not this student is in a course with this name
	// Generalized to accept any timetable as an input
	private boolean inCourseGeneral(String name, HashMap<Section, Integer> table) {
		for (Map.Entry<Section, Integer> entry : table.entrySet()) {
			if (entry.getKey().getName().equals(name)) {
				return true;
			} // if
		} // for
		return false;
	}

} // studentTimeTable
