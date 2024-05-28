import java.util.*;
import java.io.*;

public class studentTimeTable {
	private HashMap<String, Integer> timetable;
	private ArrayList<Student> students = new ArrayList<Student>();
	private ArrayList<Courses> courses = new ArrayList<Courses>();
	private Timetable  = // get timetable
	
	public studentTimeTable(int numCourses, ArrayList<Student> students, ArrayList<Courses> courses) {
		this.timetable = new HashMap<String, Integer>();
		this.students = students;
		this.courses = courses;
	} // Timetable
	
	public void initialize() {
		
		for(Student student : students) {
			boolean checkAlternatives = false;
			for(String studentCourse : student.getCourses().keySet()) {
				if(!checkAlternatives) {
					if(!student.getCourses().get(studentCourse)) {
						Courses temp = null;
						for(Courses course : courses) {
							if(course.getCourse().equals(studentCourse)) {
								temp = course;
								break;
							} // if
						} // for each
						
						if(temp.getNumEnrolled() < temp.getSize()) {
							for(int block:) {
								
							}
							timetable.put(studentCourse, );
						}
						
					} // if
				} else {
					
				}
				
				
			} // for
		} // for each
		
	} // initialize
}
