public class Developer extends Employee {

    public Developer(String name, int employeeID, double salary) {
        super(name, employeeID, salary);
    }

    public void writeCode() {
        System.out.println(getName() + " is writing code.");
    }

    public void fixBug() {
        System.out.println(getName() + " fixed a bug.");
    }
}
