package notepad.utils;

import java.util.List;

import notepad.Note;

public class Utils {

	public static boolean containsId(List<Note> notes, int id) {
		boolean result = false;
		if (notes != null && notes.size() > 0) {
			for (int i = 0; i < notes.size(); i++) {
				if (id == notes.get(i).getId()) {
					result = true;
					break;
				}
			}
		}
		return result;
	}
}
