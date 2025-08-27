package vehicle;

public class Car extends Vehicle{
    public Car(String licenseNumber) {
        // Hey parent, you take care of your stuff first.
        // After that, the child (Car) can handle its own unique logic.
        super(VehicleSize.MEDIUM, licenseNumber); // call the parent class’s constructor
    }

    public void move() {
        System.out.println("Car with license number " + getLicenseNumber() + " is moving.");
    }
    
}
