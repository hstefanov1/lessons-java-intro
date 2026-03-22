public class RepeatWordV2 {

	public static void main(String[] args) {
		if (args.length != 2) {
			System.out.println("The program only accepts 2 arguments");
			return;
		}

		String arg1 = args[0];
		String arg2 = args[1];

		int rep = parseInt(arg1);
		if (rep == 0 || rep < 0) {
			System.out.println("The first argument should be an integer and positive number");
			return;
		}

		for (int i = 1; i <= rep; i++) {
			if (i > 20) {
				break;
			}
			System.out.println(i + ": " + arg2);
		}

		if (rep > 20) {
			System.out.println("The program only allows 20 repeats	");
		}

	}

	private static int parseInt(String a) {
		try {
			return Integer.parseInt(a);
		} catch (Exception e) {
			return 0;
		}
	}

}