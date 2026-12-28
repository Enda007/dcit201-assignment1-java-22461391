// Name: ADANE EDWIN NANA ADARKWA YIADOM | Student ID: 22461391 | Question 3

public class Intern extends Employee {
    public Intern(String name, String staffId) {
        super(name, staffId, 1200); // fixed stipend
    }

    @Override
    public String getRole() { return "Intern"; }
}
