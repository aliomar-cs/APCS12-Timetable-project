public class Courses {
	private String course;
	private int credits;
	private int size;
	private int numClasses;
	private int number;
	
	public Courses(String name, int creds, int size, int numClasses, int number) {
		this.course = name;
		this.credits = creds;
		this.size = size;
		this.numClasses = numClasses;
		this.number = number;
	} // Courses
	
	@Override
	public String toString() {
		return this.course + ", worth " + this.credits + ", can fit " + this.size + " students. The course number is: " + this.number + " and there will be " + this.numClasses + " blocks.";
	}

	public String getCourse() {
		return course;
	}

	public int getCredits() {
		return credits;
	}

	public int getSize() {
		return size;
	}

	public int getNumClasses() {
		return numClasses;
	}

	public int getNumber() {
		return number;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public void setCredits(int credits) {
		this.credits = credits;
	}

	public void setSize(int size) {
		this.size = size;
	}

	public void setNumClasses(int numClasses) {
		this.numClasses = numClasses;
	}

	public void setNumber(int number) {
		this.number = number;
	}
	

}