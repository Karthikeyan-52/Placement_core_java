package day10;

public class Vehicle {

    private int vehicleId;
    private String brand;
    private String model;
    private String vehicleType;
    private double rentalPrice;
    private boolean isAvailable;
    public Vehicle() {
        vehicleId = 0;
        brand = "";
        model = "";
        vehicleType = "";
        rentalPrice = 0;
        isAvailable = false;
    }
    public Vehicle(int vehicleId, String brand, String model,
                   String vehicleType, double rentalPrice,
                   boolean isAvailable) {

        setVehicleId(vehicleId);
        setBrand(brand);
        setModel(model);
        setVehicleType(vehicleType);
        setRentalPrice(rentalPrice);
        setAvailability(isAvailable);
    }
    public int getVehicleId() {
        return vehicleId;
    }
    public String getBrand() {
        return brand;
    }
    public String getModel() {
        return model;
    }
    public String getVehicleType() {
        return vehicleType;
    }
    public double getRentalPrice() {
        return rentalPrice;
    }
    public boolean getAvailability() {
        return isAvailable;
    }
    public void setVehicleId(int vehicleId) {
        if (vehicleId > 0) {
            this.vehicleId=vehicleId;
        }
    }
    public void setBrand(String brand) {
        if (brand!=null&&!brand.trim().isEmpty()) {
            this.brand=brand;
        }
    }
    public void setModel(String model) {
        if (model!=null&&!model.trim().isEmpty()) {
            this.model=model;
        }
    }

    public void setVehicleType(String vehicleType) {
        if (vehicleType!=null &&
            (vehicleType.equalsIgnoreCase("Car") ||
             vehicleType.equalsIgnoreCase("Bike"))) {
            this.vehicleType=vehicleType;
        }
    }
    public void setRentalPrice(double rentalPrice) {
        if (rentalPrice>0) {
            this.rentalPrice=rentalPrice;
        }
    }

    public void setAvailability(boolean isAvailable) {
        this.isAvailable=isAvailable;
    }
    public void checkAvailability() {
        if (isAvailable) {
            System.out.println("Available");
        } else {
            System.out.println("Not Available");
        }
    }
    public void updateAvailability(boolean status) {
        setAvailability(status);
    }
    public void displayDetails() {
        System.out.println("Vehicle ID: " + vehicleId);
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Rental Price: " + rentalPrice);
        System.out.print("Availability: ");
        checkAvailability();
    }
}


