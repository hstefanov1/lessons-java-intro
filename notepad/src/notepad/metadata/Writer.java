package notepad.metadata;

public class Writer {

	public void write(String... msgs) {
		if (msgs != null && msgs.length > 0) {
			for (int i = 0; i < msgs.length; i++) {
				System.out.println(msgs[i]);
			}
		}
	}
}
