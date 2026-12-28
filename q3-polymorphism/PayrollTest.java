// Name: ADANE EDWIN NANA ADARKWA YIADOM | Student ID: 22461391 | Question 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Akosua Owusu", "S001", 4000),
            new HourlyEmployee("Yaw Darko", "H002", 20, 170),
            new CommissionEmployee("Efua Asante", "C003", 2000, 30000, 0.05),
            new Intern("Kwame Nkansah", "I004")
        };

        for (Employee e : staff) {
            System.out.println(e); // calls toString()
        }
        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Default bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("15%% bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
