package vehicle;

public class Truck extends Vehicle {
    public Truck(String licenseNumber) {
        // Hey parent, you take care of your stuff first.
        // After that, the child (Truck) can handle its own unique logic.
        super(VehicleSize.LARGE, licenseNumber); // call the parent class’s constructor
    }

    public void move() {
        System.out.println("Truck with license number " + getLicenseNumber() + " is moving.");
    }

}
