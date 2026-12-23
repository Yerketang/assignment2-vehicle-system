
public class Motorcycle extends Vehicle {

    private boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void startEngine() {
        log("Motorcycle engine started" + (hasSidecar ? " (with sidecar)." : "."));
    }

    @Override
    public void stopEngine() {
        log("Motorcycle engine stopped.");
    }
}
