import java.util.ArrayList;

public class StudentTimetable {
	String [] timeTable;
	ArrayList<Student> students = new ArrayList<Student>();
	ArrayList<Courses> courses = new ArrayList<Courses>();
	
	public StudentTimetable(int numCourses, ArrayList<Student> students, ArrayList<Courses> courses) {
		this.timeTable = new String [8];
		this.students = students;
	} // Timetable
	
	public void initialize() {
		
		
		
		for(int i = 0; i < timeTable.length; i++) {
			for(int k = 0; k < students.size(); k++) {
				for(int p = 0; p < students.get(k).getCourses().size(); p++) {
					if(students.get(k).getCourses().get(p).equals(courses.get(j).getCourse()) ) {
						
					} // if
				} // for p
			} // for k
		} // for i
	} // initialize
}
