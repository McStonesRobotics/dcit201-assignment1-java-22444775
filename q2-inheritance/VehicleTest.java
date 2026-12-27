//Name: Noble Ekpe Thompson
//Student ID: 22444775
//Question2: Inheritance

public class VehicleTest {
    public static void main(String[] args){
        Vehicle[] vehicles = {
            new Trotro("GR-1234-25", 15, 5.00,"lapaz to Madina"),
            new Taxi("GT-5678-25", 10.00, true),
            new IntercityBus("GT-9045-22", 50, 20.00, "STC"),
            new VipBus("GT-3456-26", 30, 30.00, "VIP Transport", true)
        };

        double distance = 20;

        System.out.println("TRANSPORT FARE TEST");
        System.out.println("Journey Distance: " + distance + "km");
        System.out.println("===================================");

        for (Vehicle vehicle : vehicles){
            System.out.println(vehicle.getDetails());

            System.out.printf("Fare: GHS%.2f%n", vehicle.calculateFare(distance));
            System.out.println("==============================");
        }
    }
}
