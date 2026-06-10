// Q6: Vehicle Toll Collection - Vehicle, Car, Bus, Truck

class Vehicle {
    private String vehicleNumber;
    private String ownerName;

    public Vehicle(String vehicleNumber, String ownerName) {
        this.vehicleNumber = vehicleNumber;
        this.ownerName = ownerName;
    }

    public String getVehicleNumber() { return vehicleNumber; }
    public String getOwnerName() { return ownerName; }

    public double calculateToll() {
        return 0;
    }

    public void displayTollInfo() {
        System.out.println("Vehicle No : " + vehicleNumber);
        System.out.println("Owner      : " + ownerName);
        System.out.printf("Toll Charge: Rs.%.2f%n", calculateToll());
    }
}

class Car extends Vehicle {
    private boolean isFastTag;

    public Car(String vehicleNumber, String ownerName, boolean isFastTag) {
        super(vehicleNumber, ownerName);
        this.isFastTag = isFastTag;
    }

    @Override
    public double calculateToll() {
        double baseToll = 80;
        return isFastTag ? baseToll * 0.85 : baseToll; // 15% discount for FASTag
    }

    @Override
    public void displayTollInfo() {
        System.out.println("--- Car Toll ---");
        super.displayTollInfo();
        System.out.println("FASTag     : " + (isFastTag ? "Yes (15% discount)" : "No"));
    }
}

class Bus extends Vehicle {
    private int numberOfAxles;

    public Bus(String vehicleNumber, String ownerName, int numberOfAxles) {
        super(vehicleNumber, ownerName);
        this.numberOfAxles = numberOfAxles;
    }

    @Override
    public double calculateToll() {
        return 150 * numberOfAxles; // toll per axle
    }

    @Override
    public void displayTollInfo() {
        System.out.println("--- Bus Toll ---");
        super.displayTollInfo();
        System.out.println("Axles      : " + numberOfAxles);
    }
}

class Truck extends Vehicle {
    private double weightInTons;

    public Truck(String vehicleNumber, String ownerName, double weightInTons) {
        super(vehicleNumber, ownerName);
        this.weightInTons = weightInTons;
    }

    @Override
    public double calculateToll() {
        if (weightInTons <= 5) return 200;
        else if (weightInTons <= 10) return 350;
        else return 500;
    }

    @Override
    public void displayTollInfo() {
        System.out.println("--- Truck Toll ---");
        super.displayTollInfo();
        System.out.println("Weight     : " + weightInTons + " tons");
    }
}

public class Q6_VehicleTollCollection {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Car("TN09AB1234", "Alice", true),
            new Bus("TN01CD5678", "Bob Tours", 2),
            new Truck("TN22EF9012", "Charlie Logistics", 12)
        };

        for (Vehicle vehicle : vehicles) {
            vehicle.displayTollInfo();
            System.out.println();
        }
    }
}
