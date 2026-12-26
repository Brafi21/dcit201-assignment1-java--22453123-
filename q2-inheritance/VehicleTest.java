// Name:Brafi Banabas
// Student ID: 22453123
// Question 1: Encapsulation


public class VehicleTest {
    public static void main(String[] args) {
       Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5, "Circle-Madina"),
            new Taxi("GW-4567-24", 10, true),
            new IntercityBus("AS-1234-24", 45, 20, "City Lines"),
            new VipBus("GT-9876-24", 30, 30, "City Lines", true)
        };
        double[] expected = {21, 48, 50, 90};
        for (int i = 0; i < vehicles.length; i++) {
            Vehicle v = vehicles[i];
            double fare = v.calculateFare(20);
            System.out.printf(java.util.Locale.US, "%s | 20 km: GHS %.2f%n", v.getDetails(), fare);
            if (Math.abs(fare - expected[i]) > 0.00001) throw new AssertionError("Fare");
        }
    }
}

