import java.io.*;
import java.util.*;

public class Timetable {
	private HashMap<String, ArrayList<Integer>> timetable;
	private ArrayList<Courses> courses;
	private ArrayList<Student> students;

	public Timetable(ArrayList<Courses> courses, ArrayList<Student> students) {
		this.courses = courses;
		this.timetable = new HashMap<String, ArrayList<Integer>>();
		this.students = students;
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
			timetable.put(temp[0], new ArrayList<Integer>());
			for (int j = 1; j < temp.length; j++) {
				timetable.get(temp[0]).add(Integer.parseInt(temp[j]));
			} // for
		} // for i

	} // initializePreMade

	public void initialize() throws IOException {
		Rules rules = new Rules();
		Collections.sort(courses, Comparator.comparingInt(Courses::getNumClasses));

		ArrayList<Courses> coursesClone = (ArrayList<Courses>) courses.clone();
		Courses[][] masterTable = new Courses [8][(courses.size()/8)+1];
		
		int block = 0;
		while(block < 8) {
			ArrayList<Courses> leastOverlap = new ArrayList<Courses>();
			leastOverlap.add(coursesClone.get(0));
			
			
			for(int j = coursesClone.size() - 1; j >= 1; j--) {
				int bestFit = coursesClone.get(j).compareStudents(coursesClone,students);
				leastOverlap.add(coursesClone.get(bestFit));
				leastOverlap.add(coursesClone.get(j));
				coursesClone.remove(j);
				coursesClone.remove(bestFit);
		    	j--;
			} // for i
			
			int temp = 0;
			for(int j = 0; temp < 16;) {
				masterTable[block][temp] = leastOverlap.get(j);
				leastOverlap.remove(j);
				temp++;
			} // for j
			
			block++;
			coursesClone = leastOverlap;
			
		} // while
		
		masterTable[0][16] = coursesClone.get(0);
		coursesClone.remove(0);
		masterTable[1][16] = coursesClone.get(0);
		coursesClone.remove(0);
		masterTable[2][16] = coursesClone.get(0);
		coursesClone.remove(0);
		
		for(int i = 0; i < masterTable.length; i++) {
			System.out.println("Block" + i);
			for(int j = 0; j < masterTable[i].length; j++) {
				System.out.println(masterTable[i][j]);
			}
		}

	} // initialize

	public HashMap<String, ArrayList<Integer>> getTimetable() {
		return this.timetable;
	}

	public String toString() {
		String output = "";
		int count = 1;

		for (Map.Entry<String, ArrayList<Integer>> entry : timetable.entrySet()) {
			String blocks = "";
			for (int block : entry.getValue()) {
				blocks += block + ", ";
			} // for
			output += entry.getKey() + ", " + blocks.substring(0, blocks.length() - 2) + "\n";
			count++;
		} // for

		return output;
	} // toString

} // Timetable