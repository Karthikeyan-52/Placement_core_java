package day10;


public class main {

    public static void main(String[] args) {
        Car1 c1=new Car1(
                101, "Toyota", "Innova",
                2500, true, 7, "Diesel"
        );
        Car1 c2=new Car1(
                102, "Hyundai", "Creta",
                2000, true, 5, "Petrol"
        );
        Bike b1=new Bike(
                201, "Royal Enfield", "Classic 350",
                1000, true, 350, "Cruiser"
        );
        Bike b2=new Bike(
                202, "Yamaha", "R15",
                800, false, 155, "Sports"
        );
        Vehicle[] vehicles=new Vehicle[4];
        vehicles[0]=c1;
        vehicles[1]=c2;
        vehicles[2]=b1;
        vehicles[3]=b2;
        System.out.println("===== ALL VEHICLE DETAILS =====");
        for (int i=0;i<vehicles.length;i++) {
            System.out.println("\nVehicle " + (i + 1));
            if (vehicles[i] instanceof Car1) {
                ((Car1) vehicles[i]).displayCarDetails();
            } else if (vehicles[i] instanceof Bike) {
                ((Bike) vehicles[i]).displayBikeDetails();
            }
            System.out.println("---------------------------");
        }
        System.out.println("\n===== INHERITED GETTERS =====");
        System.out.println("Car Brand: " + c1.getBrand());
        System.out.println("Car Model: " + c1.getModel());
        System.out.println("Bike Brand: " + b1.getBrand());
        System.out.println("Bike Rental Price: " + b1.getRentalPrice());
        c1.setRentalPrice(3000);
        b1.setRentalPrice(1200);
        c1.updateAvailability(false);
        b2.updateAvailability(true);
        System.out.println("\n===== UPDATED VEHICLE DETAILS =====");
        System.out.println("\nUpdated Car:");
        c1.displayCarDetails();
        System.out.println("\nUpdated Bike:");
        b1.displayBikeDetails();
        System.out.println("\nUpdated Bike 2:");
        b2.displayBikeDetails();
    }
}

