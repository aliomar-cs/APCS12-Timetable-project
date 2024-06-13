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

	public void initialize() throws IOException {
		Rules rules = new Rules(courses);
		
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
		
		//Might need this
//		for(int i = 0; i < courses.size(); i++) {
//			courses.get(i).initializeStudents(students);
//		}		
		
		@SuppressWarnings("unchecked")
		ArrayList<Courses> removable = (ArrayList<Courses>) courses.clone(); // copy of courses with references to the same objects but allows us
																			 // to remove entries from it without affecting the courses ArrayList		
		
		int currentBlock = 0;
		int randTemp = 0;
		int maxOverlap = 0;
		int tempOverlap = 0;
		Courses currentClass = null;
		Courses maxOverlapClass = null;
		
		for(int i = 0; i < rules.getFirstSemester().size(); i++) {
			timetable[currentBlock].add(new Section(rules.getFirstSemester().get(i).getCourse(), rules.getFirstSemester().get(i).getSize()));
			removable.remove(rules.getFirstSemester().get(i));
			currentBlock = (currentBlock + 1) % 4;
		} // for
		
		currentBlock = 4;
		for(int i = 0; i < rules.getSecondSemester().size(); i++) {
			timetable[currentBlock].add(new Section(rules.getSecondSemester().get(i).getCourse(), rules.getSecondSemester().get(i).getSize()));
			removable.remove(rules.getSecondSemester().get(i));
			currentBlock++;
			
			if(currentBlock == 8) {
				currentBlock = 4;
			} // if
		} // for
		
		currentBlock = 0;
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
			timetable[currentBlock].add(new Section(maxOverlapClass.getCourse(), maxOverlapClass.getSize()));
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
		
		for(int i = 0; i < timetable.length; i++) {
			for(int j = 0; j < timetable[i].size(); j++) {
				if(timetable[i].get(j).getName().contains("-L") && i < 4) {
					timetable[i+4].add(timetable[i].get(j));
				} // if
			} // for
		} // for
		
		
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

	public ArrayList<Section>[] getTimetable() {
		return timetable;
	}

	public String toString() {
		String output = "";
		
		for (int i = 0; i < 8; i++) {
			String secs = "";
			for (Section sec : timetable[i]) {
				secs += sec.getName() + " ~" + sec.getMax() + ", ";
			} // for
			output += i + ", " + secs.substring(0, secs.length() - 2) + "\n";
		} // for

		return output;
	} // toString

} // Timetable