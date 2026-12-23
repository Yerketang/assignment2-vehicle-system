
public class Truck extends Vehicle {

    private double capacity; 
    private int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    @Override
    public void startEngine() {
        log("Truck engine started (capacity " + capacity + " t, " + numAxles + " axles).");
    }

    @Override
    public void stopEngine() {
        log("Truck engine stopped.");
    }
}
