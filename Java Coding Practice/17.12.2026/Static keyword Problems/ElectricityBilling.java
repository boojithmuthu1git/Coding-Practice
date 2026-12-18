public class ElectricityBilling {
    static double pricePerUnit = 5.50;

    int consumerNumber;
    double unitsConsumed;

    ElectricityBilling(int consumerNumber, double unitsConsumed) {
        this.consumerNumber = consumerNumber;
        this.unitsConsumed = unitsConsumed;
    }

    double calculateBill() {
        return calculateBillFor(unitsConsumed);
    }

    static double calculateBillFor(double units) {
        return units * pricePerUnit;
    }

    void displayBill() {
        System.out.printf("Consumer: %d, Units: %.2f, Bill: Rs. %.2f%n",
                consumerNumber, unitsConsumed, calculateBill());
    }

    public static void main(String[] args) {
        ElectricityBilling c1 = new ElectricityBilling(201, 120);
        ElectricityBilling c2 = new ElectricityBilling(202, 250);

        System.out.printf("Initial rate: Rs. %.2f per unit%n", pricePerUnit);
        c1.displayBill();
        c2.displayBill();

        pricePerUnit = 6.25;
        System.out.printf("\\nRevised rate: Rs. %.2f per unit%n", pricePerUnit);
        c1.displayBill();
        c2.displayBill();

        System.out.printf("Bill for 80 units without a consumer object: Rs. %.2f%n",
                calculateBillFor(80));
    }
}
