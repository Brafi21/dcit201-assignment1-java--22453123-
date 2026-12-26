// Name:Brafi Banabas 
// Student ID: 22453123
// Question 3:polymorphism

public class Intern extends Employee {
    public Intern(String name, String staffId) { super(name, staffId, 1200); }
    @Override public String getRole() { return "Intern"; }
}
