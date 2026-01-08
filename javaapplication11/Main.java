
package javaapplication11;


public class Main {
    public static void main(String[] args) {
      

        // Create employees
        Employee e1 = new Employee("James Anthony Piape", 45000.00);
        Employee e2 = new Employee("Francis Kim Sta. Ana", 52000.75);
        // Create with explicit id
        Employee e3 = new Employee(100, "Jayvher Yaba", 60000);

        // Show details (salary shown via formatted getter)
        System.out.println(e1); // uses toString which calls getEmployeeSalary()
        System.out.println(e2);
        System.out.println(e3);

       System.out.println();

        System.out.println("Applying raise and bonus");
        e2.giveBonus(1500.00); // bonus

        System.out.println("After raise/bonus:");
        System.out.println(e1);
        System.out.println(e2);


        System.out.println("\nTotal employees created: " + Employee.getEmployeeCount());

        // Show how salary getter returns a formatted string
        System.out.println("\nFormatted salary of " + e3.getEmployeeName() + ": " + e3.getEmployeeSalary());

        
    }
}
    
    

