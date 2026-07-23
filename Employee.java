package constructorassignments;

public class Employee {

    private int id;
    private String name;
    private double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    // Setter method for salary
    public void setSalary(double salary) {
        this.salary = salary;
    }

    // Main method
    public static void main(String[] args) {

        Employee emp = new Employee(101, "Sakina", 50000);

        // Printing employee details
        System.out.println("Employee ID: " + emp.getId());
        System.out.println("Employee Name: " + emp.getName());
        System.out.println("Employee Salary: " + emp.getSalary());

        // 10% raise
        double raiseSalary = emp.getSalary() * 0.10;

        System.out.println("Raised Salary is : " + raiseSalary);
        double newSalary = emp.getSalary() + raiseSalary;

        emp.setSalary(newSalary);

        // Printing updated salary
        System.out.println("Updated Salary after 10% raise: " + emp.getSalary());
    }

}
