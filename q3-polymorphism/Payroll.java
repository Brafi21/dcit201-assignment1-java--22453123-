// Name:Brafi Banabas 
// Student ID: 22453123
// Question 3:polymorphism

public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) total += e.calculatePay();
        return total;
    }
    public static double calculateBonus(Employee e) { return calculateBonus(e, 0.10); }
    public static double calculateBonus(Employee e, double percent) { return e.calculatePay() * percent; }
    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee hourly) return e.getName() + ": " + hourly.getHoursWorked() + " hours worked";
        if (e instanceof CommissionEmployee sales) return e.getName() + ": GHS " + sales.getSalesTotal() + " sold";
        return e.getName() + ": fixed amount";
    }
}
