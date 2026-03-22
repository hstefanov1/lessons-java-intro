public class ForWhile {
	public static void main(String[] args) {
		int arr[] = { 33, 1, 28, 95 };

		System.out.println("Using for:");
		for (int i = 0; i < arr.length; i++) {
			System.out.println("arr[" + i + "]=" + arr[i]);
		}

		System.out.println("Using while:");
		int pos = 0;
		while (pos < arr.length) {
			System.out.println("arr[" + pos + "]=" + arr[pos]);
			pos++;
		}
	}
}
