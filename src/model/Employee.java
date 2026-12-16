package model;

import java.time.LocalDate;

public abstract class Employee {
    private String name;
    private int id;
    private String email;
    private Department department;
    private LocalDate hireDate;
    private boolean active;

    public Employee(String name, int id, String email, Department department, LocalDate hireDate) {
        this.name = name;
        this.id = id;
        this.email = email;
        this.department = department;
        this.active = true;
    }

    public String getName() {
        return name;
    }

    public int getId () {
        return id;
    }

    public String getEmail () {
        return email;
    }

    public Department getDepartment () {
        return department;
    }

    public LocalDate getHireDate () {
        return hireDate;
    }

    public boolean isActive () {
        return active;
    }

    public abstract double calculateSalary();

    @Override
    public String toString() {
        return "Employee [name = " + name + " , id = " + id + " , salary = " + calculateSalary() + "]";
    }
}