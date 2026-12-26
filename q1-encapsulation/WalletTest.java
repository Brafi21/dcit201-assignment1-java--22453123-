// Name:Brafi Banabas
// Student ID: 22453123
// Question 1: Encapsulation

public class WalletTest {
     private static void check(String label, boolean actual, boolean expected) {
        System.out.println(label + ": " + actual);
        if (actual != expected) throw new AssertionError(label);
    }
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kojo = new MoMoWallet("Kojo Asare", "0559876543", "5678");
        check("Valid deposit", ama.deposit(7000), true);
        check("Invalid deposit", ama.deposit(0), false);
        check("Wrong PIN", ama.withdraw(100, "0000"), false);
        check("Withdrawal", ama.withdraw(1000, "1234"), true);
        check("Transfer", ama.transfer(kojo, 500, "1234"), true);
        check("Over balance", ama.withdraw(6000, "1234"), false);
        check("Over daily limit", ama.withdraw(4000, "1234"), false);
        check("Null receiver", ama.transfer(null, 1, "1234"), false);
        check("Self transfer", ama.transfer(ama, 1, "1234"), false);
        check("Invalid new PIN", ama.changePin("1234", "12"), false);
        check("PIN change", ama.changePin("1234", "4321"), true);
        try {
            new MoMoWallet("Invalid", "123", "1234");
            throw new AssertionError("Invalid phone accepted");
        } catch (IllegalArgumentException e) { System.out.println("Invalid phone caught: " + e.getMessage()); }
        System.out.println(ama + " | Transactions: " + ama.getTransactionCount());
        System.out.println(kojo + " | Transactions: " + kojo.getTransactionCount());
        if (ama.getTransactionCount() != 3 || kojo.getTransactionCount() != 1) throw new AssertionError("Counts");
    }
}
