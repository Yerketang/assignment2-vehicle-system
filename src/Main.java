public class Main {

    public static void main(String[] args) {


        Car car = new Car("Toyota", 2020, 4, "Petrol");
        Motorcycle moto = new Motorcycle("Yamaha", 2019, false);
        Truck truck = new Truck("Volvo", 2018, 12.5, 3);
        Car carNoDriver = new Car("BMW", 2022, 2, "Electric"); 


        Driver driver1 = new Driver("Ali", "KZ-1001");
        Driver driver2 = new Driver("Dana", "KZ-2002");

        car.setDriver(driver1);
        moto.setDriver(driver1);
        truck.setDriver(driver2);

        Vehicle[] vehicles = {car, moto, truck, carNoDriver};

        for (int i = 0; i < vehicles.length; i++) {
            System.out.println("--- Vehicle " + (i + 1) + " ---");
            vehicles[i].startEngine();
            vehicles[i].displayInfo();
            vehicles[i].stopEngine();

            vehicles[i].displayDriverInfo();
            System.out.println();
        }
    }
}
