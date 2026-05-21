import java.util.Scanner;
public class discountcalci {
    public static void main(String[] args)
     {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the amount you have purchased:");
        double amount = sc.nextDouble();
        System.out.println("Are you a registered member? (true/false):");
        boolean isMember = sc.nextBoolean();
        if(isMember==true)
        {
            if(amount>5000)
            
            {
                    String discountType ="Diamond discount Plan";
                    double discount=0.35;
                    double totalAmount=amount-(amount*discount);
                    System.out.println("Purchase amount: " + amount+"\nDiscount:"+discount+"\nDiscount Type: "+discountType+"\nTotal Amount after Discount: " + totalAmount);
            }
            else if(amount>1000){
                    String discountType ="Gold discount Plan";
                    double discount=0.25;
                    double totalAmount=amount-(amount*discount);
                    System.out.println("Purchase amount: " + amount+"\nDiscount:"+discount+"\nDiscount Type: "+discountType+"\nTotal Amount after Discount: " + totalAmount);
            }
            else
            {
                    String discountType ="Silver discount Plan";
                    double discount=0.15;
                    double totalAmount=amount-(amount*discount);
                    System.out.println("Purchase amount: " + amount+"\nDiscount:"+discount+"\nDiscount Type: "+discountType+"\nTotal Amount after Discount: " + totalAmount);
            }
         }else{
            String discountType="Early bird discount plan";
            double discount=0.10;
            double totalAmount=amount-(amount*discount);
            System.out.println("Purchase amount: " + amount+"\nDiscount:"+discount+"\nDiscount Type: "+discountType+"\nTotal Amount after Discount: " + totalAmount);
        }
    }
}