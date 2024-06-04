import java.util.*;

public class Courses {
	private String course;
	private int credits;
	private int size;
	private int requested;
	private int alternative;
	private int total; // amount of people requesting as alternative and a primary
	private int numClasses;
	private int number; // id of the course
	private int numEnrolled;
	private int [] blocksEnrolled;
	
	public Courses() {
		this.course = "";
		this.credits = 0;
		this.size = 0;
		this.requested = 0;
		this.alternative = 0;
		this.total = 0;
		this.numClasses = 0;
		this.number = 0;
		this.numEnrolled = 0;
	}

	public Courses(String name, int creds, int size, int requested, int alternative, int numClasses, int number) {
		this.course = name;
		this.credits = creds;
		this.size = size;
		this.requested = requested;
		this.alternative = alternative;
		this.total = this.requested + this.alternative;
		this.numClasses = numClasses;
		this.number = number; // course number from 0 to the amount of courses - 1
		this.numEnrolled = 0;
	} // Courses
	
	public int compareStudents(ArrayList<Courses> courses, ArrayList<Student> students) {		
		int studentOverlap = Integer.MAX_VALUE;
		int minCourse = -1;
		for(int i = 0; i < courses.size(); i++) {
			int temp = 0;
			if(!courses.get(i).equals(this)) {
				for(int j = 0; j < students.size(); j++) {
					for(int k = 0; k < students.get(j).getCourses().size(); k++) {
						if(students.get(j).getCourses().containsKey(this.course) && students.get(j).getCourses().containsKey(courses.get(i).getCourse())) {
							temp++;
						} // if
					} // for k
				} // for j
				if(studentOverlap > temp) {
					studentOverlap = temp;
					minCourse = i;
				} // if
			} // if
		} // for i
		
		return minCourse;
	} // compareStudents
	
	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public int getCredits() {
		return credits;
	}

	public void setCredits(int credits) {
		this.credits = credits;
	}

	public int getSize() {
		return size;
	}

	public void setSize(int size) {
		this.size = size;
	}

	public int getRequested() {
		return requested;
	}

	public void setRequested(int requested) {
		this.requested = requested;
	}

	public int getAlternative() {
		return alternative;
	}

	public void setAlternative(int alternative) {
		this.alternative = alternative;
	}

	public int getTotal() {
		return total;
	}

	public void setTotal(int total) {
		this.total = total;
	}

	public int getNumClasses() {
		return numClasses;
	}

	public void setNumClasses(int numClasses) {
		this.numClasses = numClasses;
	}

	public int getNumber() {
		return number;
	}

	public void setNumber(int number) {
		this.number = number;
	}
	
	public int getNumEnrolled() {
		return this.numEnrolled;
	}
	
	public void setNumEnrolled(int num) {
		this.numEnrolled = num;
	}

	@Override
	public String toString() {
		return this.course + ", worth " + this.credits + ", can fit " + this.size + " students. " + this.requested + " students have requested this course as a primary course, and " 
				+ this.alternative + " students have requested this course as an alternative. The course number is: " + this.number + " and there will be " + this.numClasses + " blocks.";
	} // toString

} // Courses