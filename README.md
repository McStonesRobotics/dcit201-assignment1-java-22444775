## DCIT 201 Assignment 1: Object-Orinted programming in Java
** Name: Noble Ekpe Thompson
** Student ID: 22444775
** GitHub Repository Link:https://github.com/McStonesRobotics/dcit201-assignment1-java-22444775

## QUESTION 1: ENCAPSULATION
HOW TO RUN:
1. Open the VS Code terminal and navigate to the Question 1 folder: cd q1-encapsulation.
2. Compile the java files: javac *.java.
3. Run the test program: java WalletTest

PROGRAM OUTPUT:
==== MOBILE MONEY WALLET TEST ====

1. Valid deposit:
true

2. Invalid deposit:
false

3. Withdrawal with wrong PIN:
false

4. Successful withdrawal:
true

5. Transfer GHS 500 to Dax:
true

6. Withdarwal larger than balance:
false

7. Withdrawal exceeding daily limit:
false

8. Change PIN:
true
Testing new PIN:
true

9. Invalid phone number:
Error caught: Invalid phone number

======= FINAL WALLET DETAILS ========
Tom McDonald (024****566): GHS 4900.00
Troy Dax (020****213): GHS 500.00

 Transactions in Tom's wallet:4
 Transactions in Troy's wallet:1

EXPLANATION: 
1. Why does the class have no setBalance()?
The class does not have a setBalance() method because the balance should not be changed directly from outside the class. Instead, all changes must happen through methods such as deposit(), withdraw() and transfer(). These methods check the rules before changing the balance. This protects the wallet from unauthorized or incorrect changes.

2. Why does the class have no getPin()?
The class does not have a getPin() method because the PIN is confidential information. Allowing other classes to retrieve it could expose the owner's security details. The PIN is only accessed internally when checking whether a withdrawal or PIN change is valid.

3. What could go wrong if balance were public?
If balance were public, any other class could change it directly without following the wallet's rules. Someone could increase the balance without depositing money, set it to a negative amount or bypass the withdrawal limit. Making balance private protects the wallet's data and maintains security.


## QUESTION 2: IHERITANCE
HOW TO RUN:
1. Open the VS Code terminal and navigate to the Question 2 folder: cd q2-inheritance.
2. Compile the java files: javac *.java.
3. Run the test program: java VehicleTest

PROGRAM OUTPUT:
TRANSPORT FARE TEST
Journey Distance: 20.0km
===================================
Reg: GR-1234-25 | Capacity: 15 | Route: lapaz to Madina
Fare: GHS21.00
==============================
Reg: GT-5678-25 | Capacity: 4 | A/C: Yes
Fare: GHS48.00
==============================
Reg: GT-9045-22 | Capacity: 50 | Company: STC
Fare: GHS50.00
==============================
Reg: GT-3456-26 | Capacity: 30 | Company: VIP Transport | Wi-fi: Yes
Fare: GHS90.00
==============================

EXPLANATION:
Taxi.java:28: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber(){
                  ^
  overridden method is final
1 error
The compiler error occurs because getRegistrationNumber() is declared as a final method in the Vehicle class. In Java, a final method cannot be overridden by a subclass. Therefore, Taxi cannot provide its own implementation of this method. This protects the registration number method from being changed by child classes.
**CLASS HIERARCHY
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus


## QUESTION 3: POLYMORPHISM
HOW TO RUN:
1. Open the VS Code terminal and navigate to the Question 3 folder: cd q3-polymorphism.
2. Compile the java files: javac *.java.
3. Run the test program: java PayrollTest

PROGRAM OUTPUT:
STAFF PAYROLL SYSTEM
----------------------------------------
Staff ID: STAFF001 | Name: Scott McCall | Role: Salaried | Pay: GHS 4000.00
Description: Scott McCall is on a fixed amount.
----------------------------------------
Staff ID: STAFF002 | Name: Troy Dax | Role: Hourly | Pay: GHS 3500.00
Description: Troy Dax worked 170.0 hours.
----------------------------------------
Staff ID: STAFF003 | Name: Tom Mcdonald | Role: Commission | Pay: GHS 2500.00
Description: Tom Mcdonald made sales totalling GHS 10000.00
----------------------------------------
Staff ID: STAFF004 | Name: Ben Tennyson | Role: Intern | Pay: GHS 1200.00
Description: Ben Tennyson is on a fixed amount.
----------------------------------------
Total Payroll: GHS 11200.00
----------------------------------------
10% Bonus: GHS 250.00
15% Bonus: GHS 375.00

EXPLANATION:
Compile-time Polymorphism

Compile-time polymorphism is demonstrated through method overloading in the Payroll class. The calculateBonus() method has two versions: one accepts an Employee object and calculates a 10% bonus, while the other accepts an Employee object and a percentage to calculate a customised bonus. Java selects the correct method based on the arguments supplied.

Run-time Polymorphism

Run-time polymorphism is demonstrated through method overriding in the employee subclasses. The HourlyEmployee and CommissionEmployee classes override calculatePay() and getRole(), while the Intern class overrides getRole().

Why Each Employee Displays the Correct Role

All employee objects are stored in an Employee[] array. Although the array's reference type is Employee, each object retains its actual class type. When toString() calls getRole() and calculatePay(), Java uses the actual object's overridden methods. This is called dynamic method dispatch, and it allows each employee to display the correct role and calculate the correct pay.


## QUESTION 4: ABSTRACTION
HOW TO RUN:
1. Open the VS Code terminal and navigate to the Question 4 folder: cd q4-abstraction.
2. Compile the java files: javac *.java.
3. Run the test program: java NotificationTest

PROGRAM OUTPUT:
STUDENT NOTIFICATION SERVICE
----------------------------------------
SENT via SMS | Recipient: 0241234567 | Message: Your registration deadline is ... | Cost: GHS 0.05
SENT via Email | Recipient: student@example.com | Message: The faculty would like to remi... | Cost: GHS 0.00
SENT via Push Notification | Recipient: tok_12345678 | Message: You have a new notice in the s... | Cost: GHS 0.00
FAILED: Invalid recipient for SMS: 12345
SENT via SMS | Recipient: 0247654321 | Message: The faculty meeting will take ... | Cost: GHS 0.10

Total Notification Cost: GHS 0.15
----------------------------------------
SCHEDULING NOTIFICATIONS
SMS scheduled for 0241234567 at 2026-12-30 09:00
Email scheduled for student@example.com at 2026-12-30 09:00
SMS scheduled for 0247654321 at 2026-12-30 09:00

EXPLANATION:
NotificationTest.java:56: error: Notification is abstract; cannot be instantiated
        Notification test = new Notification(
                            ^
1 error
The compiler error occurs because Notification is an abstract class. Abstract classes cannot be instantiated directly using the new keyword. They are designed to serve as parent classes for subclasses that provide implementations of their abstract methods. Therefore, we create objects of SmsNotification, EmailNotification and PushNotification instead.

Why Notification is an Abstract Class

Notification is an abstract class because it represents a general notification that cannot be used directly to send a specific type of message. It contains shared fields such as recipient and message, a constructor, getters and a common send() method. It also declares abstract methods that each notification subclass must implement differently.

Why Schedulable is an Interface

Schedulable is an interface because it defines a behaviour that certain notification classes can provide. SMS and Email notifications implement this interface because they support scheduling. PushNotification does not implement it because push notifications are not schedulable according to the requirements.