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
	} // toString
	

} // Courses
