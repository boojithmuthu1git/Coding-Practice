public class ProductInventory {
    static double taxPercentage = 18.0;

    static {
        System.out.println("Inventory system loaded. Initial tax: " + taxPercentage + "%");
    }

    int productId;
    String name;
    double price;

    ProductInventory(int productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    double finalPrice() {
        return calculateFinalPrice(price);
    }

    static double calculateFinalPrice(double price) {
        return price + (price * taxPercentage / 100);
    }

    void display() {
        System.out.printf("ID: %d, Product: %s, Base price: Rs. %.2f, Final price: Rs. %.2f%n",
                productId, name, price, finalPrice());
    }

    public static void main(String[] args) {
        ProductInventory p1 = new ProductInventory(1, "Keyboard", 1000);
        ProductInventory p2 = new ProductInventory(2, "Mouse", 500);
        ProductInventory p3 = new ProductInventory(3, "Monitor", 8000);

        System.out.println("\\nPrices with initial tax:");
        p1.display();
        p2.display();
        p3.display();

        taxPercentage = 12.0;
        System.out.println("\\nPrices after tax revision to " + taxPercentage + "%:");
        p1.display();
        p2.display();
        p3.display();

        System.out.printf("Final price for Rs. 2000 without a product object: Rs. %.2f%n",
                calculateFinalPrice(2000));
    }
}
