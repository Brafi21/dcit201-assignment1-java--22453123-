// Name:Brafi Banabas 
// Student ID: 22453123
// Question 3:polymorphism

public class CommissionEmployee extends Employee {
    private final double salesTotal, commissionRate;
    public CommissionEmployee(String name, String staffId, double baseSalary, double salesTotal, double commissionRate) {
        super(name, staffId, baseSalary);
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }
    public double getSalesTotal() { return salesTotal; }
    @Override public double calculatePay() { return super.calculatePay() + salesTotal * commissionRate; }
    @Override public String getRole() { return "Commission"; }
}

