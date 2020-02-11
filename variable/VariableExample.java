public class VariableExample {

    public void myMethod() {
        // local variable
        String myVar = "Inside of method";
        System.out.println(myVar);
    }

    public static void main(String[] args) {
        VariableExample obj = new VariableExample();
        System.out.println("Method call");
        obj.myMethod();
    }
}


