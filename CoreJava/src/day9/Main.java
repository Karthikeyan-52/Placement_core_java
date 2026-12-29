package day9;
import java.util.Scanner;
public class Main {
    static Scanner sc = new Scanner(System.in);
    static vehicle[] vehicles = new vehicle[50];
    static int count = 0;
    static int searchVehicle(int id) {
        for (int i=0;i<count;i++) {
            if (vehicles[i].getVehicleId()==id) {
                return i;
            }
        }
        return -1;
    }
    static int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number.");
            }
        }
    }
    static double readPrice(String message) {
        while (true) {
            try {
                System.out.print(message);
                double price=Double.parseDouble(sc.nextLine().trim());
                if (price>0) {
                    return price;
                }
                System.out.println("Price must be greater than zero.");
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid price.");
            }
        }
    }
    static String readType() {
        while (true) {
            System.out.print("Enter Vehicle Type (Car/Bike): ");
            String type = sc.nextLine().trim();
            if (type.equalsIgnoreCase("Car") ||
                type.equalsIgnoreCase("Bike")) {
                return type;
            }
            System.out.println("Only Car or Bike is allowed.");
        }
    }
    static void addVehicle() {
        if (count==50) {
            System.out.println("Vehicle storage is full.");
            return;
        }
        int id=readInt("Enter Vehicle ID: ");
        if (id<=0) {
            System.out.println("Vehicle ID must be greater than zero.");
            return;
        }
        if (searchVehicle(id)!=-1) {
            System.out.println("Vehicle ID already exists.");
            return;
        }
        System.out.print("Enter Brand: ");
        String brand=sc.nextLine().trim();
        if (brand.isEmpty()) {
            System.out.println("Brand cannot be empty.");
            return;
        }
        System.out.print("Enter Model: ");
        String model=sc.nextLine().trim();
        if (model.isEmpty()) {
            System.out.println("Model cannot be empty.");
            return;
        }
        String type=readType();
        double price=readPrice("Enter Rental Price Per Day: ");
        System.out.print("Is Vehicle Available? (true/false): ");
        String input=sc.nextLine().trim();
        while (!input.equalsIgnoreCase("true") &&
               !input.equalsIgnoreCase("false")) {
            System.out.println("Enter true or false.");
            System.out.print("Is Vehicle Available? (true/false): ");
            input=sc.nextLine().trim();
        }
        boolean available=Boolean.parseBoolean(input);
        vehicles[count] = new vehicle(
                id, brand, model, type, price, available
        );
        count++;
        System.out.println("Vehicle added successfully.");
    }
    static void displayAllVehicles() {
        if (count==0) {
            System.out.println("No vehicle records available.");
            return;
        }
        System.out.println("\n===== ALL VEHICLES =====");
        for (int i=0;i<count;i++) {
            System.out.println("\nVehicle "+(i + 1));
            vehicles[i].displayDetails();
            System.out.println("----------------------");
        }
    }
    static void displayAvailableVehicles() {
        if (count==0) {
            System.out.println("No vehicle records available.");
            return;
        }
        boolean found=false;
        System.out.println("\n===== AVAILABLE VEHICLES =====");
        for (int i=0;i<count;i++) {
            if (vehicles[i].getAvailability()) {
                vehicles[i].displayDetails();
                System.out.println("----------------------");
                found=true;
            }
        }
        if (!found) {
            System.out.println("No vehicles are currently available.");
        }
    }
    static void search() {
        int id=readInt("Enter Vehicle ID to search: ");
        int index=searchVehicle(id);
        if (index==-1) {
            System.out.println("Vehicle not found.");
        } else {
            System.out.println("\nVehicle found:");
            vehicles[index].displayDetails();
        }
    }
    static void updatePrice() {
        int id=readInt("Enter Vehicle ID: ");
        int index=searchVehicle(id);
        if (index==-1) {
            System.out.println("Vehicle not found.");
            return;
        }
        double price=readPrice("Enter New Rental Price: ");
        vehicles[index].setRentalPrice(price);
        System.out.println("Rental price updated successfully.");
    }
    static void changeAvailability() {
        int id=readInt("Enter Vehicle ID: ");
        int index=searchVehicle(id);
        if (index==-1) {
            System.out.println("Vehicle not found.");
            return;
        }
        System.out.print("Enter availability (true/false): ");
        String input=sc.nextLine().trim();
        while (!input.equalsIgnoreCase("true") &&
               !input.equalsIgnoreCase("false")) {
            System.out.println("Enter only true or false.");
            System.out.print("Enter availability (true/false): ");
            input=sc.nextLine().trim();
        }
        boolean status=Boolean.parseBoolean(input);
        vehicles[index].updateAvailability(status);
        System.out.println("Availability updated successfully.");
    }
    public static void main(String[] args) {
        vehicle v1=new vehicle();
        vehicle v2=new vehicle(
                101, "Toyota", "Innova",
                "Car", 2500, true
        );
        System.out.println("===== INDIVIDUAL OBJECTS =====");
        v1.displayDetails();
        System.out.println();
        v2.displayDetails();
        int choice;
        do {
            System.out.println("\n===== VEHICLE RENTAL MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Vehicle");
            System.out.println("2. Display All Vehicles");
            System.out.println("3. Display Available Vehicles");
            System.out.println("4. Search Vehicle");
            System.out.println("5. Update Rental Price");
            System.out.println("6. Change Availability");
            System.out.println("7. Display Updated Vehicle");
            System.out.println("8. Exit");
            choice=readInt("Enter your choice: ");
            switch (choice) {
                case 1:
                    addVehicle();
                    break;
                case 2:
                    displayAllVehicles();
                    break;
                case 3:
                    displayAvailableVehicles();
                    break;
                case 4:
                    search();
                    break;
                case 5:
                    updatePrice();
                    break;
                case 6:
                    changeAvailability();
                    break;
                case 7:
                    search();
                    break;
                case 8:
                    System.out.println("Exiting Vehicle Rental System.");
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while(choice!=8);
        sc.close();
    }
}

