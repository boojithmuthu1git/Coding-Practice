class Vehicle {
    String registrationNumber;
    String brand;
    double rentPerDay;

    Vehicle() {
        this("Not Assigned", "Not Assigned", 0);
    }

    Vehicle(String registrationNumber, String brand, double rentPerDay) {
        System.out.println("Vehicle constructor called.");
        this.registrationNumber = registrationNumber;
        this.brand = brand;
        this.rentPerDay = rentPerDay;
    }

    Vehicle(Vehicle other) {
        this(other.registrationNumber, other.brand, other.rentPerDay);
    }
}

class Car extends Vehicle {
    int seats;
    boolean hasAC;

    Car() {
        super();
        System.out.println("Car constructor called.");
    }

    Car(String registrationNumber, String brand, double rentPerDay,
        int seats, boolean hasAC) {
        super(registrationNumber, brand, rentPerDay);
        System.out.println("Car constructor called.");
        this.seats = seats;
        this.hasAC = hasAC;
    }

    Car(Car other) {
        super(other);
        System.out.println("Car copy constructor called.");
        this.seats = other.seats;
        this.hasAC = other.hasAC;
    }

    double calculateRent(int days) {
        double total = rentPerDay * days;
        if (hasAC) {
            total += total * 0.10;
        }
        return total;
    }

    void display(int days) {
        System.out.println("Registration: " + registrationNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Rent per day: " + rentPerDay);
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + hasAC);
        System.out.println("Rent for " + days + " days: " + calculateRent(days));
    }
}

public class VehicleRental {
    public static void main(String[] args) {
        System.out.println("FULLY SPECIFIED CAR");
        Car car1 = new Car("TN38AB1234", "Honda", 1500, 5, true);

        System.out.println("\\nPLACEHOLDER CAR");
        Car car2 = new Car();

        System.out.println("\\nCLONED CAR FOR ANOTHER BRANCH");
        Car car3 = new Car(car1);

        System.out.println("\\nRENT DETAILS");
        car1.display(3);
        car3.display(2);
    }
}

/*
When a Car is created, the Vehicle constructor runs first because Java
automatically calls the superclass constructor using super() before the
subclass constructor body. This initializes inherited fields first.
*/