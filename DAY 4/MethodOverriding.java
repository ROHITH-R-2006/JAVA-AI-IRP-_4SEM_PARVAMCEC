class TelePhone{
    void answerCall(){
        System.out.println("Answering the call from Telephone");
    }
   
    void rejectCall(){
        System.out.println("Rejected the call from Telephone");
    }
}


class SmartPhone extends TelePhone{
    void answerCall(){
        System.out.println("Answering the call from Smartphone");
    }
   
    void rejectCall(){
        super.rejectCall();
        System.out.println("Rejected the call from Smartphone");
    }
}


// Example 2
class Vehicle{
    String brand;
    Vehicle(String brand){
        this.brand = brand;
    }
    void start(){
        System.out.println("Turned on the " + brand + " Vehicle");
    }
    void drive(){
        System.out.println("Started Driving the " + brand + " Vehicle");
    }
    void stop(){
        System.out.println("Stopped the " + brand + " Vehicle");
    }
    void park(){
        System.out.println("Parked the " + brand + " Vehicle");
    }
}
class Car extends Vehicle{
    String model;
    Car(String brand, String model){
        super(brand);
        this.model = model;
    }
    @Override
    void start(){
        super.start();
        System.out.println("Turned on the " + model + " Car");
    }
    @Override
    void drive(){
        System.out.println("Started Driving the " + model + " Car");
    }
    @Override
    void stop(){
        System.out.println("Stopped the " + model + " Car");
    }  
    @Override
    void park(){
        System.out.println("Parked the " + model + " Car");
    }
}
public class MethodOverriding {
    public static void main(String[] args){
        SmartPhone s = new SmartPhone();
        s.answerCall();
        s.rejectCall();
        // Parent Object is referred to Child Class, so overrding the method
        TelePhone t = new SmartPhone();
        t.answerCall();
        Car car = new Car("Toyota", "Innova");
        car.start();
        car.drive();
        car.stop();
        car.park();
        Vehicle v = new Car("Tata", "Harrier");
        v.start();
        v.park();
    }  
}
