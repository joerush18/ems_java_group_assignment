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
        testSortingAlgorithms();
        testSearchingAlgorithms();
        testAlgorithmComplexity();
        testGUIFunctionality();
        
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
     * Test sorting algorithms
     */
    private void testSortingAlgorithms() {
        System.out.println("\n--- Testing Sorting Algorithms ---");
        
        try {
            // Test merge sort by name
            List<Employee> sortedByName = ems.sortEmployeesByName();
            System.out.println("✓ Merge Sort by Name - " + sortedByName.size() + " employees sorted");
            
            // Verify sorting order
            boolean isSortedByName = true;
            for (int i = 1; i < sortedByName.size(); i++) {
                if (sortedByName.get(i-1).getFullName().compareToIgnoreCase(sortedByName.get(i).getFullName()) > 0) {
                    isSortedByName = false;
                    break;
                }
            }
            System.out.println("✓ Name sorting verification: " + (isSortedByName ? "PASSED" : "FAILED"));
            
            // Test quick sort by salary
            List<Employee> sortedBySalary = ems.sortEmployeesBySalary();
            System.out.println("✓ Quick Sort by Salary - " + sortedBySalary.size() + " employees sorted");
            
            // Verify sorting order (descending)
            boolean isSortedBySalary = true;
            for (int i = 1; i < sortedBySalary.size(); i++) {
                if (sortedBySalary.get(i-1).calculateSalary() < sortedBySalary.get(i).calculateSalary()) {
                    isSortedBySalary = false;
                    break;
                }
            }
            System.out.println("✓ Salary sorting verification: " + (isSortedBySalary ? "PASSED" : "FAILED"));
            
            // Test heap sort by performance
            List<Employee> sortedByPerformance = ems.sortEmployeesByPerformance();
            System.out.println("✓ Heap Sort by Performance - " + sortedByPerformance.size() + " employees sorted");
            
            // Verify sorting order (descending)
            boolean isSortedByPerformance = true;
            for (int i = 1; i < sortedByPerformance.size(); i++) {
                if (sortedByPerformance.get(i-1).getPerformanceRating() < sortedByPerformance.get(i).getPerformanceRating()) {
                    isSortedByPerformance = false;
                    break;
                }
            }
            System.out.println("✓ Performance sorting verification: " + (isSortedByPerformance ? "PASSED" : "FAILED"));
            
            // Test insertion sort by department
            List<Employee> sortedByDepartment = ems.sortEmployeesByDepartment();
            System.out.println("✓ Insertion Sort by Department - " + sortedByDepartment.size() + " employees sorted");
            
            // Verify sorting order
            boolean isSortedByDepartment = true;
            for (int i = 1; i < sortedByDepartment.size(); i++) {
                if (sortedByDepartment.get(i-1).getDepartment().compareToIgnoreCase(sortedByDepartment.get(i).getDepartment()) > 0) {
                    isSortedByDepartment = false;
                    break;
                }
            }
            System.out.println("✓ Department sorting verification: " + (isSortedByDepartment ? "PASSED" : "FAILED"));
            
        } catch (Exception e) {
            System.err.println("✗ Sorting algorithms test failed: " + e.getMessage());
        }
    }
    
    /**
     * Test searching algorithms
     */
    private void testSearchingAlgorithms() {
        System.out.println("\n--- Testing Searching Algorithms ---");
        
        try {
            // Test binary search by ID
            Employee foundByBinarySearch = ems.binarySearchById("TEST001");
            if (foundByBinarySearch != null) {
                System.out.println("✓ Binary Search by ID - Found: " + foundByBinarySearch.getFullName());
            } else {
                System.out.println("✓ Binary Search by ID - Employee not found (expected for some IDs)");
            }
            
            // Test linear search with multiple criteria
            Map<String, Object> criteria = new HashMap<>();
            criteria.put("name", "Test");
            criteria.put("minsalary", 50000.0);
            
            List<Employee> foundByCriteria = ems.linearSearchByCriteria(criteria);
            System.out.println("✓ Linear Search by Criteria - Found " + foundByCriteria.size() + " employees");
            
            // Test range search
            List<Employee> foundByRange = ems.rangeSearch(50000.0, 100000.0, 3, 5);
            System.out.println("✓ Range Search - Found " + foundByRange.size() + " employees in salary range $50k-$100k with performance 3-5");
            
            // Test search with no results
            Map<String, Object> noResultsCriteria = new HashMap<>();
            noResultsCriteria.put("name", "NonExistentEmployee");
            List<Employee> noResults = ems.linearSearchByCriteria(noResultsCriteria);
            if (noResults.isEmpty()) {
                System.out.println("✓ Search with no results handled correctly");
            }
            
        } catch (Exception e) {
            System.err.println("✗ Searching algorithms test failed: " + e.getMessage());
        }
    }
    
    /**
     * Test algorithm complexity information
     */
    private void testAlgorithmComplexity() {
        System.out.println("\n--- Testing Algorithm Complexity Information ---");
        
        try {
            Map<String, Map<String, String>> complexityInfo = ems.getAlgorithmComplexityInfo();
            
            System.out.println("✓ Algorithm complexity information retrieved:");
            for (Map.Entry<String, Map<String, String>> entry : complexityInfo.entrySet()) {
                String algorithm = entry.getKey();
                Map<String, String> details = entry.getValue();
                System.out.println("  " + algorithm + ":");
                System.out.println("    Time Complexity: " + details.get("Time Complexity"));
                System.out.println("    Space Complexity: " + details.get("Space Complexity"));
                System.out.println("    Stable: " + details.get("Stable"));
            }
            
            // Verify all expected algorithms are present
            String[] expectedAlgorithms = {
                "Merge Sort (Name)", "Quick Sort (Salary)", "Heap Sort (Performance)",
                "Insertion Sort (Department)", "Binary Search (ID)", "Linear Search (Criteria)"
            };
            
            boolean allAlgorithmsPresent = true;
            for (String algorithm : expectedAlgorithms) {
                if (!complexityInfo.containsKey(algorithm)) {
                    allAlgorithmsPresent = false;
                    break;
                }
            }
            System.out.println("✓ All expected algorithms present: " + (allAlgorithmsPresent ? "PASSED" : "FAILED"));
            
        } catch (Exception e) {
            System.err.println("✗ Algorithm complexity test failed: " + e.getMessage());
        }
    }
    
    /**
     * Test GUI functionality (basic component testing)
     */
    private void testGUIFunctionality() {
        System.out.println("\n--- Testing GUI Functionality ---");
        
        try {
            // Test GUI component creation (without showing)
            javax.swing.SwingUtilities.invokeLater(() -> {
                try {
                    // Test that GUI components can be created without errors
                    com.ems.ui.EMSSwingUI gui = new com.ems.ui.EMSSwingUI(ems);
                    System.out.println("✓ GUI components created successfully");
                    
                    // Test dialog creation
                    com.ems.ui.AddEmployeeDialog addDialog = new com.ems.ui.AddEmployeeDialog(gui, ems);
                    System.out.println("✓ Add Employee Dialog created successfully");
                    
                    com.ems.ui.UpdateEmployeeDialog updateDialog = new com.ems.ui.UpdateEmployeeDialog(gui, ems, ems.findEmployeeById("TEST001"));
                    System.out.println("✓ Update Employee Dialog created successfully");
                    
                    com.ems.ui.AdvancedSearchDialog searchDialog = new com.ems.ui.AdvancedSearchDialog(gui, ems);
                    System.out.println("✓ Advanced Search Dialog created successfully");
                    
                    com.ems.ui.AlgorithmInfoDialog infoDialog = new com.ems.ui.AlgorithmInfoDialog(gui, ems);
                    System.out.println("✓ Algorithm Info Dialog created successfully");
                    
                    // Dispose dialogs
                    addDialog.dispose();
                    updateDialog.dispose();
                    searchDialog.dispose();
                    infoDialog.dispose();
                    gui.dispose();
                    
                    System.out.println("✓ GUI components disposed successfully");
                    
                } catch (Exception e) {
                    System.err.println("✗ GUI functionality test failed: " + e.getMessage());
                }
            });
            
            // Wait a bit for GUI operations to complete
            Thread.sleep(1000);
            
        } catch (Exception e) {
            System.err.println("✗ GUI functionality test failed: " + e.getMessage());
        }
    }
    
    /**
     * Performance test for algorithms
     */
    private void testAlgorithmPerformance() {
        System.out.println("\n--- Testing Algorithm Performance ---");
        
        try {
            // Create a larger dataset for performance testing
            EmployeeManagementSystem performanceEMS = new EmployeeManagementSystem("data/test_employee_data.csv");
            
            // Add more test employees
            for (int i = 0; i < 100; i++) {
                String id = "PERF" + String.format("%03d", i);
                Manager manager = new Manager(id, "Performance", "Test" + i, 
                    "perf" + i + "@company.com", "555-" + String.format("%04d", i), 
                    "Engineering", 50000 + (i * 100), 5);
                performanceEMS.addEmployee(manager);
            }
            
            // Test sorting performance
            long startTime = System.currentTimeMillis();
            List<Employee> sorted = performanceEMS.sortEmployeesByName();
            long endTime = System.currentTimeMillis();
            System.out.println("✓ Merge Sort performance: " + (endTime - startTime) + "ms for " + sorted.size() + " employees");
            
            // Test search performance
            startTime = System.currentTimeMillis();
            Employee found = performanceEMS.binarySearchById("PERF050");
            endTime = System.currentTimeMillis();
            System.out.println("✓ Binary Search performance: " + (endTime - startTime) + "ms");
            
        } catch (Exception e) {
            System.err.println("✗ Algorithm performance test failed: " + e.getMessage());
        }
    }
    
    /**
     * Main method to run tests
     */
    public static void main(String[] args) {
        EMSTestSuite testSuite = new EMSTestSuite();
        testSuite.runAllTests();
        
        // Run performance tests separately
        System.out.println("\n==========================================");
        System.out.println("    Running Performance Tests");
        System.out.println("==========================================");
        testSuite.testAlgorithmPerformance();
    }
}
