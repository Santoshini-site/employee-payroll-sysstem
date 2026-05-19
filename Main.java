import java.util.ArrayList;

abstract class Employee {
    private String name;
    private int id;

    // constructer

    public Employee(String name, int id) {
        this.name = name;
        this.id = id;

    }

    // get method
    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    // abstarct method
    public abstract double calculateSalary();

    @Override
    public String toString() {
        return "Employee[name=" + name + ", id=" + id + ",salart=" + calculateSalary() + "]";
    }

}

class FullTimeEmployee extends Employee {
    private double monthlySalary;

    // constructer
    public FullTimeEmployee(String name, int id, double monthlySalary) {
        super(name, id);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double calculateSalary() {
        return monthlySalary;
    }
}

class PartTimeEmployee extends Employee {
    private int hoursWorked;
    private double hourlyRate;

    // constructer
    public PartTimeEmployee(String name, int id, int hoursWorked, int hourlyRate) {
        super(name, id);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;

    }

    @Override
    public double calculateSalary() {
        return hoursWorked * hourlyRate;
    }

}

class PayRollSystem {
    // genetics collection
    private ArrayList<Employee> employeeList;

    // constructer
    public PayRollSystem() {
        employeeList = new ArrayList<>();
    }

    // method
    public void addEmployee(Employee employee) {
        employeeList.add(employee);
    }
//for remove employee  
    public void removeEmployee(int id) {
        Employee employeeToRemove = null;
        for (Employee employee : employeeList) {
            if (employee.getId() == id) {
                employeeToRemove = employee;
                break;
            }

        }
        if (employeeToRemove != null) {
            employeeList.remove(employeeToRemove);
        }

    }

    public void displayEmployee() {
        for (Employee employee : employeeList) {
            System.out.println(employee);
        }
    }

}

public class Main {
    public static void main(String[] args) {
        PayRollSystem pay = new PayRollSystem();
        FullTimeEmployee full = new FullTimeEmployee("hari", 1, 50000.00);
        PartTimeEmployee part = new PartTimeEmployee("shinu", 2, 6, 5000);
        PartTimeEmployee part2 = new PartTimeEmployee("ram", 3, 6, 9000);
        pay.addEmployee(full);
        pay.addEmployee(part);
        pay.addEmployee(part2);
        System.out.println("Intial employee details:");
        pay.displayEmployee();
        System.out.println("Removing employees");
        pay.removeEmployee(2);
        System.out.println("Remaning employees details:");
        pay.displayEmployee();
    }
}