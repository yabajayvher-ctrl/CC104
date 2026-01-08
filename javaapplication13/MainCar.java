
package javaapplication13;


public class MainCar {
    public static void main(String[] args) {

        // Create cars (auto id)
        Car c1 = new Car("Toyota", "Corolla", 2018, 45230.5);
        Car c2 = new Car("Tesla", "Model 3", 2022, 12500.0);

        // Create with explicit id
        Car c3 = new Car(3, "Ford", "F-150", 2015, 98000.0);

        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);

        // Demonstrate controlled modification of mileage
        c1.drive(120.7);   // increases mileage
        c2.drive(3000);    // long drive triggers service requirement

        System.out.println("After driving:");
        System.out.println(c1);
        System.out.println(c2);

        // Check service state and perform service
        System.out.println("\nService checks");
        System.out.println("c2 needs service? " + c2.needsService());
        System.out.println();

        if (c2.needsService()) {
            System.out.println("Performing service on c2...");
            c2.performService();
        }

        System.out.println("After service:");
        System.out.println(c2);

        // Demonstrate setter/getter for company/model/year
        c1.setModelName("Corolla SE");
        c1.setYear(2019);
        System.out.println("Updated c1: " + c1);

        // Show car counter
        System.out.println("\nTotal cars created: " + Car.getCarCount());

        // mileage has no public setter
        System.out.println("\nFormatted mileage of car " + c3.getCarId() + ": " + c3.getMileage());

     
    }
}