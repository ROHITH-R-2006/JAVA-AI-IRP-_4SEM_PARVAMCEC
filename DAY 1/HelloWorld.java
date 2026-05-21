public class HelloWorld
{
    public static void main(String[] args)
    {
        System.out.println("hi!! bonjour!! hola!!");
        int age=2;
        String name="ROHITH";
        char s='d';
        boolean isstud=false;
        String company="parvaM";
        System.out.println("Name: " + name + ", Age: " + age + ", Symbol: " + s);
        System.out.print("Company: " + company);
        System.out.println(",Is Student: " + isstud);
        System.out.println("\nOperators in JAVA");
        int a=10;
        int b=5;
        System.out.println("\n1. Arithmetic Operators");
        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("\n2. Relational Operators");
        System.out.println("a > b: " + (a > b));
        System.out.println("a < b: " + (a < b));
        System.out.println("a == b: " + (a == b));
        System.out.println("a != b: " + (a != b));
        System.out.println("\n3. Unary Operators");
        System.out.println("++a: " + (++a));
        System.out.println("a++: " + (a++));
        System.out.println("--a: " + (--a));
        System.out.println("a--: " + (a--)); 
        System.out.println("\n4. Ternary Operators");
        int c = (a > b) ? a : b;
        System.out.println("Max of a and b: " + c);
        System.out.println("\nType Casting in JAVA");
        int x = 100;
        float f = 88.5f;
        double y = x; // Implicit casting
        char lt='A';
        int ascval=lt;
        float ascvalflt=(float)ascval;
        System.out.println("ASCII Value of " + lt + ": " + ascval);
        System.out.println("Implicit Casting: " + y);
        System.out.println("ASCII Value as Float: " + ascvalflt);
        int z = (int) f; // Explicit casting
        System.out.println("Explicit Casting: " + z);
    }

}