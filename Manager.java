package com.example.hr;

public class Manager extends Employee {
private String department;


/** No-arg constructor; calls super() so salary remains 0.0. */
public Manager() {
super();
}


/** Convenience constructor for tests. */
public Manager(String firstName, String lastName, int employeeID, double salary, String department) {
super(firstName, lastName, employeeID, salary);
this.department = department;
}


// --- Getter & Setter ---
public String getDepartment() { return department; }
public void setDepartment(String department) { this.department = department; }


/** Prints all superclass and subclass attributes. */
public void employeeSummary() {
System.out.println("Manager Summary");
System.out.println("----------------");
System.out.printf("First Name : %s%n", getFirstName());
System.out.printf("Last Name : %s%n", getLastName());
System.out.printf("Employee ID: %d%n", getEmployeeID());
System.out.printf("Salary : %.2f%n", getSalary());
System.out.printf("Department : %s%n", department);
}
}
