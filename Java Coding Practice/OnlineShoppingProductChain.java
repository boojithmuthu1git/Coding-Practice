class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    double finalPrice() {
        return price; // Product contributes the base price.
    }
}

class ElectronicProduct extends Product {
    int warrantyMonths;
    String brand;

    ElectronicProduct(int id, String name, double price,
                      int warrantyMonths, String brand) {
        super(id, name, price);
        this.warrantyMonths = warrantyMonths;
        this.brand = brand;
    }

    @Override
    double finalPrice() {
        return super.finalPrice() * 1.18; // Adds 18% GST to base price.
    }
}

class Smartphone extends ElectronicProduct {
    int ram;
    int storage;
    int battery;
    double exchangeDiscount;

    Smartphone(int id, String name, double price, int warrantyMonths,
               String brand, int ram, int storage, int battery,
               double exchangeDiscount) {
        super(id, name, price, warrantyMonths, brand);
        this.ram = ram;
        this.storage = storage;
        this.battery = battery;
        this.exchangeDiscount = exchangeDiscount;
    }

    @Override
    double finalPrice() {
        return super.finalPrice() - exchangeDiscount;
        // Smartphone first receives the ElectronicProduct GST calculation,
        // then subtracts the flat exchange discount.
    }
}

public class OnlineShoppingProductChain {
    public static void main(String[] args) {
        Smartphone phone = new Smartphone(
            301, "Galaxy", 50000, 24, "Samsung",
            8, 256, 5000, 5000);

        System.out.println("Product: " + phone.name);
        System.out.println("Brand: " + phone.brand);
        System.out.println("RAM: " + phone.ram + " GB");
        System.out.println("Storage: " + phone.storage + " GB");
        System.out.println("Final Price: " + phone.finalPrice());
    }
}

/*
Product returns the base price.
ElectronicProduct overrides finalPrice() and adds 18% GST.
Smartphone calls the parent calculation and subtracts the exchange discount.
*/