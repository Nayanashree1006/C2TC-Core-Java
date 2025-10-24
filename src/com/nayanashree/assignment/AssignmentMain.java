package com.nayanashree.assignment;

import com.nayanashree.assignment.employees.Manager;
import com.nayanashree.assignment.employees.Developer;
import com.nayanashree.assignment.utilities.EmployeeUtilities;

/**
 * AssignmentMain runs the demonstration.
 */
public class AssignmentMain {
    public static void main(String[] args) {
        Manager manager = new Manager("Alice", 101, 85000, "Finance");
        Developer developer = new Developer("Bob", 102, 70000, "Java");

        EmployeeUtilities util = new EmployeeUtilities();
        util.showEmployeeDetails(manager);
        util.showEmployeeDetails(developer);

        util.increaseSalary(manager, 10);
        util.increaseSalary(developer, 15);
    }
}
