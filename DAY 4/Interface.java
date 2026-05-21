interface Switchable {
    void turnOn();
    void turnOff();
}


interface Dimmable {
    void setDimLevel(int percent);
}


class SmartLight implements Switchable, Dimmable{
    String location;
    boolean isOn = false;
    int dimLevel = 100;


    SmartLight(String location) {
        this.location = location;
    }


    @Override
    public void turnOn(){
        isOn = true;
        System.out.println(location + " light turned ON");
    }


    @Override
    public void turnOff(){
        isOn = false;
        System.out.println(location + " light turned OFF");
    }


    @Override
    public void setDimLevel(int percent){
        if(percent >=0 && percent <= 100){
            dimLevel = percent;
            System.out.println(location + " light dimmed to " + percent + "%");
        } else {
            System.out.println("Invalid dim level! Use 0-100.");
        }
    }
}


class SmartFan implements Switchable {
    String location;


    SmartFan(String location) {
        this.location = location;
    }


    @Override
    public void turnOn(){
        System.out.println(location + " fan turned ON");
    }
   
    @Override
    public void turnOff(){
        System.out.println(location + " fan turned OFF");
    }
}


public class Interface {
    public static void main(String[] args){
        SmartLight bedroomLight = new SmartLight("Bedroom");
        SmartFan livingFan = new SmartFan("Living Room");

 
        bedroomLight.turnOn();
        bedroomLight.setDimLevel(60);
        livingFan.turnOn();
        bedroomLight.turnOff();
        livingFan.turnOff();
    }
}


