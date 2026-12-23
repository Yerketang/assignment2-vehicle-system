
public abstract class Vehicle {

    protected String brand;
    protected int year;

    private Driver driver;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Brand: " + brand + ", Year: " + year);
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public Driver getDriver() {
        return driver;
    }

    public void displayDriverInfo() {
        if (driver == null) {
            System.out.println("No driver assigned to " + brand);
        } else {
            driver.displayDriverInfo();
        }
    }

    void log(String message) {
        System.out.println("[" + brand + "] " + message);
    }
}
