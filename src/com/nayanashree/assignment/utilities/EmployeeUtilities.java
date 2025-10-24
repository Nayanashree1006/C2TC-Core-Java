package com.nayanashree.assignment.utilities;

import com.nayanashree.assignment.employees.Employee;

public class EmployeeUtilities {

    public void showEmployeeDetails(Employee emp) {
        System.out.println("--- Employee Details ---");
        emp.displayDetails();
    }

    public void increaseSalary(Employee emp, double percent) {
        emp.increaseSalaryByPercent(percent);
        System.out.println(emp.getName() + "'s new salary: " + emp.getSalary());
    }
}

