package service;

import model.Employee;
import java.util.ArrayList;

public class PayrollSystem {
    private ArrayList <Employee> employeeList;

    public PayrollSystem() {
        employeeList = new ArrayList<>();
    }

    public void addEmployee (Employee employee) {
        employeeList.add(employee);
    }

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

    public Employee findEmployeeById (int id) {
        Employee employeeToFind = null;
        for (Employee employee : employeeList) {
            if (employee.getId() == id) {
                employeeToFind = employee;
                break;
            }
        }
        return employeeToFind;
    }
}