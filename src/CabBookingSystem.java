import java.util.*;

public class CabBookingSystem {
    private List<User> users;
    private List<Driver> drivers;
    private List<Ride> rides;

    private int userIdCounter = 1;
    private int driverIdCounter = 1;
    private int rideIdCounter = 1;

    private final String USERS_FILE = "users.dat";
    private final String DRIVERS_FILE = "drivers.dat";
    private final String RIDES_FILE = "rides.dat";

    public CabBookingSystem() {
        // load saved data
        users = DataStore.loadData(USERS_FILE);
        drivers = DataStore.loadData(DRIVERS_FILE);
        rides = DataStore.loadData(RIDES_FILE);

        // set counters based on existing data
        if (!users.isEmpty()) userIdCounter = users.get(users.size()-1).getId() + 1;
        if (!drivers.isEmpty()) driverIdCounter = drivers.get(drivers.size()-1).getId() + 1;
        if (!rides.isEmpty()) rideIdCounter = rides.get(rides.size()-1).getId() + 1;

        // add sample drivers if none exist
        if (drivers.isEmpty()) {
            drivers.add(new Driver(driverIdCounter++, "Alice", "Toyota Prius"));
            drivers.add(new Driver(driverIdCounter++, "Bob", "Honda City"));
            drivers.add(new Driver(driverIdCounter++, "Charlie", "Nissan Sunny"));
            saveAll();
        }
    }

    private void saveAll() {
        DataStore.saveData(USERS_FILE, users);
        DataStore.saveData(DRIVERS_FILE, drivers);
        DataStore.saveData(RIDES_FILE, rides);
    }

    public void registerUser(String name, String phone) {
        users.add(new User(userIdCounter++, name, phone));
        saveAll();
        System.out.println("User registered successfully!");
    }

    public void viewUsers() {
        if (users.isEmpty()) {
            System.out.println("No users registered.");
            return;
        }
        for (User u : users) {
            System.out.println(u);
        }
    }

    public void viewDrivers() {
        for (Driver d : drivers) {
            System.out.println(d);
        }
    }

    public void viewRides() {
        if (rides.isEmpty()) {
            System.out.println("No rides booked yet.");
            return;
        }
        for (Ride r : rides) {
            System.out.println(r);
        }
    }

    public void bookRide(int userId, String pickup, String destination) {
        User user = null;
        for (User u : users) {
            if (u.getId() == userId) {
                user = u;
                break;
            }
        }
        if (user == null) {
            System.out.println("Invalid user ID!");
            return;
        }

        Driver driver = null;
        for (Driver d : drivers) {
            if (d.isAvailable()) {
                driver = d;
                d.setAvailable(false);
                break;
            }
        }
        if (driver == null) {
            System.out.println("No drivers available at the moment.");
            return;
        }

        double distance = new Random().nextInt(10) + 1;
        double fare = 50 + distance * 30;

        Ride ride = new Ride(rideIdCounter++, user, driver, pickup, destination, fare);
        rides.add(ride);

        System.out.println("Ride booked successfully! Ride ID: " + ride.getId());
        System.out.println("Driver assigned: " + driver.getName() + " (" + driver.getVehicle() + ")");
        System.out.println("Estimated fare: Rs." + fare);

        System.out.println("\nCompleting ride...");
        driver.setAvailable(true); // driver free again
        ride.printReceipt();

        saveAll();
    }
}
