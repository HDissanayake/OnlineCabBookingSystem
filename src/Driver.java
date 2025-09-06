import java.io.Serializable;

public class Driver implements Serializable {
    private int id;
    private String name;
    private String vehicle;
    private boolean available;

    public Driver(int id, String name, String vehicle) {
        this.id = id;
        this.name = name;
        this.vehicle = vehicle;
        this.available = true;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getVehicle() { return vehicle; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public String toString() {
        return id + ". " + name + " - " + vehicle + (available ? " (Available)" : " (Busy)");
    }
}
