# dcit201-assignment1-java--22453123-
# DCIT 201 – Assignment 1

Name Brafi Banabas
Student ID 22453123
Public repository  https://github.com/Brafi21/dcit201-assignment1-java--22453123-.git

Folder	Commands
q1-encapsulation	cd q1-encapsulation, then javac *.java and java WalletTest
q2-inheritance	cd q2-inheritance, then javac *.java and java VehicleTest
q3-polymorphism	cd q3-polymorphism, then javac *.java and java PayrollTest
q4-abstraction	cd q4-abstraction, then javac *.java and java NotificationTest
Use cd .. to return to the root before entering the next folder.
Program output


Question 1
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


Question 2
Reg: GR-1234-24 | Capacity: 15 | Route: Circle-Madina | 20 km: GHS 21.00
Reg: GW-4567-24 | Capacity: 4 | A/C: true | 20 km: GHS 48.00
Reg: AS-1234-24 | Capacity: 45 | Company: City Lines | 20 km: GHS 50.00
Reg: GT-9876-24 | Capacity: 30 | Company: City Lines | Wi-Fi: true | 20 km: GHS 90.00
Question 3
E01 | Ama | Salaried | GHS 4000.00
E02 | Kojo | Hourly | GHS 3500.00
E03 | Esi | Commission | GHS 3000.00
E04 | Kofi | Intern | GHS 1200.00
Total payroll: GHS 11700.00
Default bonus: GHS 400.00
5% bonus: GHS 200.00
Ama: fixed amount
Kojo: 170.0 hours worked
Esi: GHS 10000.0 sold
Kofi: fixed amount
Question 4
SMS | 0241234567 | AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... | GHS 0.10
Email | ama@example.com | Exam timetable ready | GHS 0.00
Push | tok_12345678 | Lecture starts at 9 | GHS 0.00
Failed: invalid recipient 123
Total cost: GHS 0.10
Scheduled notifications:
SMS scheduled for 0241234567 at 2026-12-25 09:00
Email scheduled for ama@example.com at 2026-12-25 09:00
Question 1 — Encapsulation
There is no setBalance() because deposits, withdrawals and transfers must enforce the wallet rules and update transaction counts. A public balance could be changed to a negative or arbitrary value, bypassing PIN checks and the daily limit. There is no getPin() because callers do not need to know the stored PIN. Exposing it could let another caller authorize withdrawals.

A transfer counts once for the sender through withdraw() and once for the receiver through deposit(). The daily withdrawal amount is tracked for the lifetime of this example wallet. A production implementation would need a date-based reset and durable transaction records.
Question 2 — Inheritance
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
I temporarily added @Override public String getRegistrationNumber() { return "TEST"; } to a copy of Taxi and compiled it.
Taxi.java:10: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    @Override public String getRegistrationNumber() { return "TEST"; }
                            ^
  overridden method is final
1 error
The method in Vehicle is final, so Taxi cannot override it. Taxi inherits the existing implementation.


Question 3 — Polymorphism
The two Payroll.calculateBonus() overloads show compile-time polymorphism. Java selects the overload from the argument list. The overridden calculatePay() and getRole() methods show run-time polymorphism. Calls from Employee.toString() dispatch to the actual object's overrides, so each element of the Employee[] prints its own role and pay.
Question 4 — Abstraction
I tried new Notification("recipient", "message") in a separate main method.
AbstractAttempt.java:4: error: Notification is abstract; cannot be instantiated
        new Notification("recipient", "message");
        ^
1 error
Notification is abstract and cannot be instantiated directly. It holds shared recipient and message state and provides the common send workflow. Its subclasses implement channel-specific behavior. Schedulable is an interface because scheduling is an optional capability. SMS and email support it, while push does not.


AI use
I used Claude (an AI tool) for GitHub setup, explaining errors, checking my code and README, and guidance on how to structure each class and test.