abstract public class Employee {
    public String name;
    private double salary;

    public Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    abstract void work();
    public void increaseSalary(double percent) {
        salary += salary * (percent / 100);
    }

    @Override
    public String toString() {
        return "Employee{name='" + name + "', salary=" + salary + "}";
    }
}
