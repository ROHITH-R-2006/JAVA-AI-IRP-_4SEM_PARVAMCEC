import java.util.Scanner;
public class agecalci{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter Current Year:");
        int currentyear=sc.nextInt();
        System.out.println("Enter Birth Year:");
        int birthyear=sc.nextInt();
        int age=currentyear-birthyear;
        System.out.println("Birth Year:"+birthyear);
        System.out.println("Age:"+age+"(in years)");
        int ageinmonths=age*12;
        int ageindays=age*365;
        int ageinweeks=age*52;
        System.out.println("Age in months:"+ageinmonths+"(in months)");
        System.out.println("Age in days:"+ageindays+"(in days)");
        System.out.println("Age in weeks:"+ageinweeks+"(in weeks)");
    }
}