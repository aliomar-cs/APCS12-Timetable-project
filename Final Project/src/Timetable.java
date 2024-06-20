import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.io.BufferedReader;

public class Timetable {
	private ArrayList<Section>[] timetable;
	private ArrayList<Courses> courses;
	private ArrayList<Student> students;

	@SuppressWarnings("unchecked")
	public Timetable(ArrayList<Courses> courses, ArrayList<Student> students) {
		this.courses = courses;
		this.students = students;
		this.timetable = (ArrayList<Section>[]) new ArrayList[8];
		for (int i = 0; i < 8; i++) {
			timetable[i] = new ArrayList<Section>();
		}
	} // Timetable

	public void initializePreMade() throws IOException {

		// ------------------------------------------------------------------------
		// this is where the csv or txt file with the timetable we already made
		// will be read in and saved in the timetable hashmap in order to
		// improve efficiency
		// ------------------------------------------------------------------------

		BufferedReader in = new BufferedReader(new FileReader("src/Final Project Data/masterTable.csv"));
		String[] lines = in.lines().toArray(String[]::new);

		for (int i = 0; i < lines.length; i++) {
			String[] temp = lines[i].split(", ");
			for (int j = 1; j < temp.length; j++) {
				String[] temp2 = temp[j].split(" ~");
				timetable[Integer.parseInt(temp[0])].add(new Section(temp2[0], Integer.parseInt(temp2[1])));
			} // for
		} // for i

	} // initializePreMade

	public void initialize() {
		
		// Old randomized assignment method
		/*
		// Iterate through every course
		for (int i = 0; i < courses.size(); i++) {
			
			// Repeatedly initialize this course for each section it has
			for (int j = 0; j < courses.get(i).getNumClasses(); j++) {
				timetable[(int)(Math.random() * 8)].add(new Section(courses.get(i).getCourse(), courses.get(i).getSize()));
			} // for
		} // for
		// */
		
		// My attempt at least overlap method
		
		@SuppressWarnings("unchecked")
		ArrayList<Courses> removable = (ArrayList<Courses>) courses.clone(); // copy of courses with references to the same objects but allows us
																			 // to remove entries from it without affecting the courses ArrayList
		
		int currentBlock = 0;
		int randTemp = 0;
		int maxOverlap = 0;
		int tempOverlap = 0;
		Courses currentClass = null;
		Courses maxOverlapClass = null;
		
		// Get a random course on start and add it
		randTemp = (int)(Math.random() * removable.size());
		currentClass = removable.get(randTemp);
		removable.remove(randTemp);
		timetable[currentBlock].add(new Section(currentClass.getCourse(), currentClass.getSize()));
		
		while(removable.size() > 1) {
			maxOverlap = 0;
			
			// Find the course with the most overlap (that has a section left) with this course to put immediately after this course
			maxOverlapClass = removable.get(0);
			for (Courses i : removable) {
				tempOverlap = currentClass.compareStudents(i, students);
				if (tempOverlap > maxOverlap && sectionLeft(maxOverlapClass.getCourse(), maxOverlapClass.getNumClasses())) {
					maxOverlap = tempOverlap;
					maxOverlapClass = i;
				} // if
			} // for
			
			// Add course and set current class to the new course
			/*
			timetable[currentBlock].add(new Section(maxOverlapClass.getCourse(), maxOverlapClass.getSize()));
			
			// If this is a linear course
			if (maxOverlapClass.getCourse().contains("-L")) {
				if (currentBlock > 3) {
					timetable[currentBlock - 4].add(new Section(maxOverlapClass.getCourse(), maxOverlapClass.getSize()));
				} else {
					timetable[currentBlock + 4].add(new Section(maxOverlapClass.getCourse(), maxOverlapClass.getSize()));
				} // else
			} // if
			*/
			currentClass = maxOverlapClass;
			
			// find current class in removable list and remove it if it is out of sections now
			if (!sectionLeft(currentClass.getCourse(), currentClass.getNumClasses())) {
				
				// iterate end to front because of ArrayList shuffling
				for (int i = removable.size() - 1; i >= 0; i--) {
					if (removable.get(i).getCourse().equals(currentClass.getCourse())) {
						removable.remove(i);
					} // if
				} // for
			} // if
			
			currentBlock = (currentBlock + 1) % 8; // increment to the next block with looping back to 1 after 7
		} // while
		// */
		
	} // initialize
	
	// Returns whether or not this course has a section left to assign
	// name - name of the course
	// max - number of sections allocated to this course
	private boolean sectionLeft(String name, int max) {
		int used = 0; // sections used
		
		for (ArrayList<Section> i : timetable) {
			for (Section j : i) {
				if (j.getName().equals(name)) {
					used++;
				} // if
			} // for
		} // for
		
		return used < max;
	}
	
	
	// Assigns this student a course in this block if possible
	public boolean assignStudent(Student s, int block) {
		
		// Is there already a course in this block that the student wants?
		// If so, give it to them.
		for (Section i : timetable[block]) {
			if (s.getCourses().containsKey(i.getName()) && i.hasSpace() && s.canEnter(i, true)) {
				s.assignSection(i, block);
				return true;
			} // if
		} // for
		
		return false;
	}
	
	// Adds a section of course to the master timetable in this block if possible
	// Returns true on success, returns false if that course was out of sections
	public boolean addCourse(Courses c, int block) {
		if (c.sectionLeft()) {
			c.addSection();
			timetable[block].add(new Section(c.getCourse(), c.getSize()));
			return true;
		} // if
		
		return false;
	}
	

	public ArrayList<Section>[] getTimetable() {
		return timetable;
	}
	
	public void setTimetable(ArrayList<Section>[] table) {
		timetable = table;
	}

	public String toString() {
		String output = "";
		
		for (int i = 0; i < 8; i++) {
			String secs = "";
			if (timetable[i].size() > 0) {
				for (Section sec : timetable[i]) {
					secs += sec.getName() + " ~" + sec.getMax() + ", ";
				} // for
				output += i + ", " + secs.substring(0, secs.length() - 2) + "\n";
			} // if
		} // for

		return output;
	} // toString

} // Timetable