import java.util.Scanner;

// Custom Exception for invalid ride type
class InvalidRideTypeException extends Exception {
    public InvalidRideTypeException(String message) {
        super(message);
    }
}

// Abstract class Ride
abstract class Ride {
    // Encapsulated fields
    private String driverName;
    private String vehicleNumber;
    private double distance;

    // Constructor
    public Ride(String driverName, String vehicleNumber, double distance) {
        this.driverName = driverName;
        this.vehicleNumber = vehicleNumber;
        this.distance = distance;
    }

    // Getters
    public String getDriverName() {
        return driverName;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public double getDistance() {
        return distance;
    }

    // Abstract method for fare calculation
    public abstract double calculateFare();
}

// BikeRide subclass
class BikeRide extends Ride {
    public BikeRide(String driverName, String vehicleNumber, double distance) {
        super(driverName, vehicleNumber, distance);
    }

    @Override
    public double calculateFare() {
        return getDistance() * 10; // Fare per km for Bike
    }
}

// CarRide subclass
class CarRide extends Ride {
    public CarRide(String driverName, String vehicleNumber, double distance) {
        super(driverName, vehicleNumber, distance);
    }

    @Override
    public double calculateFare() {
        return getDistance() * 20; // Fare per km for Car
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Read input
            String rideType = sc.nextLine().trim().toLowerCase();
            double distance = sc.nextDouble();

            if (distance <= 0) {
                System.out.println("Distance must be greater than 0.");
                return;
            }

            Ride ride;

            // Assigning dummy driver & vehicle details
            if (rideType.equals("bike")) {
                ride = new BikeRide("Ravi Kumar", "TS09AB1234", distance);
            } else if (rideType.equals("car")) {
                ride = new CarRide("Suresh Reddy", "TS09XY5678", distance);
            } else {
                throw new InvalidRideTypeException("Invalid Ride Type! Choose 'bike' or 'car'.");
            }

            // Output
            System.out.println("Driver: " + ride.getDriverName());
            System.out.println("Vehicle No: " + ride.getVehicleNumber());
            System.out.println("Distance: " + ride.getDistance() + " km");
            System.out.println("Fare: ₹" + ride.calculateFare());

        } catch (InvalidRideTypeException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Invalid input. Please check and try again.");
        } finally {
            sc.close();
        }
    }
}
