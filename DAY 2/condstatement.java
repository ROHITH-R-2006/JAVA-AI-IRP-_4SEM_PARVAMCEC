public class condstatement {
    public static void main(String[] args) 
    {
        int num = 10;
        if (num %6 == 0) 
        {
            System.out.println(num+ " is divisible by 6");
        } 
        else if (num % 2 == 0) 
        {
            System.out.println(num+" is divisible by 2");
        } 
        else if (num % 3 == 0) 
        {
            System.out.println(num+" is divisible by 3");
        } 
        else 
        {
            System.out.println(""+num+"is not divisible by 2 or 3");
        }
        int a=10;
        int b=20;
        int c=30;
        if(a>b){
            if(a>c){
            System.out.println("a is greatest");
        }else{
            System.out.println("c is greatest");
        }
        }else{
            if(b>c){
                System.out.println("b is greatest");
            }else{
                System.out.println("c is greatest");
            }
        }
    }
}