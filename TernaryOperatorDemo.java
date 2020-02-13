public class TernaryOperatorDemo {

   public static void main(String args[]) {
        int num1, num2;
        num1 = 50;
        
		num2 = (num1 == 10) ? 100 : 200;
		System.out.println( "num2: " + num2);
		
		num2 = (num1 == 50) ? 100 : 200;
		System.out.println( "num2: " + num2);
		
		//
		// Result 
		//  num2: 200
		//  num2: 100
		//
   }
}

