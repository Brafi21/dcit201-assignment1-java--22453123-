// Name:Brafi Banabas
// Student ID: 22453123
// Question 1: Encapsulation


public class IntercityBus extends Vehicle {
    private final String company;
    public IntercityBus(String reg, int capacity, double baseFare, String company) {
        super(reg, capacity, baseFare);
        this.company = company;
    }
    public String getCompany() { return company; }
    @Override public String getDetails() { return super.getDetails() + " | Company: " + getCompany(); }
}
