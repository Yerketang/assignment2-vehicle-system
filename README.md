# assignment2-vehicle-system
## A. Project Overview

The Vehicle Management System is a Java program made in IntelliJ IDEA. It demonstrates the main ideas of Object-Oriented Programming: inheritance, abstraction, composition and aggregation.

The program models different types of vehicles (cars, motorcycles and trucks) and their drivers. All vehicles are stored in one array of type `Vehicle`. A loop starts the engine, displays the information and stops the engine of each vehicle, and then shows the driver information.

**Inheritance:** `Car`, `Motorcycle` and `Truck` extend the abstract class `Vehicle`, so they reuse its fields and methods.

**Abstraction:** `Vehicle` is an abstract class. It has abstract methods (`startEngine`, `stopEngine`) that every subclass must implement, and concrete methods (`displayInfo`, `displayDriverInfo`) that all subclasses inherit.

**Composition and aggregation:** every `Vehicle` has a `Driver` field (has-a relationship). One `Driver` object can be assigned to several vehicles (aggregation). In the program, Ali drives both the car and the motorcycle. The driver is created outside Vehicle and can be shared, so technically this is aggregation. The assignment calls it composition in the sense that a vehicle "has a" driver.
## B. Class Hierarchy

```
          Vehicle (abstract)
         /       |        \
      Car   Motorcycle   Truck

   Vehicle ---has-a---> Driver
```

### Superclass: `Vehicle`
- Fields: `brand`, `year` (protected), `driver` (private).
- Constructor: `Vehicle(String brand, int year)`.
- Abstract methods: `startEngine()`, `stopEngine()`.
- Concrete methods: `displayInfo()`, `setDriver()`, `getDriver()`, `displayDriverInfo()`, `log()`.

### Subclasses
| Class | Additional fields | Constructor |
|---|---|---|
| `Car` | `doors`, `fuelType` | calls `super(brand, year)` |
| `Motorcycle` | `hasSidecar` | calls `super(brand, year)` |
| `Truck` | `capacity`, `numAxles` | calls `super(brand, year)` |

All three subclasses are in direct inheritance with `Vehicle`.

### Overridden methods
`Car`, `Motorcycle` and `Truck` override `startEngine()` and `stopEngine()`. Each class prints its own message. For example, the car prints its fuel type and number of doors, and the truck prints its capacity and axles. In `Main`, the call `vehicles[i].startEngine()` runs the version that belongs to the real object (polymorphism).

### Access modifiers used
- `private`: the field `driver` in `Vehicle`, and the additional fields in the subclasses. They are used only inside their own class.
- `protected`: `brand` and `year` in `Vehicle`, so subclasses can access them.
- default (no modifier): the method `log()` in `Vehicle`. It can be used only by classes in the same package.
- `public`: classes, constructors and methods that other classes need.

### Safe handling of null
The method `displayDriverInfo()` checks `if (driver == null)` and prints "No driver assigned" instead of crashing. The fourth vehicle in `Main` has no driver to test this.

## C. Instructions to Compile and Run
 ### Option 1: IntelliJ IDEA
The project was created and run in IntelliJ IDEA.

1. Open IntelliJ IDEA and choose **File → Open**, then select the `assignment2-vehicle-system` folder.
2. Open **File → Project Structure → Project** and make sure a JDK is selected in the **SDK** field.
3. In **Project Structure → Modules**, make sure the `src` folder is marked as **Sources**.
4. Open `src/Main.java`.
5. Click the green **Run** triangle next to the `main` method and choose **Run 'Main.main()'**.
6. The program output appears in the **Run** window at the bottom.

### Option 2: from the terminal

Make sure a JDK is installed. Open a terminal in the `src` folder and run:

```
javac *.java
java Main

```
## D. Screenshots

Program output in the IntelliJ IDEA **Run** window:

![Program output](docs/screenshots/output.png)




## E. Reflection

Inheritance made the design much simpler. The fields `brand` and `year`, the constructor and the methods `displayInfo()` and `displayDriverInfo()` are written only once in `Vehicle`, and `Car`, `Motorcycle` and `Truck` reuse them. Because all vehicles have the same superclass, I could keep different types in one `Vehicle` array and process them with one loop. If I need a new type of vehicle, I only need a new subclass.

Method overriding helped customize behavior. Every vehicle must start and stop its engine, but each type does it in its own way, so `startEngine()` and `stopEngine()` are abstract in `Vehicle` and implemented in each subclass. The main challenge with access modifiers was choosing the right level. `protected` lets subclasses use `brand` and `year` directly, but it also opens them to the whole package, so I kept the `driver` field private. The default modifier on `log()` was confusing at first, because it works only inside the same package. While running the project in IntelliJ, I also had to set up the JDK and mark the `src` folder as Sources before the program could run.


