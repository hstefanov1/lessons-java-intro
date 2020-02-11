package notepad.metadata;

import java.util.Scanner;

public class Reader {
	private final Scanner scanner = new Scanner(System.in);

	public int readNumber(String msg) {
		System.out.print(msg + " ");
		Integer num;
		do {
			try {
				num = scanner.nextInt();
			} catch (Exception e) {
				scanner.next();
				num = null;
			}
		} while (num == null);

		return num;
	}

	public String readString(String msg) {
		System.out.print(msg + " ");
		String str;
		do {
			try {
				str = scanner.nextLine();
			} catch (Exception e) {
				scanner.next();
				str = null;
			}
		} while (str == null || "".equals(str));

		return str;

	}

	public void pressAnyKeyToContinue() {
		System.out.println("\nPress Enter key to continue...");
		try {
			System.in.read();
		} catch (Exception e) {
		}
	}
}
