public class IfElseIf {
	public static void main(String[] args) {
		int num1 = 2020;

		if (num1 < 10) {
			System.out.println("Number with 1 digit");
		} else if (num1 < 100) {
			System.out.println("Number with 2 digits");
		} else if (num1 < 1000) {
			System.out.println("Number with 3 digits");
		} else if (num1 < 10000) {
			System.out.println("Number with 4 digits");
		} else {
			System.out.println("Number with more that 4 digits");
		}
	}
}