public class ShoppingCart {
    static int totalProductsAcrossCarts = 0;

    String customerName;
    int productsInCart = 0;

    ShoppingCart(String customerName) {
        this.customerName = customerName;
    }

    void addProducts(int quantity) {
        if (quantity < 0) {
            System.out.println("Quantity cannot be negative.");
            return;
        }
        productsInCart += quantity;
        totalProductsAcrossCarts += quantity;
    }

    void displayCart() {
        System.out.println(customerName + "'s cart: " + productsInCart + " products");
    }

    static void displayOverallCount() {
        System.out.println("Products across all carts: " + totalProductsAcrossCarts);
    }

    public static void main(String[] args) {
        ShoppingCart c1 = new ShoppingCart("Asha");
        ShoppingCart c2 = new ShoppingCart("Kiran");
        ShoppingCart c3 = new ShoppingCart("Meena");

        c1.addProducts(3);
        c2.addProducts(5);
        c3.addProducts(2);

        c1.displayCart();
        c2.displayCart();
        c3.displayCart();
        displayOverallCount();
    }
}
