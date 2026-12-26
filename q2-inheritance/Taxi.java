// Name:Brafi Banabas
// Student ID: 22453123
// Question 1: Encapsulation

public class Taxi extends Vehicle {
    private final boolean airConditioned;
    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare);
        this.airConditioned = airConditioned;
    }
    @Override public double calculateFare(double km) { return super.calculateFare(km) * (airConditioned ? 1.2 : 1); }
    @Override public String getDetails() { return super.getDetails() + " | A/C: " + airConditioned; }
}
