import java.io.Serializable;

public class Ride implements Serializable {
    private int id;
    private User user;
    private Driver driver;
    private String pickup;
    private String destination;
    private double fare;

    public Ride(int id, User user, Driver driver, String pickup, String destination, double fare) {
        this.id = id;
        this.user = user;
        this.driver = driver;
        this.pickup = pickup;
        this.destination = destination;
        this.fare = fare;
    }

    public int getId() { return id; }

    public void printReceipt() {
        System.out.println("\n---- Ride Receipt ----");
        System.out.println("Ride ID: " + id);
        System.out.println("Rider: " + user.getName() + " (" + user.getPhone() + ")");
        System.out.println("Driver: " + driver.getName() + " - " + driver.getVehicle());
        System.out.println("Pickup: " + pickup);
        System.out.println("Destination: " + destination);
        System.out.println("Fare: Rs." + fare);
        System.out.println("----------------------\n");
    }

    @Override
    public String toString() {
        return "Ride " + id + " | " + user.getName() + " -> " + destination +
               " | Driver: " + driver.getName() + " | Fare: Rs." + fare;
    }
}
