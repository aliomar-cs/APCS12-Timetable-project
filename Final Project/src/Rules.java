import java.io.*;
import java.util.*;

public class Rules {
	private static HashMap<String, String> blockRules = new HashMap<String, String>();
	private static HashMap<String, String> sequenceRules = new HashMap<String, String>();;

	public Rules() throws IOException {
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
				} // if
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
			String[] temp = rules.get(i).split(" ");
			for (int j = 0; j <= temp.length - 2; j++) {
				sequenceRules.put(temp[j], temp[j + 1]);
			} // for j
		} // for i

	} // initialize

} // Rules
