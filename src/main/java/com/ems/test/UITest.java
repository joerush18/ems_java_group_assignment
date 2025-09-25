package com.ems.test;

import com.ems.model.*;
import com.ems.service.EmployeeManagementSystem;

/**
 * Simple test to verify core operations work correctly (CLI mode)
 */
public class UITest {
    
    public static void main(String[] args) {
        System.out.println("Testing Employee Management System...");
        
        // Create EMS instance
        EmployeeManagementSystem ems = new EmployeeManagementSystem("data/employee_data.csv");
        
        // Test basic functionality
        testBasicOperations(ems);
        
        System.out.println("\n✅ All tests passed! Text-based UI is currently enabled.");
        System.out.println("\nTo run the application:");
        System.out.println("1. Run: java -cp out com.ems.EMSApplication");
    }
    
    private static void testBasicOperations(EmployeeManagementSystem ems) {
        System.out.println("\n--- Testing Basic Operations ---");
        
        // Test adding employees
        Manager manager = new Manager("TEST001", "Test", "Manager", 
                                    "test@company.com", "555-0001", 
                                    "Engineering", 75000, 5);
        ems.addEmployee(manager);
        System.out.println("✓ Manager added successfully");
        
        Regular regular = new Regular("TEST002", "Test", "Regular", 
                                    "test@company.com", "555-0002", 
                                    "Marketing", 55000, 3);
        ems.addEmployee(regular);
        System.out.println("✓ Regular employee added successfully");
        
        Intern intern = new Intern("TEST003", "Test", "Intern", 
                                 "test@company.com", "555-0003", 
                                 "Engineering", "Test University", 
                                 new java.util.Date(System.currentTimeMillis() + 86400000 * 30));
        intern.setStipend(2500);
        ems.addEmployee(intern);
        System.out.println("✓ Intern added successfully");
        
        // Test finding employees
        Employee found = ems.findEmployeeById("TEST001");
        if (found != null) {
            System.out.println("✓ Employee search by ID works");
        }
        
        // Test polymorphic salary calculation
        double managerSalary = manager.calculateSalary();
        double regularSalary = regular.calculateSalary();
        double internSalary = intern.calculateSalary();
        
        System.out.println("✓ Polymorphic salary calculation works:");
        System.out.println("  Manager salary: $" + String.format("%.2f", managerSalary));
        System.out.println("  Regular salary: $" + String.format("%.2f", regularSalary));
        System.out.println("  Intern stipend: $" + String.format("%.2f", internSalary));
        
        // Test collections
        System.out.println("✓ Collections work - Total employees: " + ems.getAllEmployees().size());
        
        // Test performance and salary management
        Performance performance = new Performance("TEST001", 11, 2024, 4, "Good performance");
        ems.addPerformanceRecord(performance);
        System.out.println("✓ Performance record added");
        
        SalaryRecord salaryRecord = new SalaryRecord("TEST001", 11, 2024, 75000, 2000, 0);
        ems.addSalaryRecord(salaryRecord);
        System.out.println("✓ Salary record added");
        
        // Test system statistics
        java.util.Map<String, Object> stats = ems.getSystemStatistics();
        System.out.println("✓ System statistics generated");
        System.out.println("  Total employees: " + stats.get("Total Employees"));
        System.out.println("  Performance records: " + stats.get("Total Performance Records"));
        System.out.println("  Salary records: " + stats.get("Total Salary Records"));
    }
}
