
package app;

import contracts.Serviceable;
import devices.Printer;
import vehicles.Vehicle;
import vehicles.Truck;
import vehicles.Car;
import vehicles.Motorcycle;

public class Main {

    public static void printDetails(Vehicle vehicle) {
        vehicle.displayInfo();
    }

    public static void printAction(Vehicle vehicle) {
        vehicle.moveForward();
        vehicle.moveBackward();
        vehicle.moveLeft();
        vehicle.moveRight();
    }

    public static void performService(Serviceable item) {
        item.service();
    }

    public static void main(String[] args) {

        Vehicle vehicle1 = new Truck("Nissan", "Navarra", 1995, 4);
        Vehicle vehicle2 = new Car("Honda", "Civic", 2006, 4);
        Vehicle vehicle3 = new Truck("Ford", "Ranger", 2018, 4);

        Vehicle vehicle = new Car("Toyota", "Vios", 2026, 4);
        vehicle.displayInfo();
        printAction(vehicle);
        System.out.println();

        System.out.println("Vehicle 1:");
        vehicle1.displayInfo();
        System.out.println("Age: " + vehicle1.calculateAge());
        System.out.println("Vintage: " + vehicle1.isVintage());
        printAction(vehicle1);

        vehicle = new Motorcycle("Honda", "XRM", 2015, "Manual");
        vehicle.displayInfo();
        printAction(vehicle);
        System.out.println();

        System.out.println("Vehicle 2:");
        vehicle2.displayInfo();
        System.out.println("Age: " + vehicle2.calculateAge());
        System.out.println("Vintage: " + vehicle2.isVintage());
        printAction(vehicle2);

        System.out.println("=== Method Parameter ===");

        Car car = new Car("Tesla", "Roadster", 2026, 4);
        Motorcycle motor = new Motorcycle("NMAX", "V3", 2026, "Matic");
        Truck truck = new Truck("Hino", "500", 2024, 8);

        printDetails(car);
        printAction(car);
        System.out.println();

        System.out.println("Vehicle 3:");
        vehicle3.displayInfo();
        System.out.println("Age: " + vehicle3.calculateAge());
        System.out.println("Vintage: " + vehicle3.isVintage());
        printAction(vehicle3);

        printDetails(motor);
        printAction(motor);
        System.out.println();

        System.out.println("=== Polymorphic Array ===");

        Vehicle[] vehicles = { car, motor, truck };

        for (Vehicle currentVehicle : vehicles) {
            printDetails(currentVehicle);
            printAction(currentVehicle);
            System.out.println();
        }

        System.out.println("=== Interface ===");

        Printer printer = new Printer();

        Serviceable[] serviceItems = { car, motor, truck, printer };

        for (Serviceable item : serviceItems) {
            performService(item);
        }
    }
}
