import java.util.Scanner;
public class scannermethod {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter your first name:");
        String fname = sc.next();
       
        System.out.println("Enter your last name:");
        String lname = sc.next();
        sc.nextLine(); // Consume the newline character left by next()
       
        System.out.println("Enter your college name:");
        String collegeName = sc.nextLine();
       
        System.out.println("Enter your section:");
        String section=sc.next();
        
        System.out.println("Enter your branch:");
        String branch=sc.next();
       
        System.out.println("Enter your CGPA:");
        float CGPA=sc.nextFloat();
       
        System.out.print("Your details are as follows:\n");
        System.out.println("Name:" + fname + " " + lname);
        System.out.println("College Name                                                                                                                                                                                                                                                            :" + collegeName);
        System.out.println("Section:" + section);
        System.out.println("Branch:" + branch);
        System.out.println("CGPA:" + CGPA);

         

    }
}