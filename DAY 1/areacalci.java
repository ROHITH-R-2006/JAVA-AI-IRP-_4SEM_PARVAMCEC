import java.util.Scanner;
public class areacalci{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter Length:");
        int length=sc.nextInt();
        System.out.println("Enter Breadth:");
        int breadth=sc.nextInt();
        System.out.println("Enter radius:");
        int radius=sc.nextInt();
        double areaofcircle=Math.PI*radius*radius;
        double areaofrectangle=length*breadth;
        double areaofsquare=length*length;
        double areaofcircle2=Math.PI*Math.pow(radius,2);
        double circumferenceofcircle=2*Math.PI*radius;
        System.out.println("Length:"+length);
        System.out.println("Breadth:"+breadth);
        System.out.println("Radius:"+radius);
        System.out.println("Area of Circle:"+areaofcircle);
        System.out.println("Area of rectangle:"+areaofrectangle);
        System.out.println("Area of square:"+areaofsquare);
        System.out.println("Circumference of Circle:"+circumferenceofcircle);
        System.out.println("Area of Circle2:"+areaofcircle2);

    }
}