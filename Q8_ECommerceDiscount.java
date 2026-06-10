// Q8: E-Commerce Discount System - Product, Electronics, Clothing, Grocery

class Product {
    private String productId;
    private String name;
    private double originalPrice;

    public Product(String productId, String name, double originalPrice) {
        this.productId = productId;
        this.name = name;
        this.originalPrice = originalPrice;
    }

    public String getProductId() { return productId; }
    public String getName() { return name; }
    public double getOriginalPrice() { return originalPrice; }

    public double applyDiscount() {
        return originalPrice; // no discount by default
    }

    public void displayProductDetails() {
        System.out.println("Product ID    : " + productId);
        System.out.println("Name          : " + name);
        System.out.printf("Original Price: Rs.%.2f%n", originalPrice);
        System.out.printf("Final Price   : Rs.%.2f%n", applyDiscount());
    }
}

class Electronics extends Product {
    private String brand;
    private int warrantyYears;

    public Electronics(String productId, String name, double originalPrice, String brand, int warrantyYears) {
        super(productId, name, originalPrice);
        this.brand = brand;
        this.warrantyYears = warrantyYears;
    }

    @Override
    public double applyDiscount() {
        return getOriginalPrice() * 0.90; // 10% discount on electronics
    }

    @Override
    public void displayProductDetails() {
        System.out.println("--- Electronics ---");
        super.displayProductDetails();
        System.out.println("Brand         : " + brand + " | Warranty: " + warrantyYears + " year(s)");
        System.out.println("Discount      : 10%");
    }
}

class Clothing extends Product {
    private String size;
    private String brand;
    private boolean isSeasonalSale;

    public Clothing(String productId, String name, double originalPrice,
                    String size, String brand, boolean isSeasonalSale) {
        super(productId, name, originalPrice);
        this.size = size;
        this.brand = brand;
        this.isSeasonalSale = isSeasonalSale;
    }

    @Override
    public double applyDiscount() {
        double discount = isSeasonalSale ? 0.40 : 0.20; // 40% seasonal, 20% regular
        return getOriginalPrice() * (1 - discount);
    }

    @Override
    public void displayProductDetails() {
        System.out.println("--- Clothing ---");
        super.displayProductDetails();
        System.out.println("Size          : " + size + " | Brand: " + brand);
        System.out.println("Discount      : " + (isSeasonalSale ? "40% (Seasonal Sale)" : "20% (Regular)"));
    }
}

class Grocery extends Product {
    private String expiryDate;
    private boolean isOrganic;

    public Grocery(String productId, String name, double originalPrice,
                   String expiryDate, boolean isOrganic) {
        super(productId, name, originalPrice);
        this.expiryDate = expiryDate;
        this.isOrganic = isOrganic;
    }

    @Override
    public double applyDiscount() {
        return isOrganic ? getOriginalPrice() * 0.95 : getOriginalPrice() * 0.98; // 5% or 2%
    }

    @Override
    public void displayProductDetails() {
        System.out.println("--- Grocery ---");
        super.displayProductDetails();
        System.out.println("Expiry Date   : " + expiryDate);
        System.out.println("Organic       : " + isOrganic + " | Discount: " + (isOrganic ? "5%" : "2%"));
    }
}

public class Q8_ECommerceDiscount {
    public static void main(String[] args) {
        Product[] products = {
            new Electronics("E001", "Samsung Galaxy S24", 89999, "Samsung", 2),
            new Clothing("C001", "Levi's Jeans", 3500, "32", "Levi's", true),
            new Grocery("G001", "Organic Basmati Rice 5kg", 650, "2025-12-31", true)
        };

        for (Product product : products) {
            product.displayProductDetails();
            System.out.println();
        }
    }
}
