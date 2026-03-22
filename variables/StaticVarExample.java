public class StaticVarExample {
    public static String myClassVar = "class or static variable";

    public static void main(String args[]) {
        StaticVarExample obj = new StaticVarExample();
        StaticVarExample obj2 = new StaticVarExample();
        StaticVarExample obj3 = new StaticVarExample();

        // All instances will show "class or static variable"
        System.out.println(obj.myClassVar);
        System.out.println(obj2.myClassVar);
        System.out.println(obj3.myClassVar);

        // Altrar variavel
        obj2.myClassVar = "Changed Text";

        // All instances will show "Changed Text"
        System.out.println(obj.myClassVar);
        System.out.println(obj2.myClassVar);
        System.out.println(obj3.myClassVar);
    }
}


