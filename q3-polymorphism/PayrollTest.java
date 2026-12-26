// Name:Brafi Banabas
// Student ID: 22453123
// Question 3:polymorphism 

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama", "E01", 4000),
            new HourlyEmployee("Kojo", "E02", 20, 170),
            new CommissionEmployee("Esi", "E03", 2500, 10000, 0.05),
            new Intern("Kofi", "E04")
        };
        for (Employee e : staff) System.out.println(e);
        double total = Payroll.totalPayroll(staff);
        System.out.printf(java.util.Locale.US, "Total payroll: GHS %.2f%n", total);
        System.out.printf(java.util.Locale.US, "Default bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf(java.util.Locale.US, "5%% bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0], 0.05));
        for (Employee e : staff) System.out.println(Payroll.describe(e));
        if (total != 11700 || Payroll.calculateBonus(staff[0]) != 400
                || Payroll.calculateBonus(staff[0], 0.05) != 200) throw new AssertionError("Payroll");
    }
}

