
public class Car extends Vehicle {

    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year); 
        this.doors = doors;
        this.fuelType = fuelType;
    }

    @Override
    public void startEngine() {
        log("Car engine started (" + fuelType + ", " + doors + " doors).");
    }

    @Override
    public void stopEngine() {
        log("Car engine stopped.");
    }
}
