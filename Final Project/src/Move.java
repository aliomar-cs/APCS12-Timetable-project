import java.util.ArrayList;

public class Move {
	
	private int from;
	private int to;
	private int index;
	
	public Move(int f, int t, int i) {
		from = f;
		to = t;
		index = i;
	}
	
	public boolean equals(Move other) {
		return from == other.getFrom() && to == other.getTo() && index == other.getIndex();
	}
	
	
	public int getFrom() {
		return from;
	}
	
	public int getTo() {
		return to;
	}
	
	public int getIndex() {
		return index;
	}
	
	public Section getFromSection(ArrayList<Section>[] table) {
		return table[from].get(index);
	}
	
}
