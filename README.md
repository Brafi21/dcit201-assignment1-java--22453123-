# dcit201-assignment1-java--22453123-
# DCIT 201 – Assignment 1

**Name** Brafi Banabas
**Student ID** 22453123
**GitHub Repository** [My Repository]https://github.com/Brafi21/dcit201-assignment1-java--22453123-.git

## Question 1 – Encapsulation

### Mobile Money Wallet

The `MoMoWallet` class uses encapsulation to protect the wallet's balance and PIN. Its fields are private, and methods are provided to perform transactions safely.

### How to Run

```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

### Program Output

```text
Valid deposit: true
Invalid deposit: false
Wrong PIN: false
Withdrawal: true
Transfer: true
Over balance: false
Over daily limit: false
Null receiver: false
Self transfer: false
Invalid new PIN: false
PIN change: true
Invalid phone caught: Invalid phone number
Ama Mensah (024****567): GHS 5500.00 | Transactions: 3
Kojo Asare (055****543): GHS 500.00 | Transactions: 1
```

### Why is there no setBalance()?

There is no `setBalance()` method because the balance must only change through deposits, withdrawals and transfers. These methods check the wallet rules and update the transaction count.

### Why is there no getPin()?

The PIN is private because it should remain confidential. Providing a `getPin()` method could allow other code to access the PIN and perform unauthorized withdrawals.

### What could go wrong if balance were public?

If the balance were public, anyone using the class could change it directly. They could set a negative balance or add money without making a deposit. This would bypass the wallet's rules and make transaction records unreliable.

## AI Usage

I used ChatGPT to understand how to compile and run the program.