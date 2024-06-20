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

	public ArrayList<Section>[] initializePreMade(boolean changeTable) throws IOException {

		// ------------------------------------------------------------------------
		// this is where the csv or txt file with the timetable we already made
		// will be read in and saved in the timetable hashmap in order to
		// improve efficiency
		// ------------------------------------------------------------------------

		BufferedReader in = new BufferedReader(new FileReader("src/Final Project Data/changedTable"));
		String[] lines = in.lines().toArray(String[]::new);

		for (int i = 0; i < lines.length; i++) {
			String[] temp = lines[i].split(" ");
			for (int j = 0; j < temp.length; j += 2) {
				if (!temp[j].equals("*")) {
					int index = -1;
					for (int k = 0; k < courses.size(); k++) {
						if (courses.get(k).getCourse().equals(temp[j])) {
							index = k;
							break;
						} // if
					} // for k
					if (index != -1)
						timetable[j / 2].add(new Section(temp[j], courses.get(index).getSize(), j / 2));
				} // if
			} // for j
		} // for i

		if (changeTable) {
			return changeTable();
		} // if
		
		return timetable;

	} // initializePreMade

	public ArrayList<Section>[] changeTable() throws IOException {
		
		Rules rules = new Rules(courses);
		ArrayList<Section>[] tempTable = this.timetable.clone();
		
		Section temp1 = new Section();
		int index1 = -1;
		boolean rulesBroken = false;
		
		while(temp1.getName().equals("Default") || temp1.getName().contains("-L") || rulesBroken) {
			rulesBroken = false;
			int block = (int)(Math.random() * 8);
			index1 = (int)(Math.random() * timetable[block].size());
			temp1 = timetable[block].get(index1);
			
			if((block >= 0 && block <= 3)) {
				for(Courses course : rules.getFirstSemester()) {
					if(course.getCourse().equals(temp1.getName())) {
						rulesBroken = true;
						break;
					} // if
				} // for each
			} // if
			
			if((block >= 4 && block <= 7)) {
				for(Courses course : rules.getSecondSemester()) {
					if(course.getCourse().equals(temp1.getName())) {
						rulesBroken = true;
						break;
					} // if
				} // for each
			} // if			
		} // while
		
		Section temp2 = new Section();
		int index2 = -1;
		rulesBroken = false;
		
		while(temp2.getName().equals("Default") || temp2.getName().contains("-L") || rulesBroken) {
			rulesBroken = false;
			int block = (int)(Math.random() * 8);
			index2 = (int)(Math.random() * timetable[block].size());
			
			if(block != temp1.getBlock()) {
				temp2 = timetable[block].get(index2);
				
				if((block >= 0 && block <= 3)) {
					for(Courses course : rules.getFirstSemester()) {
						if(course.getCourse().equals(temp2.getName())) {
							rulesBroken = true;
							break;
						} // if
					} // for each
				} // if
				
				if((block >= 4 && block <= 7)) {
					for(Courses course : rules.getSecondSemester()) {
						if(course.getCourse().equals(temp2.getName())) {
							rulesBroken = true;
							break;
						} // if
					} // for each
				} // if		
			} else {
				rulesBroken = true;
			} // else
		} // while
				
		tempTable[temp1.getBlock()].set(index1, temp2);
		tempTable[temp2.getBlock()].set(index2, temp1);
		
		int temp = temp1.getBlock();
		temp1.setBlock(temp2.getBlock());
		temp2.setBlock(temp);
		
		return tempTable;
		
	} // changeTable

	public void initialize() throws IOException {
		Rules rules = new Rules(courses);

		@SuppressWarnings("unchecked")
		ArrayList<Courses> removable = (ArrayList<Courses>) courses.clone(); // copy of courses with references to the
																				// same objects but allows us
																				// to remove entries from it without
																				// affecting the courses ArrayList

		ArrayList<Courses> firstSemesterRules = (ArrayList<Courses>) rules.getFirstSemester().clone();
		ArrayList<Courses> secondSemesterRules = (ArrayList<Courses>) rules.getSecondSemester().clone();

		int mostClasses = 0;

		while (removable.size() != 0) {
			int currentBlock = (int) (Math.random() * 7); // random block between 0 and 7

			Courses currentClass = removable.get((int) (Math.random() * (removable.size()))); // random course in
																								// the removable
																								// courses array
																								// list
			ArrayList<Integer> checkedBlocks = new ArrayList<Integer>();

			checkedBlocks.add(currentBlock);

			// check this later it could be wrong
			while (timetable[currentBlock].size() + 1 > mostClasses) {
				currentBlock = (int) (Math.random() * 8);

				if (!checkedBlocks.contains(currentBlock)) {
					checkedBlocks.add(currentBlock);
				} // if

				if (checkedBlocks.size() >= 8) {
					break;
				} // if
					// System.out.println(currentBlock);
			} // while

			for (int i = 0; i < firstSemesterRules.size(); i++) {
				if (currentClass.getCourse().equals(firstSemesterRules.get(i).getCourse())) {
					if (currentBlock > 3) {
						currentBlock -= 4;
						firstSemesterRules.remove(i);
						break;
					} // if
				} // if
			} // for

			for (int i = 0; i < secondSemesterRules.size(); i++) {
				if (currentClass.getCourse().equals(secondSemesterRules.get(i).getCourse())) {
					if (currentBlock <= 3) {
						currentBlock += 4;
						secondSemesterRules.remove(i);
						break;
					} // if
				} // if
			} // for

			timetable[currentBlock].add(new Section(currentClass.getCourse(), currentClass.getSize(), currentBlock));

			// we need to fix the issue with the linear course distribution
			// it works as intended however there are a lot of linear courses
			// that do not meet the size requirement in one of the two semesters
			// thus it gets removed and no longer acts as a linear course
			if (currentClass.getCourse().contains("-L")) {
				if (currentBlock > 3) {
					timetable[currentBlock - 4].add(new Section(currentClass.getCourse(), currentClass.getSize(), currentBlock - 4));
				} else {
					timetable[currentBlock + 4].add(new Section(currentClass.getCourse(), currentClass.getSize(), currentBlock + 4));
				} // else
			} // if

			if (timetable[currentBlock].size() > mostClasses) {
				mostClasses = timetable[currentBlock].size();
			} // if

			int index = -1;
			for (int i = 0; i < removable.size(); i++) {
				if (currentClass.getCourse().equals(removable.get(i).getCourse())) {
					index = i;
				} // if
			} // for

			removable.get(index).setNumClasses(currentClass.getNumClasses() - 1);

			if (removable.get(index).getNumClasses() <= 0) {
				removable.remove(index);
			} // if

		} // while

	} // initialize
	
	public ArrayList<Section>[] getTimetable() {
		return timetable;
	}

	public void setTimetable(ArrayList<Section>[] other) {
		this.timetable = other;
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