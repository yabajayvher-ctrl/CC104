package javaapplication11;
import java.text.NumberFormat;
import java.util.Locale;

public class Employee {

    private int employee_id;
    private String employee_name;
    private double employee_salary;

    private static int employeeCounter = 0;

    // Auto-ID constructor
    public Employee(String name, double salary) {
        this.employee_id = ++employeeCounter;
        setEmployeeName(name);
        setSalaryInternal(salary);
    }

    // Manual-ID constructor
    public Employee(int id, String name, double salary) {
        setEmployeeId(id);
        setEmployeeName(name);
        setSalaryInternal(salary);
    }

    // ID
    public int getEmployeeId() {
        return employee_id;
    }

    public void setEmployeeId(int id) {
        if (id <= 0) throw new IllegalArgumentException("employee_id must be positive");
        this.employee_id = id;
        if (id > employeeCounter) employeeCounter = id;
    }

    // Name
    public String getEmployeeName() {
        return employee_name;
    }

    public void setEmployeeName(String name) {
        if (name == null) throw new IllegalArgumentException("employee name cannot be null");

        String trimmed = name.trim();
        if (trimmed.isEmpty()) throw new IllegalArgumentException("employee name cannot be empty");

        this.employee_name = trimmed;
    }

    // Salary (formatted)
    public String getEmployeeSalary() {
        NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.getDefault());
        return nf.format(employee_salary);
    }

    // Internal salary setter
    private void setSalaryInternal(double salary) {
        if (salary < 0) throw new IllegalArgumentException("salary cannot be negative");
        this.employee_salary = salary;
    }

    // Bonus
    public void giveBonus(double amount) {
        if (amount < 0) throw new IllegalArgumentException("bonus cannot be negative");
        this.employee_salary += amount;
    }

    public static int getEmployeeCount() {
        return employeeCounter;
    }

   
    @Override
    public String toString() {
        return "Employee {" +
               "ID: " + employee_id +
               ", Name: " + employee_name  +
               ", Salary: " + getEmployeeSalary() +
               '}';
    }
}
