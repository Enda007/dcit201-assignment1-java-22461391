# Question 3: Polymorphism

**Compile-time polymorphism (overloading):** `Payroll.calculateBonus(Employee e)` and `Payroll.calculateBonus(Employee e, double percent)` share a name but have different parameter lists. The compiler chooses between them from the arguments.

**Run-time polymorphism (overriding):** `calculatePay()` and `getRole()` are overridden in the subclasses (Intern overrides only getRole()). `toString()` in Employee and `totalPayroll()` call these methods, and Java picks the version while the program runs.

**Why is each role correct in an Employee[] array?** The array type only says what we are allowed to call on each element. Each element is still an object of its own class. When an instance method is called, Java uses the object's actual class, not the type of the variable. This is called dynamic method dispatch. So an Intern stored as an Employee still returns "Intern".
