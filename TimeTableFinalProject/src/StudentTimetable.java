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
		
		//System.out.println(courses);
		//System.out.println(timetable);
		
		boolean checkAlternatives = false;
		for (String studentCourse : student.getCourses().keySet()) {

			// find a way to check if the student has all the courses they requested
			// if they do, exit the method with the timetable. if they dont, enter
			// the else statement where you add the students alternatives to their schedule
			
			//System.out.println(student.getId());
			//System.out.println(studentCourse);
			
			if (!checkAlternatives) {
				//if (!student.getCourses().get(studentCourse)) { // this is an important line that we need to fix ------------------------------------------
					Courses temp = new Courses();
					for (Courses course : courses) {
						if (course.getCourse().equals(studentCourse)) {
							temp = course;
							break;
						} // if
					} // for each
					
					//System.out.println(temp);
					//System.out.println();

					// here we need to check if there is space for the student in the course and
					// then
					// determine which semester/block has space for the student. if there is space
					// in
					// a block and the student does not currently have a course in that block, they
					// will
					// be added to the course in that block

					// Jayden----------------------------------------------------------------------
					// i have not yet implemented a way to determine how many people are in a given
					// block,
					// but i have checked to see if one of the classes is full and then checked to
					// find the
					// blocks that the course is available in. then i check to see if the student
					// has a course
					// in that block already, and if they don't i give them the course
					if (!temp.getCourse().equals("") && temp.getNumEnrolled() < temp.getSize()) {
						for (Map.Entry<String, ArrayList<Integer>> checkCourse : timetable.getTimetable().entrySet()) {
							if (checkCourse.getKey().equals(temp.getCourse())) {
								boolean hasClass = false;
								int block = 0;
								for (int tempBlock : checkCourse.getValue()) {
									hasClass = false;

									for (Map.Entry<String, Integer> entry : studentTable.entrySet()) {
										if (entry.getValue() == tempBlock) {
											hasClass = true;
											break;
										} // if
									} // for each
									if (!hasClass) {
										block = tempBlock;
										break;
									} // if
								} // for each

								if (!hasClass) {
									this.studentTable.put(studentCourse, block);
									temp.setNumEnrolled(temp.getNumEnrolled() + 1);
									temp.addStudentToSection(block);
									break;
								} // if

							} // if

						} // for each
					} // if

				//} // if
			} else {
				// segment where we add alternatives
			}

		} // for
		
	} // initialize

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