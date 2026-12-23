# assignment2-vehicle-system
## A. Project Overview

The Vehicle Management System is a Java program made in IntelliJ IDEA. It demonstrates the main ideas of Object-Oriented Programming: inheritance, abstraction, composition and aggregation.

The program models different types of vehicles (cars, motorcycles and trucks) and their drivers. All vehicles are stored in one array of type `Vehicle`. A loop starts the engine, displays the information and stops the engine of each vehicle, and then shows the driver information.

**Inheritance:** `Car`, `Motorcycle` and `Truck` extend the abstract class `Vehicle`, so they reuse its fields and methods.

**Abstraction:** `Vehicle` is an abstract class. It has abstract methods (`startEngine`, `stopEngine`) that every subclass must implement, and concrete methods (`displayInfo`, `displayDriverInfo`) that all subclasses inherit.

**Composition and aggregation:** every `Vehicle` has a `Driver` field (has-a relationship). One `Driver` object can be assigned to several vehicles (aggregation). In the program, Ali drives both the car and the motorcycle.
