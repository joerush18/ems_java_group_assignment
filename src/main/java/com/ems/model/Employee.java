package com.ems.model;

import java.util.Date;

/**
 * Abstract Employee class - base class for all employees
 * This shows inheritance and abstraction concepts
 */
public abstract class Employee {
    
    // Employee information
    protected String employeeId;
    protected String firstName;
    protected String lastName;
    protected String email;
    protected String phoneNumber;
    protected String department;
    protected Date hireDate;
    protected double baseSalary;
    protected int performanceRating; // 1-5 scale
    
    /**
     * Constructor for Employee
     */
    public Employee(String employeeId, String firstName, String lastName, 
                   String email, String phoneNumber, String department, double baseSalary) {
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.department = department;
        this.hireDate = new Date(); // Set to current date
        this.baseSalary = baseSalary;
        this.performanceRating = 3; // Default to average
    }
    
    /**
     * Abstract method - each employee type calculates salary differently
     * This shows polymorphism
     */
    public abstract double calculateSalary();
    
    /**
     * Abstract method - returns the type of employee
     */
    public abstract String getEmployeeType();
    
    // Getters and Setters
    public String getEmployeeId() {
        return employeeId;
    }
    
    public String getFirstName() {
        return firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public String getFullName() {
        return firstName + " " + lastName;
    }
    
    public String getEmail() {
        return email;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    public String getDepartment() {
        return department;
    }
    
    public Date getHireDate() {
        return hireDate;
    }
    
    public double getBaseSalary() {
        return baseSalary;
    }
    
    public int getPerformanceRating() {
        return performanceRating;
    }
    
    public void setPerformanceRating(int performanceRating) {
        if (performanceRating >= 1 && performanceRating <= 5) {
            this.performanceRating = performanceRating;
        } else {
            throw new IllegalArgumentException("Performance rating must be between 1 and 5");
        }
    }
    
    public void setBaseSalary(double baseSalary) {
        if (baseSalary >= 0) {
            this.baseSalary = baseSalary;
        } else {
            throw new IllegalArgumentException("Base salary cannot be negative");
        }
    }
    
    /**
     * Method to update personal details
     * @param email new email address
     * @param phoneNumber new phone number
     */
    public void updatePersonalDetails(String email, String phoneNumber) {
        if (email != null && !email.trim().isEmpty()) {
            this.email = email;
        }
        if (phoneNumber != null && !phoneNumber.trim().isEmpty()) {
            this.phoneNumber = phoneNumber;
        }
    }
    
    /**
     * String representation of the employee
     * @return formatted string with employee details
     */
    @Override
    public String toString() {
        return String.format("ID: %s, Name: %s %s, Email: %s, Phone: %s, " +
                           "Department: %s, Type: %s, Base Salary: $%.2f, " +
                           "Performance Rating: %d/5",
                           employeeId, firstName, lastName, email, phoneNumber,
                           department, getEmployeeType(), baseSalary, performanceRating);
    }
    
    /**
     * Check if two employees are equal based on employee ID
     * @param obj object to compare
     * @return true if employees have same ID
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Employee employee = (Employee) obj;
        return employeeId.equals(employee.employeeId);
    }
    
    /**
     * Hash code based on employee ID
     * @return hash code
     */
    @Override
    public int hashCode() {
        return employeeId.hashCode();
    }
}
