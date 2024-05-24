public class Courses {
	private String course;
	private int credits;
	private int size;
	private int requested;
	private int alternative;
	private int total;
	private int numClasses;
	private int number;

	public Courses(String name, int creds, int size, int requested, int alternative, int numClasses, int number) {
		this.course = name;
		this.credits = creds;
		this.size = size;
		this.requested = requested;
		this.alternative = alternative;
		this.total = this.requested + this.alternative;
		this.numClasses = numClasses;
		this.number = number;
	} // Courses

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

	@Override
	public String toString() {
		return this.course + ", worth " + this.credits + ", can fit " + this.size + " students. " + this.requested + " students have requested this course as a primary course, and " 
				+ this.alternative + " students have requested this course as an alternative. The course number is: " + this.number + " and there will be " + this.numClasses + " blocks.";
	} // toString

} // Courses
