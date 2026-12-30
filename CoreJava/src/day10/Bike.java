package day10;


public class Bike extends Vehicle {
    private int engineCapacity;
    private String bikeType;
    public Bike(int vehicleId, String brand, String model,
                double rentalPrice, boolean isAvailable,
                int engineCapacity, String bikeType) {
        super(vehicleId, brand, model, "Bike",
              rentalPrice, isAvailable);
        this.engineCapacity=engineCapacity;
        this.bikeType=bikeType;
    }
    public void displayBikeDetails() {
        super.displayDetails();
        System.out.println("Engine Capacity: " + engineCapacity + " CC");
        System.out.println("Bike Type: " + bikeType);
    }
}
