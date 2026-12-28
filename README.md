# DCIT 201 Assignment 1: Object-Oriented Programming in Java

**Name:** ADANE EDWIN NANA ADARKWA YIADOM
**Student ID:** 22461391
**Repository:** https://github.com/Enda007/dcit201-assignment1-java-22461391

## How to run

From the top folder, using JDK 17 or later:

| Question | Commands |
|---|---|
| 1 | `cd q1-encapsulation`, `javac *.java`, `java WalletTest` |
| 2 | `cd q2-inheritance`, `javac *.java`, `java VehicleTest` |
| 3 | `cd q3-polymorphism`, `javac *.java`, `java PayrollTest` |
| 4 | `cd q4-abstraction`, `javac *.java`, `java NotificationTest` |

Run `cd ..` before moving to the next question.

## Program output

### Question 1

```
Valid deposit 8000: true
Invalid deposit -50: false
Invalid deposit 0: false
Withdraw with wrong PIN: false
Withdraw 500: true
Transfer 1000 to Kofi: true
Transfer to null: false
Transfer to self: false
Kofi withdraws more than balance: false
Withdraw 4000 (over daily limit): false
Change PIN, wrong old PIN: false
Change PIN, bad new PIN: false
Change PIN: true
Old PIN after change: false
New PIN after change: true
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
Ama transactions: 4
Kofi transactions: 1
Ama Mensah (024****567): GHS 6490.00
Kofi Boateng (020****543): GHS 1000.00
```

### Question 2

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GW-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 70.00
Reg: GT-1357-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 105.00
Reg: GE-1111-20 | Capacity: 4 | A/C: No
Fare for 20 km: GHS 40.00
```

### Question 3

```
S001 | Akosua Owusu | Salaried | GHS 4000.00
H002 | Yaw Darko | Hourly | GHS 3500.00
C003 | Efua Asante | Commission | GHS 3500.00
I004 | Kwame Nkansah | Intern | GHS 1200.00
Total payroll: GHS 12200.00
Default bonus: GHS 400.00
15% bonus: GHS 600.00
Akosua Owusu is on a fixed amount
Yaw Darko worked 170.0 hours
Efua Asante sold GHS 30000.00
Kwame Nkansah is on a fixed amount
```

### Question 4

```
SMS to 0241234567: Lectures start Monday. (cost GHS 0.05)
SMS to 0209876543: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... (cost GHS 0.10)
FAILED: invalid SMS recipient: 12345
Email to ama@st.ug.edu.gh: Your exam timetable has been p... (cost GHS 0.00)
FAILED: invalid Email recipient: ama.mensah@ug
Push to tok_abc12345: Assignment due Friday. (cost GHS 0.00)
FAILED: invalid Push recipient: tok_1
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-11 08:00
SMS to 0209876543 scheduled for 2027-01-11 08:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-11 08:00
```

## README answers

### Question 1: Encapsulation

**Why is there no setBalance()?** The balance should only change for a real reason: a deposit, withdrawal or transfer. Those methods check the rules and count the transaction. A setBalance() would let any code set any value and skip all of that.

**Why is there no getPin()?** Other code never needs to see the PIN. It only needs to know whether a PIN is correct, and withdraw(), transfer() and changePin() check that inside the class. A getter would let any code read the PIN and use it.

**What if balance were public?** Code could write `wallet.balance = 1000000;` or `wallet.balance = -500;`. That creates or destroys money, ignores the PIN and daily limit, and leaves no transaction counted.

Note: a transfer counts as one transaction for the sender and one for the receiver, because it is a withdraw() on one and a deposit() on the other.

### Question 2: Inheritance

#### Class hierarchy

```
Vehicle
|-- Trotro
|-- Taxi
`-- IntercityBus
    `-- VipBus
```

#### Overriding getRegistrationNumber() in Taxi

Added to Taxi:

```java
@Override
public String getRegistrationNumber() { return "X"; }
```

Compiler error:

```
Taxi.java:23: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "X"; }
                  ^
  overridden method is final
1 error
```

**Explanation:** getRegistrationNumber() is declared `final` in Vehicle. A final method cannot be overridden, so the compiler rejects it. This guarantees that every vehicle reports its registration number in the same way.

### Question 3: Polymorphism

**Compile-time polymorphism (overloading):** `Payroll.calculateBonus(Employee e)` and `Payroll.calculateBonus(Employee e, double percent)` share a name but have different parameter lists. The compiler chooses between them from the arguments.

**Run-time polymorphism (overriding):** `calculatePay()` and `getRole()` are overridden in the subclasses (Intern overrides only getRole()). `toString()` in Employee and `totalPayroll()` call these methods, and Java picks the version while the program runs.

**Why is each role correct in an Employee[] array?** The array type only says what we are allowed to call on each element. Each element is still an object of its own class. When an instance method is called, Java uses the object's actual class, not the type of the variable. This is called dynamic method dispatch. So an Intern stored as an Employee still returns "Intern".

### Question 4: Abstraction

#### Trying new Notification(...)

Added to main:

```java
Notification n = new Notification("x", "y");
```

Compiler error:

```
NotificationTest.java:6: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("x", "y");
                         ^
1 error
```

**Explanation:** Notification is abstract. It has methods with no body (getChannel(), isValidRecipient(), getCost()), so a plain Notification would not know how to do them. Only a concrete subclass can be created.

#### Why an abstract class and an interface?

**Notification is an abstract class** because all channels share state (recipient and message), a constructor, getters and the same send() method. An interface cannot have instance fields or constructors, and it cannot have a final method.

**Schedulable is an interface** because it describes an ability that only some notifications have. SMS and email can be scheduled but push cannot. A class can extend only one class, but it can also implement interfaces.

## Statement on AI use

I used an AI tool, Claude (by Anthropic). Claude wrote the Java classes, the test programs and the README answers from the assignment questions, and compiled and tested them. I also used it to explain concepts in the code, such as the `!` operator in `withdraw()`.
