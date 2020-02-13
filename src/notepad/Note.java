package notepad;

public class Note {
	public static int SEQUENCE = 10; // IDs of notes will start from here

	private final int id;
	private final String description;

	public Note(String description) {
		this.description = description;
		this.id = ++SEQUENCE;
	}

	public int getId() {
		return id;
	}

	public String getDescription() {
		return description;
	}

	@Override
	public String toString() {
		return "[" + this.id + "] " + this.description;
	}
}
