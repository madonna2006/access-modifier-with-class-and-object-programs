// Q2: Food Delivery Application - FoodItem, Pizza, Burger, Dessert

class FoodItem {
    private String name;
    private double basePrice;
    private String category;

    public FoodItem(String name, double basePrice, String category) {
        this.name = name;
        this.basePrice = basePrice;
        this.category = category;
    }

    public String getName() { return name; }
    public double getBasePrice() { return basePrice; }
    public String getCategory() { return category; }

    public double calculateBill(int quantity) {
        return basePrice * quantity;
    }

    public void displayItem() {
        System.out.println("Item: " + name + " | Category: " + category + " | Price: Rs." + basePrice);
    }
}

class Pizza extends FoodItem {
    private String size;
    private String crustType;

    public Pizza(String name, double basePrice, String size, String crustType) {
        super(name, basePrice, "Pizza");
        this.size = size;
        this.crustType = crustType;
    }

    @Override
    public double calculateBill(int quantity) {
        double sizeMultiplier = size.equals("Large") ? 1.5 : size.equals("Medium") ? 1.2 : 1.0;
        return getBasePrice() * sizeMultiplier * quantity;
    }

    @Override
    public void displayItem() {
        super.displayItem();
        System.out.println("Size: " + size + " | Crust: " + crustType);
    }
}

class Burger extends FoodItem {
    private boolean isVeg;
    private boolean extraCheese;

    public Burger(String name, double basePrice, boolean isVeg, boolean extraCheese) {
        super(name, basePrice, "Burger");
        this.isVeg = isVeg;
        this.extraCheese = extraCheese;
    }

    @Override
    public double calculateBill(int quantity) {
        double price = getBasePrice();
        if (extraCheese) price += 30;
        return price * quantity;
    }

    @Override
    public void displayItem() {
        super.displayItem();
        System.out.println("Type: " + (isVeg ? "Veg" : "Non-Veg") + " | Extra Cheese: " + extraCheese);
    }
}

class Dessert extends FoodItem {
    private String servingType;

    public Dessert(String name, double basePrice, String servingType) {
        super(name, basePrice, "Dessert");
        this.servingType = servingType;
    }

    @Override
    public double calculateBill(int quantity) {
        return getBasePrice() * quantity * 0.9; // 10% discount on desserts
    }

    @Override
    public void displayItem() {
        super.displayItem();
        System.out.println("Serving: " + servingType + " | Discount: 10%");
    }
}

public class Q2_FoodDelivery {
    public static void main(String[] args) {
        FoodItem[] items = {
            new Pizza("Margherita", 300, "Large", "Thin Crust"),
            new Burger("Crispy Veg", 150, true, true),
            new Dessert("Chocolate Brownie", 120, "Single Serve")
        };

        int[] quantities = {2, 1, 3};
        double totalBill = 0;

        System.out.println("===== ORDER BILL =====");
        for (int i = 0; i < items.length; i++) {
            items[i].displayItem();
            double bill = items[i].calculateBill(quantities[i]);
            System.out.println("Quantity: " + quantities[i] + " | Subtotal: Rs." + bill);
            totalBill += bill;
            System.out.println();
        }
        System.out.printf("Total Amount: Rs.%.2f%n", totalBill);
    }
}
