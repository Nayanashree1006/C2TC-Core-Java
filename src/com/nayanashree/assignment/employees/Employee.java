package com.nayanashree.assignment.employees;

public class Employee {
    private String name;
    private int id;
    private double salary;

    public Employee(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    public String getName() { return name; }
    public int getId() { return id; }
    public double getSalary() { return salary; }

    // Controlled salary increase
    public void increaseSalaryByPercent(double percent) {
        if (percent < 0) return;
        this.salary = this.salary + (this.salary * percent / 100.0);
    }

    public void displayDetails() {
        System.out.println("Name: " + name + ", ID: " + id + ", Salary: " + salary);
    }
}
