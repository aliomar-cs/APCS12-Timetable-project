
public class Section {
	
	private String name; // course name
	private int enrolled; // number of students enrolled
	private int maxCap; // max capacity of course
	
	public Section() {
		name = "Default";
		enrolled = -1;
		maxCap = -1;
	}
	
	public Section(String n, int max) {
		name = n;
		enrolled = 0;
		maxCap = max;
	}
	
	
	public void addStudent() {
		enrolled++;
	}
	
	
	public String getName() {
		return name;
	}
	
	public int getEnrolled() {
		return enrolled;
	}
	
	public int getMax() {
		return maxCap;
	}
	
	// Returns if this class should run (at or above 50% of max capacity)
	public boolean isValid() {
		return (double) enrolled / maxCap >= 0.5;
	}
	
	// Returns if this class can fit another student
	public boolean hasSpace() {
		return enrolled < maxCap;
	}
	
	public boolean equals(Section other) {
		return name.equals(other.getName()) && enrolled == other.getEnrolled() && maxCap == other.getMax();
	}
	
}
