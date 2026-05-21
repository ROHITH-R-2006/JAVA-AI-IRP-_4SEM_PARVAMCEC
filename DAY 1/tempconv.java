import java.util.Scanner;
public class tempconv{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter Temperature in Celsius:");
        float tempincelsius=sc.nextFloat();
        float faren=90.23f;
        float tocelcius=(faren-32)*5/9;
        double tokelvfromfaren=(((faren-32)/1.8)+273.15);
        double tempinfahrenheit=(tempincelsius*9/5)+32;
        double tempinkelvin=tempincelsius+273.15;
        System.out.println("Temperature in Celsius:"+tempincelsius+"°C");
        System.out.println("Temperature in Fahrenheit:"+tempinfahrenheit+"°F");
        System.out.println("Temperature in Kelvin:"+tempinkelvin+"K");
        System.out.println("Temperature from farenheit to Celsius:"+tocelcius+"°C");
        System.out.println("Temperature from farenheit to Kelvin:"+tokelvfromfaren+"K");
    }
}   