import java.util.*;
import java.util.Map.Entry;

public class StudentTimetable {
	private HashMap<Section, Integer> studentTable; // Courses this student is in, with what block they have it in
	private Student student; // the student with this student timetable

	public StudentTimetable(Student student) {
		this.studentTable = new HashMap<Section, Integer>();
		this.student = student;
	} // Timetable

	@SuppressWarnings("unlikely-arg-type")
	public void createStudentTimetables(Timetable timetable, ArrayList<Courses> courses, int block, boolean inclAlts) {

		ArrayList<Section> coursesInBlock = timetable.getTimetable()[block]; // the courses in the block passed through
																				// the parameter
		ArrayList<Section> potentialCourses = new ArrayList<Section>();
		
		for(Map.Entry<Section, Integer> entry : studentTable.entrySet()) {
			if(entry.getValue() == block) {
				return;
			} // if
		} // for
		
		// loop through the courses in the given block
		for (Section section : coursesInBlock) {
			// check which course the student wants in the block
			// if they want the course add it to the list of possible courses in that block
			if (student.wantsCourse(section.getName(), inclAlts)) {
				potentialCourses.add(section);
			} // if
		} // for each
		
		// check to see how many possible courses the student has
		if(potentialCourses.size() == 0) {
			return;
		}
		
		// loop through the student's possible courses for the given block
		for(int i = potentialCourses.size() - 1; i >= 0; i--) {
			boolean removeCourse = false;
			// find the section as a course object
			for(Courses course : courses) {
				if(course.getCourse().equals(potentialCourses.get(i).getClass())) {
					// if there is more than one section for the course it doesn't get priority
					if(course.getNumClasses() > 1) {
						removeCourse = true;
					} // if
					
				} // if
			} // for each
			if(potentialCourses.get(i).isValid()) {
				removeCourse = true;
			} // if
			
			if(removeCourse) {
				potentialCourses.remove(i);
			} // if
		} // for i
		
		Section bestSection = new Section();
		
		// loop through the potential courses and find the best course to give the student
		// priority is given to APS - one block for 8 credits, then linear courses - 8 credits
		// for two blocks, then to normal courses - 4 credits for one block
		// subject to change
		for(Section section : potentialCourses) {
			// add if ap
			if(section.getName().charAt(0) == 'A') {
				studentTable.put(section, block);
				section.addStudent();
				return;
			} // if
			// make best course equal to the linear course
			if(section.getName().contains("-L")) {
				bestSection = section;
			} // if
			// make best course normal course
			if(!bestSection.getName().contains("-L")) {
				bestSection = section;
			} // if
		} // for each
		
		// if the best course is not linear add it
		if(!bestSection.getName().contains("-L")) {
			studentTable.put(bestSection, block);
			bestSection.addStudent();
			return;
		} // if
		
		// add the linear course
		studentTable.put(bestSection, block);
		bestSection.addStudent();
		
		// add the linear course in the missing semester
		for(int i = 0; i < 8; i++) {
			if(i != block) {
				for(Section section : timetable.getTimetable()[i]) {
					if(section.getName().equals(bestSection.getName())) {
						studentTable.put(section, i);
						section.addStudent();
						return;
					} // if
				} // for each
			} // if
		} // for each
		
		

	} // createStudentTimetables

	// Assigns this student the least popular course they requested that is
	// available in the given block
	// timetable - master timetable
	// courses - ArrayList of all courses being run
	// block - number (0-7) of block to assign a course for this student to
	// inclAlts - whether or not to include alternates in the search
	public void createStudentTableForBlock(Timetable timetable, ArrayList<Courses> courses, int block,
			boolean inclAlts) {

		ArrayList<Section> blockTable = timetable.getTimetable()[block];
		Section best = null;
		int bestPop = Integer.MAX_VALUE;
		int tempPop = 0;

		for (Section i : blockTable) {

			// If this student wants this course, and the section has space, and the student
			// is not already in this course
			if (student.wantsCourse(i.getName(), inclAlts) && i.hasSpace() && !inCourse(i.getName())) {
				tempPop = getSectionPopularity(i, courses);

				if (tempPop < bestPop) {
					best = i;
					bestPop = tempPop;
				} // if
			} // if
		} // for

		if (best != null) {
			best.addStudent();
			studentTable.put(best, block);
		} // if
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
