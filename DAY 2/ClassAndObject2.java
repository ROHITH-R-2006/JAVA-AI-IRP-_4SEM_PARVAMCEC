class Car{
    // Data Members - Attributes
    // Member methods - Behavior
    String carBrand;
    String carModel;
    String carColor;
    int launchYear;
    double price;
    private String fuelType;
    // Constructor
    // It is having the same name as that of the class name
    // It is invoked or called automatically when the object is created
    // It doesn't return any values and it doesn't have any return type
    Car(String carBrand, String carModel, String carColor, int launchYear, double price){
        // this keyword
        // this.data_member = argument
        this.carBrand = carBrand;
        this.carModel = carModel;
        this.carColor = carColor;
        this.launchYear = launchYear;
        this.price = price;
    }
    // Setter method
    void setFuelInfo(String typeOfFuel){
        fuelType = typeOfFuel;
    }
    // Getter Method
    void showFuelType(){
        System.out.println("Fuel Info: " + fuelType);
    }
}
public class ClassAndObject2 {
    public static void main(String[] args){
         Car innova = new Car("Toyato", "Innova", "Black", 2015, 2099999.00);
        innova.setFuelInfo("Diesel");
        innova.showFuelType();
    }
}