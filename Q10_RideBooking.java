// Q10: Ride Booking Application - Ride, BikeRide, AutoRide, CabRide

class Ride {
    private String rideId;
    private String passengerName;
    private double distanceKm;

    public Ride(String rideId, String passengerName, double distanceKm) {
        this.rideId = rideId;
        this.passengerName = passengerName;
        this.distanceKm = distanceKm;
    }

    public String getRideId() { return rideId; }
    public String getPassengerName() { return passengerName; }
    public double getDistanceKm() { return distanceKm; }

    public double calculateFare() {
        return 0;
    }

    public void displayRideDetails() {
        System.out.println("Ride ID   : " + rideId);
        System.out.println("Passenger : " + passengerName);
        System.out.printf("Distance  : %.1f km%n", distanceKm);
        System.out.printf("Total Fare: Rs.%.2f%n", calculateFare());
    }
}

class BikeRide extends Ride {
    private static final double BASE_FARE = 10;
    private static final double RATE_PER_KM = 8;

    public BikeRide(String rideId, String passengerName, double distanceKm) {
        super(rideId, passengerName, distanceKm);
    }

    @Override
    public double calculateFare() {
        return BASE_FARE + (RATE_PER_KM * getDistanceKm());
    }

    @Override
    public void displayRideDetails() {
        System.out.println("--- Bike Ride ---");
        super.displayRideDetails();
        System.out.printf("Breakdown : Base Rs.%.1f + Rs.%.1f/km x %.1f km%n",
                BASE_FARE, RATE_PER_KM, getDistanceKm());
    }
}

class AutoRide extends Ride {
    private static final double BASE_FARE = 25;
    private static final double RATE_PER_KM = 12;
    private boolean isPeakHour;

    public AutoRide(String rideId, String passengerName, double distanceKm, boolean isPeakHour) {
        super(rideId, passengerName, distanceKm);
        this.isPeakHour = isPeakHour;
    }

    @Override
    public double calculateFare() {
        double fare = BASE_FARE + (RATE_PER_KM * getDistanceKm());
        return isPeakHour ? fare * 1.25 : fare; // 25% surge during peak
    }

    @Override
    public void displayRideDetails() {
        System.out.println("--- Auto Ride ---");
        super.displayRideDetails();
        System.out.println("Peak Hour : " + (isPeakHour ? "Yes (25% surge applied)" : "No"));
    }
}

class CabRide extends Ride {
    private String cabType; // Mini, Sedan, SUV
    private static final double MINI_RATE = 14;
    private static final double SEDAN_RATE = 18;
    private static final double SUV_RATE = 24;

    public CabRide(String rideId, String passengerName, double distanceKm, String cabType) {
        super(rideId, passengerName, distanceKm);
        this.cabType = cabType;
    }

    @Override
    public double calculateFare() {
        double ratePerKm;
        switch (cabType) {
            case "Sedan": ratePerKm = SEDAN_RATE; break;
            case "SUV": ratePerKm = SUV_RATE; break;
            default: ratePerKm = MINI_RATE; break;
        }
        return 40 + (ratePerKm * getDistanceKm()); // Rs.40 base for all cabs
    }

    @Override
    public void displayRideDetails() {
        System.out.println("--- Cab Ride (" + cabType + ") ---");
        super.displayRideDetails();
        System.out.println("Cab Type  : " + cabType);
    }
}

public class Q10_RideBooking {
    public static void main(String[] args) {
        Ride[] rides = {
            new BikeRide("R001", "Alice", 5.0),
            new AutoRide("R002", "Bob", 8.5, true),
            new CabRide("R003", "Charlie", 12.0, "Sedan")
        };

        for (Ride ride : rides) {
            ride.displayRideDetails();
            System.out.println();
        }
    }
}
