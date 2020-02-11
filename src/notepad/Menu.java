package notepad;

import java.util.ArrayList;
import java.util.List;

import notepad.metadata.Reader;
import notepad.metadata.Writer;
import notepad.utils.Utils;

public class Menu {
	// Options
	private final int ADD_NEW_NOTE = 1;
	private final int DELTE_NOTE = 2;
	private final int QUIT_APP = 9;

	// User interaction
	private Reader consoleReader = new Reader();
	private Writer consoleWriter = new Writer();

	// Application data
	private List<Note> listNotes = new ArrayList<>();

	public void show() {
		// Show menu
		int option;
		do {
			listAll();
			consoleWriter.write("");
			consoleWriter.write("-- Options --");
			consoleWriter.write(ADD_NEW_NOTE + ": Add new");
			consoleWriter.write(DELTE_NOTE + ": Delete");
			consoleWriter.write(QUIT_APP + ": Quit");
			consoleWriter.write("");
			option = consoleReader.readNumber("Option: ");
			consoleWriter.write("");

			// Execute option
			switch (option) {
			case ADD_NEW_NOTE:
				addNote();
				break;
			case DELTE_NOTE:
				deleteNote();
				break;
			default:
				break;
			}
		} while (option != QUIT_APP);

		consoleWriter.write("Notepad finished...");

	}

	private void listAll() {
		consoleWriter.write("*** NOTES ***");
		if (!listNotes.isEmpty()) {
			for (int i = 0; i < listNotes.size(); i++) {
				consoleWriter.write(listNotes.get(i).toString());
			}
		} else {
			consoleWriter.write("!! Empty !!");
		}

	}

	private void addNote() {
		consoleWriter.write("*** NEW NOTE ***");
		String description = this.consoleReader.readString("Description:");
		Note note = new Note(description);
		listNotes.add(note);
	}

	private void deleteNote() {
		consoleWriter.write("*** DELETE NOTE ***");

		// If there are no notes, then quit
		if (listNotes.isEmpty()) {
			consoleWriter.write("There is nothing to delete!");
			consoleReader.pressAnyKeyToContinue();
			return;
		}

		// Deleting a note
		int id = consoleReader.readNumber("Note ID: ");
		if (Utils.containsId(listNotes, id)) {
			for (int i = 0; i < listNotes.size(); i++) {
				Note note = listNotes.get(i);
				if (note.getId() == id) {
					listNotes.remove(i);
					break;
				}
			}
		} else {
			consoleWriter.write("");
			consoleWriter.write("!! Note does not exist !!");
			consoleReader.pressAnyKeyToContinue();
		}
	}

}
