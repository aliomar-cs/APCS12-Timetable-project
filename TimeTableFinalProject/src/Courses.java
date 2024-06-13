import java.util.*;

public class Courses {
	private String course;
	private int credits;
	private int size;
	private int requested;
	private int alternative;
	private int total; // amount of people requesting as alternative and a primary
	private int numClasses; // num of sections
	private int number; // id of the course
	private int numEnrolled;
	private ArrayList<Student> studentsWhoRequested;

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
		this.studentsWhoRequested = new ArrayList<Student>();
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
		this.studentsWhoRequested = new ArrayList<Student>();
	} // Courses

	public int compareStudents(Courses o, ArrayList<Student> students) {
		int studentOverlap = 0;

		for (int i = 0; i < students.size(); i++) {
			if (students.get(i).getCourses().containsKey(this.course) && students.get(i).getCourses().containsKey(o.course)) {
				studentOverlap++;
			} // if
		} // for i

		// May use in the future
//		for(int i = 0; i < students.size(); i++) {
//			for(Map.Entry<String, Boolean> entry: students.get(i).getCourses().entrySet()) {
//				for(Map.Entry<String, Boolean> entry2: students.get(i).getCourses().entrySet()) {
//					if(entry.getKey().equals(course) && entry2.getKey().equals(o)) {
//						if(!entry.getValue() && !entry2.getValue()) {
//							studentOverlap++;
//						} // if
//					} // if
//				} // for each
//			} // for each
//		} // for i

		return studentOverlap;
	} // compareStudents

	public void initializeStudents(ArrayList<Student> students) {
		if (this.numClasses >= 1) {
			for (int i = 0; i < students.size(); i++) {
				if (students.get(i).getCourses().containsKey(this.course)) {
					this.studentsWhoRequested.add(students.get(i));
				} // if
			} // for
		} // if
	}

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
		return this.course + ", worth " + this.credits + ", can fit " + this.size + " students. " + this.requested
				+ " students have requested this course as a primary course, and " + this.alternative
				+ " students have requested this course as an alternative. The course number is: " + this.number
				+ " and there will be " + this.numClasses + " blocks.";
	} // toString

} // Courses