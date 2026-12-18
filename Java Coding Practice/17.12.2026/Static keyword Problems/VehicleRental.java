public class VehicleRental {
    static int totalVehicles = 0;

    String registrationNumber;
    String vehicleType;

    VehicleRental(String registrationNumber, String vehicleType) {
        this.registrationNumber = registrationNumber;
        this.vehicleType = vehicleType;
        totalVehicles++;
    }

    void display() {
        System.out.println("Registration: " + registrationNumber
                + ", Type: " + vehicleType);
    }

    static boolean sameCategory(VehicleRental first, VehicleRental second) {
        return first.vehicleType.equalsIgnoreCase(second.vehicleType);
    }

    static void displayVehicleCount() {
        System.out.println("Total registered vehicles: " + totalVehicles);
    }

    public static void main(String[] args) {
        VehicleRental v1 = new VehicleRental("TN01AB1234", "Car");
        VehicleRental v2 = new VehicleRental("TN02CD5678", "Bike");
        VehicleRental v3 = new VehicleRental("TN03EF9012", "Car");

        v1.display();
        v2.display();
        v3.display();
        displayVehicleCount();

        System.out.println("v1 and v2 same category? " + sameCategory(v1, v2));
        System.out.println("v1 and v3 same category? " + sameCategory(v1, v3));
    }
}
