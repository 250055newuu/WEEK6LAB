public class Manager extends Employee {

    public Manager(String name, int employeeID, double salary) {
        super(name, employeeID, salary);
    }

    public void assignTask(String task) {
        System.out.println(getName() + " assigned task: " + task);
    }

    public void approveLeave(String employee) {
        System.out.println(getName() + " approved leave for " + employee);
    }
}
