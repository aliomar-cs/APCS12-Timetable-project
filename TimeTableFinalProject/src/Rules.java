import java.io.*;
import java.util.*;

public class Rules {
	private static HashMap<String, String> blockRules = new HashMap<String, String>();
	private static HashMap<String, String> sequenceRules = new HashMap<String, String>();;
	private static ArrayList<Courses> firstSemester = new ArrayList<Courses>();
	private static ArrayList<Courses> secondSemester = new ArrayList<Courses>();
	private static ArrayList<Courses> courses = new ArrayList<Courses>();
	private static ArrayList<Courses> linearCourses = new ArrayList<Courses>();
	
	public Rules(ArrayList<Courses> courses) throws IOException {
		this.courses = courses;
		initialize();
	}

	public static HashMap<String, String> getBlockRules() {
		return blockRules;
	}

	public static void setBlockRules(HashMap<String, String> blockRules) {
		Rules.blockRules = blockRules;
	}

	public static HashMap<String, String> getSequenceRules() {
		return sequenceRules;
	}

	public static void setSequenceRules(HashMap<String, String> sequenceRules) {
		Rules.sequenceRules = sequenceRules;
	}

	public static void initialize() throws IOException {
		BufferedReader in = new BufferedReader(new FileReader("src/Final Project Data/Course Blocking Rules.csv"));
		String[] lines = in.lines().toArray(String[]::new);

		ArrayList<String> rules = new ArrayList<String>();

		for (int i = 5; i < lines.length; i++) {
			String[] temp = lines[i].split(",");
			if (temp.length >= 2 && lines[i].contains("Schedule")) {
				for (int j = 0; j < temp.length; j++) {
					if (temp[j].contains("M") || temp[j].contains("A") || temp[j].contains("X")) {
						rules.add(lines[i]);
						break;
					} // if
				} // for j
			} // if
		} // for i

		for (int i = 0; i < rules.size(); i++) {
			String[] temp = rules.get(i).split(",");
			String newString = "";
			for (int j = 2; j < temp.length; j++) {
				String[] temp2 = temp[j].split(" ");
				for (int k = 0; k < temp2.length; k++) {
					if (temp2[k].contains("-")) {
						newString += temp2[k] + " ";
					} // if
				} // for k
			} // for j
			if (rules.get(i).contains("NotSimultaneous")) {
				newString += "no";
			} else {
				newString += "yes";
			} // else

			rules.set(i, newString);
		} // for i

		for (int i = 0; i < rules.size(); i++) {
			String[] temp = rules.get(i).split(" ");
			for (int j = 0; j <= temp.length - 3; j++) {
				blockRules.put(temp[j], temp[j + 1] + " " + temp[temp.length - 1]);
			} // for j
		} // for i

		in = new BufferedReader(new FileReader("src/Final Project Data/Course Sequencing Rules.csv"));
		lines = in.lines().toArray(String[]::new);
		boolean before = false;
		rules = new ArrayList<String>();

		for (int i = 5; i < lines.length; i++) {
			String[] temp = lines[i].split(",");
			if (temp.length >= 2 && lines[i].contains("Sequence")) {
				for (int j = 0; j < temp.length; j++) {
					if (temp[j].contains("M") || temp[j].contains("A") || temp[j].contains("X")) {
						rules.add(lines[i]);
						break;
					} // if
				} // for j
			} // if
		} // for i

		for (int i = 0; i < rules.size(); i++) {
			String[] temp = rules.get(i).split(" ");
			String newString = "";
			for (int j = 0; j < temp.length; j++) {
				if (temp[j].contains("M") || temp[j].contains("A") || temp[j].contains("X")) {
					
					newString += temp[j] + " ";
				} else if(temp[j].contains("before")) {
					newString += "before ";
				}
			} // for j
			rules.set(i, newString);
		} // for i

		for (int i = 0; i < rules.size(); i++) {
			if (rules.get(i).contains(",")) {
				String newString = rules.get(i).replace(",", "");
				rules.set(i, newString);
			} // if

			if (rules.get(i).contains("\"")) {
				String newString = rules.get(i).replace("\"", "");
				rules.set(i, newString);
			} // if
		} // for i

		for (int i = 0; i < rules.size(); i++) {
			before = false;
			String[] temp = rules.get(i).split(" ");
			for (int j = 0; j < temp.length; j++) {
				if(temp[j].equals("before")) {
					before = true;
					continue;
				} // if
				
				if(!before && findCourse(temp[j]) != null) {
					firstSemester.add(findCourse(temp[j]));
				} else if(before && findCourse(temp[j]) != null) {
					secondSemester.add(findCourse(temp[j]));
				} // else if
				
				//sequenceRules.put(temp[j], temp[j + 1]);
			} // for j
		} // for i
		
		// LINEAR COURSES
		
		for(int i = 0; i < courses.size(); i++) {
			if(courses.get(i).getCourse().contains("-L")) {
				linearCourses.add(courses.get(i));
			} // if
		} // for
		
//		System.out.println("/n Linear Courses /n");
//		for(int i = 0; i < linearCourses.size(); i++) {
//			System.out.println(linearCourses.get(i).getCourse());
//		}
		
		
//		for(int i = 0; i < courses.size(); i++) {
//			System.out.println(courses.get(i).getCourse());
//		}
//		
//		System.out.println("semester one");
//		for(Courses course : firstSemester) {
//			System.out.println(course.getCourse());
//		}
//		
//		System.out.println("\nsemester two");
//		for(Courses course : secondSemester) {
//			//System.out.println(course.getCourse());
//		}


	} // initialize
	
	public static ArrayList<Courses> getFirstSemester() {
		return firstSemester;
	}

	public static ArrayList<Courses> getSecondSemester() {
		return secondSemester;
	}

	public static void setFirstSemester(ArrayList<Courses> firstSemester) {
		Rules.firstSemester = firstSemester;
	}

	public static void setSecondSemester(ArrayList<Courses> secondSemester) {
		Rules.secondSemester = secondSemester;
	}

	public static Courses findCourse(String c1) {
		for(int i = 0; i < courses.size(); i++) {
			if(courses.get(i).getCourse().contains(c1)) {
				return courses.get(i);
			} // if
		} // for
		
		return null;
	} // findCourse
	
} // Rules
