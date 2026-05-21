class Calculate{
    int findSum(int a,int b){
        int sum=a+b;
        return sum;
    }
    int findSum(int a,int b,int c){
        int sum=a+b+c;
        return sum;
    }
     float findSum(float a,float  b,float c){
        float sum=a+b+c;
        return sum;
    }
     String findSum(String a,String b){
        return a + " + "+ b + " = " + (a + b);
     }
}
class Print{
    void printit(int num){
        System.out.println("Number: " + num);
    }
    void printit(float decimalNum){
        System.out.println("Number: " + decimalNum);
    }
    void printit(double decimalnum){
        System.out.println("Number: " + decimalnum);
    }
    void printit(String message){
        System.out.println("Message: " + message);
    }
    void printit(int numberOfpages,int numberOfCopies){
        System.out.println("Number of pages: " + numberOfpages);
        System.out.println("Number of copies: " + numberOfCopies);
    }
}
public class Calculator{
    public static void main(String[] args) {
        Calculate cal=new Calculate();
        int sumof=cal.findSum(20,30);
        int sumof3=cal.findSum(20,30,40);
        float sumofdec=cal.findSum(20.5f,30.5f,40.5f);
        String combinedword=cal.findSum("Rohith"," R");
        System.out.println("Sum of two integers: " + sumof);
        System.out.println("Sum of three integers: " + sumof3);
        System.out.println("Sum of three floats: " + sumofdec);
        System.out.println("Combined word: " + combinedword);
        Print p = new Print();
        p.printit(108);
        p.printit(3.142f);
        p.printit("We are implementing Method Overloading!");
        p.printit(2,25);
    }
}