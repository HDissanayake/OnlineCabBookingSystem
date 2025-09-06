import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CabBookingSystem system = new CabBookingSystem();

        while (true) {
            System.out.println("\n=== Online Cab Booking System ===");
            System.out.println("1. Register User");
            System.out.println("2. View Users");
            System.out.println("3. View Drivers");
            System.out.println("4. Book a Ride");
            System.out.println("5. View All Rides");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter phone: ");
                    String phone = sc.nextLine();
                    system.registerUser(name, phone);
                    break;

                case 2:
                    system.viewUsers();
                    break;

                case 3:
                    system.viewDrivers();
                    break;

                case 4:
                    System.out.print("Enter your user ID: ");
                    int userId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter pickup: ");
                    String pickup = sc.nextLine();
                    System.out.print("Enter destination: ");
                    String dest = sc.nextLine();
                    system.bookRide(userId, pickup, dest);
                    break;

                case 5:
                    system.viewRides();
                    break;

                case 6:
                    System.out.println("Thank you for using Cab Booking System!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid option. Try again!");
            }
        }
    }
}
