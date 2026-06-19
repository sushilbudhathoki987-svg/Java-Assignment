class Product {
    String name;
    double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    void displayDetails() {
        System.out.println(name + " - $" + price);
    }
}

class Electronics extends Product {
    private int warrantyPeriod;

    Electronics(String name, double price, int warrantyPeriod) {
        super(name, price);
        this.warrantyPeriod = warrantyPeriod;
    }

    @Override
    void displayDetails() {
        System.out.println(name + " - $" + price + " | Warranty: " + warrantyPeriod + " months");
    }
}

class Clothing extends Product {
    private String size;
    private String material;

    Clothing(String name, double price, String size, String material) {
        super(name, price);
        this.size = size;
        this.material = material;
    }

    @Override
    void displayDetails() {
        System.out.println(name + " - $" + price + " | Size: " + size + " | Material: " + material);
    }
}

class Grocery extends Product {
    private String expiryDate;

    Grocery(String name, double price, String expiryDate) {
        super(name, price);
        this.expiryDate = expiryDate;
    }

    @Override
    void displayDetails() {
        System.out.println(name + " - $" + price + " | Expires: " + expiryDate);
    }
}

public class ProductCatalog {
    public static void main(String[] args) {
        Product[] products = {
            new Electronics("Wireless Headphones", 79.99, 12),
            new Clothing("Denim Jacket", 49.99, "M", "Cotton"),
            new Grocery("Whole Milk", 3.49, "2026-07-01")
        };

        for (Product product : products) {
            product.displayDetails();
        }
    }
}
