// Name:Brafi Banabas
// Student ID: 22453123 
// Question 3:polymorphism


public class HourlyEmployee extends Employee {
    private final double hourlyRate, hoursWorked;
    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }
    public double getHoursWorked() { return hoursWorked; }
    @Override public double calculatePay() {
        return Math.min(hoursWorked, 160) * hourlyRate
                + Math.max(0, hoursWorked - 160) * hourlyRate * 1.5;
    }
    @Override public String getRole() { return "Hourly"; }
}
