// Name:Brafi Banabas
// Student ID: 22453123
// Question 3:polymorphism 

public class Employee {
    private final String name, staffId;
    private final double monthlySalary;
    public Employee(String name, String staffId, double monthlySalary) {
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }
    public String getName() { return name; }
    public String getStaffId() { return staffId; }
    public double calculatePay() { return monthlySalary; }
    public String getRole() { return "Salaried"; }
    @Override public String toString() {
        return String.format(java.util.Locale.US, "%s | %s | %s | GHS %.2f",
                staffId, name, getRole(), calculatePay());
    }
}
