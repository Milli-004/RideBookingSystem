import java.util.*;

//abstraction class
abstract class Payment{
    double amount;
    abstract void pay();
}

//payment method
class CashPayment extends Payment{
     CashPayment(double amount){
        this.amount = amount;
    }
    void pay(){
       System.out.println("✅ Paid ₹" + amount + " in Cash.");
    }
}

class UPIPayment extends Payment{
    UPIPayment(double amount){
        this.amount = amount;
    }
    void pay(){
        System.out.println("✅ Paid ₹" + amount + " via UPI.");
    }
}
class CardPayment extends Payment{
    CardPayment(double amount){
        this.amount = amount;
    }
    void pay() { 
        System.out.println("✅ Paid ₹" + amount + " via Card."); 
    }
}

//encapsulation
class User{
    private String name;
    private String phone;

    public User(String name, String phone){
        this.name = name;
        this.phone = phone;
    }
    public String getName(){
        return name;
    }
    public String getPhone(){
        return phone;
    }
}

//inheritance + polymorphism
abstract class Vehicle{
    String regNo;
    String model;
    double farePerKm;

    Vehicle(String regNo, String model, double farePerKm) {
        this.regNo = regNo;
        this.model = model;
        this.farePerKm = farePerKm;
    }
    abstract double calculateFare(double distance);
}

class Car extends Vehicle{
    Car(String regNo,String model){
        super(regNo,model,15);
    }
    double calculateFare(double distance){
        return farePerKm*distance;
    }
}

class Bike extends Vehicle{
    Bike(String regNo,String model){
        super(regNo,model,7);
    }
    double calculateFare(double distance){
        return farePerKm*distance;
    }
}

class Auto extends Vehicle{
    Auto(String regNo,String model){
        super(regNo,model,10);
    }
    double calculateFare(double distance){
        return farePerKm *distance;
    }
}

class Ride {
    User customer;
    User driver;
    Vehicle vehicle;
    double distance;

    Ride(User customer, User driver, Vehicle vehicle, double distance) {
        this.customer = customer;
        this.driver = driver;
        this.vehicle = vehicle;
        this.distance = distance;
    }

    void startRide(Payment payment) {
        double fare = vehicle.calculateFare(distance);
        System.out.println("\n🚖 Ride Details:");
        System.out.println("Vehicle: " + vehicle.model + " (" + vehicle.regNo + ")");
        System.out.println("Driver: " + driver.getName() + " (" + driver.getPhone() + ")");
        System.out.println("Customer: " + customer.getName());
        System.out.println("Distance: " + distance + " km");
        System.out.println("Total Fare: ₹" + fare);
        payment.pay();
        System.out.println("🎉 Ride Completed! Thank you for booking.\n");
    }
}

// Main Program
public class SmartRideApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Dummy Driver
        User driver = new User("Raj", "9123456789");

        System.out.println("====== Welcome to Smart Ride Booking System ======");
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.print("Enter your phone number: ");
        String phone = sc.nextLine();
        User customer = new User(name, phone);

        while (true) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Book a Ride");
            System.out.println("2. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            if (choice == 2) {
                System.out.println("👋 Thank you for using Smart Ride. Goodbye!");
                break;
            }

            // Choose Vehicle
            System.out.println("\nChoose Vehicle Type:");
            System.out.println("1. Car (₹15/km)");
            System.out.println("2. Bike (₹7/km)");
            System.out.println("3. Auto (₹10/km)");
            System.out.print("Enter choice: ");
            int vChoice = sc.nextInt();

            Vehicle vehicle = null;
            if (vChoice == 1) vehicle = new Car("UP14-1111", "Hyundai i20");
            else if (vChoice == 2) vehicle = new Bike("UP14-2222", "Honda Shine");
            else if (vChoice == 3) vehicle = new Auto("UP14-3333", "Bajaj RE");

            // Distance
            System.out.print("Enter ride distance (in km): ");
            double distance = sc.nextDouble();

            // Fare Calculation
            double fare = vehicle.calculateFare(distance);
            System.out.println("Estimated Fare: ₹" + fare);

            // Payment
            System.out.println("\nChoose Payment Method:");
            System.out.println("1. Cash");
            System.out.println("2. UPI");
            System.out.println("3. Card");
            System.out.print("Enter choice: ");
            int pChoice = sc.nextInt();

            Payment payment = null;
            if (pChoice == 1) payment = new CashPayment(fare);
            else if (pChoice == 2) payment = new UPIPayment(fare);
            else if (pChoice == 3) payment = new CardPayment(fare);

            // Start Ride
            Ride ride = new Ride(customer, driver, vehicle, distance);
            ride.startRide(payment);
        }

        sc.close();
    }
}