// Name:Brafi Banabas
// Student ID: 22453123
// Question 1: Encapsulation

public class MoMoWallet {
    private final String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public static final double DAILY_LIMIT = 5000.0;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (phoneNumber == null || !phoneNumber.matches("0[0-9]{9}"))
            throw new IllegalArgumentException("Invalid phone number");

        if (!validPin(pin))
            throw new IllegalArgumentException("Invalid PIN");

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0;
        this.withdrawnToday = 0;
        this.transactionCount = 0;
    }

    private static boolean validPin(String pin) {
        return pin != null && pin.matches("[0-9]{4}");
    }

    public boolean deposit(double amount) {
        if (!Double.isFinite(amount) || amount <= 0 ||
                !Double.isFinite(balance + amount))
            return false;

        balance += amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        if (!this.pin.equals(pin) || !Double.isFinite(amount) ||
                amount <= 0 || amount > balance ||
                withdrawnToday + amount > DAILY_LIMIT)
            return false;

        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || to == this ||
                !Double.isFinite(to.balance + amount))
            return false;

        if (!withdraw(amount, pin))
            return false;

        to.deposit(amount);
        return true;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!pin.equals(oldPin) || !validPin(newPin))
            return false;

        pin = newPin;
        return true;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****"
                + phoneNumber.substring(7);
    }

    @Override
    public String toString() {
        return String.format(java.util.Locale.US,
                "%s (%s): GHS %.2f",
                ownerName, getMaskedPhone(), balance);
    }
}