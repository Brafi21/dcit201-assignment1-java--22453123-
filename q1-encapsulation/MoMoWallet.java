// Name:Brafi Banabas
// Student ID: 22453123
// Question 1: Encapsulation

public class MoMoWallet {

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance, withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (phoneNumber == null || !phoneNumber.matches("0[0-9]{9}"))
            throw new IllegalArgumentException("Invalid phone number");
        if (!validPin(pin)) throw new IllegalArgumentException("Invalid PIN");
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
    }

    private static boolean validPin(String pin) {
        return pin != null && pin.matches("[0-9]{4}");
    }

    public boolean deposit(double amount) {
        if (!Double.isFinite(amount) || amount <= 0 || !Double.isFinite(balance + amount)) return false;
        balance += amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        if (!this.pin.equals(pin) || !Double.isFinite(amount) || amount <= 0 ||
                amount > balance || withdrawnToday + amount > DAILY_LIMIT) return false;
        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

}


