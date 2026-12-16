package app;

import model.FullTimeEmployee;
import model.PartTimeEmployee;
import service.PayrollSystem;

public class Main {
    public static void main(String[] args) {
        PayrollSystem payrollSystem = new PayrollSystem();
        FullTimeEmployee emp1 = new FullTimeEmployee("Vikas", 1, 3000);
        PartTimeEmployee emp2 = new PartTimeEmployee("Alexandre", 2, 40, 15);

        payrollSystem.addEmployee(emp1);
        payrollSystem.addEmployee(emp2);
        System.out.println("Initial Employee Details");
        payrollSystem.displayEmployee();
        System.out.println("\nSearching for employee with ID 2:");
        System.out.println(payrollSystem.findEmployeeById(2));

    }
}
