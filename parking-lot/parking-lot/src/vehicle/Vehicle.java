package vehicle;

// An abstract class = promise without details.
// “You can’t create me directly, but my children will complete me.”
public abstract class Vehicle {
    private final VehicleSize vehicleSize; //final make the vehicle size immutable
    private final String licenseNumber; //final make the license number immutable

    public Vehicle(VehicleSize vehicleSize, String licenseNumber) {
        this.vehicleSize = vehicleSize;
        this.licenseNumber = licenseNumber;
    }

    public String getLicenseNumber() { return licenseNumber; }
    public VehicleSize getVehicleSize() { return vehicleSize; }
    public abstract void move();

}
