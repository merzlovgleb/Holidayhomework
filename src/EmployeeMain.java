import java.util.ArrayList;

public class EmployeeMain {
    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();


        employees.add(new Manager("Влад", 5000));
        employees.add(new Developer("Роман", 4000));
        employees.add(new Designer("Екатерина", 3500));


        System.out.println("Employees working:");
        for (Employee employee : employees) {
            employee.work();
        }


        double percentIncrease = 10.0;
        System.out.println("\nIncreasing salaries by " + percentIncrease + "%:");
        for (Employee employee : employees) {
            employee.increaseSalary(percentIncrease);
            System.out.println(employee);
        }
    }
}


