package day10;


public class Car1 extends Vehicle {

    private int seatingCapacity;
    private String fuelType;
    public Car1(int vehicleId, String brand, String model,
               double rentalPrice, boolean isAvailable,
               int seatingCapacity, String fuelType) {
        super(vehicleId, brand, model, "Car",
              rentalPrice, isAvailable);
        this.seatingCapacity=seatingCapacity;
        this.fuelType=fuelType;
    }
    public void displayCarDetails() {
        super.displayDetails();
        System.out.println("Seating Capacity: " + seatingCapacity);
        System.out.println("Fuel Type: " + fuelType);
    }
}
