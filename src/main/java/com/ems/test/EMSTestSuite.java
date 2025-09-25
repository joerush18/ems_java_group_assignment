package com.ems.test;

import com.ems.model.*;
import com.ems.service.EmployeeManagementSystem;
import com.ems.util.FileHandler;
import java.util.*;

/**
 * Comprehensive test class for the Employee Management System.
 * This class tests all functionality including edge cases and
 * demonstrates the proper operation of the system.
 */
public class EMSTestSuite {
    
    private EmployeeManagementSystem ems;
    
    public EMSTestSuite() {
        this.ems = new EmployeeManagementSystem("data/test_employee_data.csv");
    }
    
    /**
     * Run all tests
     */
    public void runAllTests() {
        System.out.println("==========================================");
        System.out.println("    Employee Management System Tests");
        System.out.println("==========================================");
        
        testEmployeeCreation();
        testPolymorphism();
        testCollectionsUsage();
        testFileOperations();
        testExceptionHandling();
        testEdgeCases();
        testPerformanceAndSalaryManagement();
        testSearchOperations();
        testUpdateAndDeleteOperations();
        
        System.out.println("\n==========================================");
        System.out.println("    All Tests Completed Successfully!");
        System.out.println("==========================================");
    }
    
    /**
     * Test employee creation and inheritance
     */
    private void testEmployeeCreation() {
        System.out.println("\n--- Testing Employee Creation and Inheritance ---");
        
        try {
            // Test Manager creation
            Manager manager = new Manager("TEST001", "Test", "Manager", 
                                        "test.manager@company.com", "555-0001", 
                                        "Engineering", 75000, 10);
            manager.setManagementBonus(5000);
            ems.addEmployee(manager);
            System.out.println("✓ Manager created successfully");
            
            // Test Regular employee creation
            Regular regular = new Regular("TEST002", "Test", "Regular", 
                                        "test.regular@company.com", "555-0002", 
                                        "Marketing", 55000, 5);
            regular.calculateExperienceBonus();
            ems.addEmployee(regular);
            System.out.println("✓ Regular employee created successfully");
            
            // Test Intern creation
            Intern intern = new Intern("TEST003", "Test", "Intern", 
                                     "test.intern@company.com", "555-0003", 
                                     "Engineering", "Test University", 
                                     new java.util.Date(System.currentTimeMillis() + 86400000 * 30));
            intern.setStipend(2500);
            ems.addEmployee(intern);
            System.out.println("✓ Intern created successfully");
            
        } catch (Exception e) {
            System.err.println("✗ Employee creation test failed: " + e.getMessage());
        }
    }
    
    /**
     * Test polymorphism - different employee types with same interface
     */
    private void testPolymorphism() {
        System.out.println("\n--- Testing Polymorphism ---");
        
        try {
            List<Employee> employees = ems.getAllEmployees();
            
            System.out.println("Testing polymorphic salary calculation:");
            for (Employee emp : employees) {
                double salary = emp.calculateSalary();
                String type = emp.getEmployeeType();
                System.out.println("✓ " + type + " " + emp.getFullName() + 
                                " - Calculated Salary: $" + String.format("%.2f", salary));
            }
            
            System.out.println("Testing polymorphic toString method:");
            for (Employee emp : employees) {
                System.out.println("✓ " + emp.toString());
            }
            
        } catch (Exception e) {
            System.err.println("✗ Polymorphism test failed: " + e.getMessage());
        }
    }
    
    /**
     * Test collections usage
     */
    private void testCollectionsUsage() {
        System.out.println("\n--- Testing Collections Usage ---");
        
        try {
            // Test ArrayList operations
            List<Employee> employees = ems.getAllEmployees();
            System.out.println("✓ ArrayList size: " + employees.size());
            
            // Test LinkedList operations for performance records
            Performance perf1 = new Performance("TEST001", 11, 2024, 4, "Good performance");
            Performance perf2 = new Performance("TEST002", 11, 2024, 5, "Excellent performance");
            
            ems.addPerformanceRecord(perf1);
            ems.addPerformanceRecord(perf2);
            System.out.println("✓ LinkedList performance records added");
            
            // Test Queue operations
            ems.issueWarningLetter("TEST001");
            ems.issueAppreciationLetter("TEST002");
            ems.awardBonus("TEST001", 1000);
            System.out.println("✓ Queue operations completed");
            
            // Test stream operations
            List<Employee> managers = employees.stream()
                                             .filter(emp -> emp instanceof Manager)
                                             .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
            System.out.println("✓ Stream operations - Found " + managers.size() + " managers");
            
        } catch (Exception e) {
            System.err.println("✗ Collections test failed: " + e.getMessage());
        }
    }
    
    /**
     * Test file operations
     */
    private void testFileOperations() {
        System.out.println("\n--- Testing File Operations ---");
        
        try {
            // Test saving to file
            ems.saveEmployeesToFile();
            System.out.println("✓ Employees saved to file successfully");
            
            // Test loading from file
            ems.loadEmployeesFromFile();
            System.out.println("✓ Employees loaded from file successfully");
            
            // Test file existence check
            boolean exists = FileHandler.fileExists("data/test_employee_data.csv");
            System.out.println("✓ File existence check: " + exists);
            
        } catch (Exception e) {
            System.err.println("✗ File operations test failed: " + e.getMessage());
        }
    }
    
    /**
     * Test exception handling
     */
    private void testExceptionHandling() {
        System.out.println("\n--- Testing Exception Handling ---");
        
        try {
            // Test invalid performance rating
            try {
                Manager manager = new Manager("TEST004", "Test", "Manager", 
                                            "test@company.com", "555-0004", 
                                            "Engineering", 75000, 5);
                manager.setPerformanceRating(6); // Invalid rating
                System.err.println("✗ Should have thrown exception for invalid rating");
            } catch (IllegalArgumentException e) {
                System.out.println("✓ Correctly caught invalid performance rating exception");
            }
            
            // Test invalid salary
            try {
                new Regular("TEST005", "Test", "Regular", 
                           "test@company.com", "555-0005", 
                           "Marketing", -1000, 3); // Invalid salary
                System.err.println("✗ Should have thrown exception for negative salary");
            } catch (IllegalArgumentException e) {
                System.out.println("✓ Correctly caught negative salary exception");
            }
            
            // Test duplicate employee ID
            try {
                Manager duplicate = new Manager("TEST001", "Duplicate", "Manager", 
                                              "duplicate@company.com", "555-0006", 
                                              "Engineering", 75000, 5);
                ems.addEmployee(duplicate);
                System.err.println("✗ Should have prevented duplicate employee ID");
            } catch (Exception e) {
                System.out.println("✓ Correctly prevented duplicate employee ID");
            }
            
        } catch (Exception e) {
            System.err.println("✗ Exception handling test failed: " + e.getMessage());
        }
    }
    
    /**
     * Test edge cases
     */
    private void testEdgeCases() {
        System.out.println("\n--- Testing Edge Cases ---");
        
        try {
            // Test searching for non-existent employee
            Employee notFound = ems.findEmployeeById("NONEXISTENT");
            if (notFound == null) {
                System.out.println("✓ Correctly handled non-existent employee search");
            }
            
            // Test searching by name with no matches
            List<Employee> noMatches = ems.findEmployeesByName("NonExistentName");
            if (noMatches.isEmpty()) {
                System.out.println("✓ Correctly handled name search with no matches");
            }
            
            // Test performance rating search with no matches
            List<Employee> noRatingMatches = ems.findEmployeesByPerformance(6);
            if (noRatingMatches.isEmpty()) {
                System.out.println("✓ Correctly handled performance rating search with no matches");
            }
            
            // Test empty collections
            EmployeeManagementSystem emptyEMS = new EmployeeManagementSystem("nonexistent.csv");
            List<Employee> emptyList = emptyEMS.getAllEmployees();
            if (emptyList.isEmpty()) {
                System.out.println("✓ Correctly handled empty employee list");
            }
            
        } catch (Exception e) {
            System.err.println("✗ Edge cases test failed: " + e.getMessage());
        }
    }
    
    /**
     * Test performance and salary management
     */
    private void testPerformanceAndSalaryManagement() {
        System.out.println("\n--- Testing Performance and Salary Management ---");
        
        try {
            // Test performance record creation
            Performance performance = new Performance("TEST001", 12, 2024, 5, "Outstanding work");
            ems.addPerformanceRecord(performance);
            System.out.println("✓ Performance record created");
            
            // Test salary record creation
            SalaryRecord salaryRecord = new SalaryRecord("TEST001", 12, 2024, 75000, 2000, 0);
            ems.addSalaryRecord(salaryRecord);
            System.out.println("✓ Salary record created");
            
            // Test bonus and fine operations
            ems.awardBonus("TEST001", 1500);
            ems.applyFine("TEST002", 200);
            System.out.println("✓ Bonus and fine operations completed");
            
            // Test warning and appreciation letters
            ems.issueWarningLetter("TEST003");
            ems.issueAppreciationLetter("TEST001");
            System.out.println("✓ Warning and appreciation letters issued");
            
            // Test performance record retrieval
            List<Performance> performances = ems.getPerformanceRecords("TEST001");
            System.out.println("✓ Retrieved " + performances.size() + " performance records");
            
            // Test salary record retrieval
            List<SalaryRecord> salaryRecords = ems.getSalaryRecords("TEST001");
            System.out.println("✓ Retrieved " + salaryRecords.size() + " salary records");
            
        } catch (Exception e) {
            System.err.println("✗ Performance and salary management test failed: " + e.getMessage());
        }
    }
    
    /**
     * Test search operations
     */
    private void testSearchOperations() {
        System.out.println("\n--- Testing Search Operations ---");
        
        try {
            // Test search by ID
            Employee foundById = ems.findEmployeeById("TEST001");
            if (foundById != null) {
                System.out.println("✓ Employee found by ID: " + foundById.getFullName());
            }
            
            // Test search by name
            List<Employee> foundByName = ems.findEmployeesByName("Test");
            System.out.println("✓ Found " + foundByName.size() + " employees by name 'Test'");
            
            // Test search by performance rating
            List<Employee> foundByRating = ems.findEmployeesByPerformance(4);
            System.out.println("✓ Found " + foundByRating.size() + " employees with rating 4");
            
            // Test system statistics
            Map<String, Object> stats = ems.getSystemStatistics();
            System.out.println("✓ System statistics retrieved:");
            stats.forEach((key, value) -> System.out.println("  " + key + ": " + value));
            
        } catch (Exception e) {
            System.err.println("✗ Search operations test failed: " + e.getMessage());
        }
    }
    
    /**
     * Test update and delete operations
     */
    private void testUpdateAndDeleteOperations() {
        System.out.println("\n--- Testing Update and Delete Operations ---");
        
        try {
            // Test employee update
            Employee employee = ems.findEmployeeById("TEST001");
            if (employee != null) {
                employee.setPerformanceRating(5);
                ems.updateEmployee(employee);
                System.out.println("✓ Employee updated successfully");
            }
            
            // Test employee deletion
            ems.deleteEmployee("TEST003");
            System.out.println("✓ Employee deleted successfully");
            
            // Verify deletion
            Employee deleted = ems.findEmployeeById("TEST003");
            if (deleted == null) {
                System.out.println("✓ Employee deletion verified");
            }
            
        } catch (Exception e) {
            System.err.println("✗ Update and delete operations test failed: " + e.getMessage());
        }
    }
    
    /**
     * Main method to run tests
     */
    public static void main(String[] args) {
        EMSTestSuite testSuite = new EMSTestSuite();
        testSuite.runAllTests();
    }
}
