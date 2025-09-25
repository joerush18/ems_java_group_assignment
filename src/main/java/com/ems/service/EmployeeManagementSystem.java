package com.ems.service;

import com.ems.model.*;
import com.ems.util.FileHandler;
import java.io.IOException;
import java.util.*;

/**
 * Simple Employee Management System
 * This class manages employees using basic Java collections
 */
public class EmployeeManagementSystem {
    
    // List to store all employees
    private List<Employee> employees;
    
    // List to store performance records
    private List<Performance> performances;
    
    // List to store salary records
    private List<SalaryRecord> salaryRecords;
    
    // Queue to store employee requests
    private Queue<String> employeeRequestQueue;
    
    private String dataFilePath;
    
    /**
     * Constructor - creates new EmployeeManagementSystem
     */
    public EmployeeManagementSystem(String dataFilePath) {
        this.employees = new ArrayList<>();
        this.performances = new ArrayList<>();
        this.salaryRecords = new ArrayList<>();
        this.employeeRequestQueue = new LinkedList<>();
        this.dataFilePath = dataFilePath;
    }
    
    /**
     * Load employees from file
     */
    public void loadEmployeesFromFile() {
        try {
            if (FileHandler.fileExists(dataFilePath)) {
                employees = FileHandler.loadEmployeesFromFile(dataFilePath);
                System.out.println("Loaded " + employees.size() + " employees from file.");
            } else {
                System.out.println("File not found. Starting with empty list.");
            }
        } catch (IOException e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
    }
    
    /**
     * Save employees to file
     */
    public void saveEmployeesToFile() {
        try {
            FileHandler.saveEmployeesToFile(employees, dataFilePath);
            System.out.println("Saved " + employees.size() + " employees to file.");
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }
    
    /**
     * Add new employee to the system
     * @param employee employee to add
     */
    public void addEmployee(Employee employee) {
        if (employee != null && findEmployeeById(employee.getEmployeeId()) == null) {
            employees.add(employee);
            System.out.println("Employee " + employee.getFullName() + " added successfully.");
        } else {
            System.err.println("Employee already exists or is null.");
        }
    }
    
    /**
     * Find employee by ID
     */
    public Employee findEmployeeById(String id) {
        for (Employee emp : employees) {
            if (emp.getEmployeeId().equals(id)) {
                return emp;
            }
        }
        return null;
    }
    
    /**
     * Find employees by name
     */
    public List<Employee> findEmployeesByName(String name) {
        List<Employee> result = new ArrayList<>();
        for (Employee emp : employees) {
            if (emp.getFirstName().toLowerCase().contains(name.toLowerCase()) ||
                emp.getLastName().toLowerCase().contains(name.toLowerCase()) ||
                emp.getFullName().toLowerCase().contains(name.toLowerCase())) {
                result.add(emp);
            }
        }
        return result;
    }
    
    /**
     * Find employees by performance rating
     */
    public List<Employee> findEmployeesByPerformance(int rating) {
        List<Employee> result = new ArrayList<>();
        for (Employee emp : employees) {
            if (emp.getPerformanceRating() == rating) {
                result.add(emp);
            }
        }
        return result;
    }
    
    /**
     * Update employee information
     * @param employee updated employee object
     */
    public void updateEmployee(Employee employee) {
        if (employee != null) {
            Employee existingEmployee = findEmployeeById(employee.getEmployeeId());
            if (existingEmployee != null) {
                int index = employees.indexOf(existingEmployee);
                employees.set(index, employee);
                System.out.println("Employee " + employee.getFullName() + " updated successfully.");
            } else {
                System.err.println("Employee not found for update.");
            }
        }
    }
    
    /**
     * Delete employee from the system
     * @param id employee ID to delete
     */
    public void deleteEmployee(String id) {
        Employee employee = findEmployeeById(id);
        if (employee != null) {
            employees.remove(employee);
            // Also remove related performance and salary records
            performances.removeIf(perf -> perf.getEmployeeId().equals(id));
            salaryRecords.removeIf(sal -> sal.getEmployeeId().equals(id));
            System.out.println("Employee " + employee.getFullName() + " deleted successfully.");
        } else {
            System.err.println("Employee not found for deletion.");
        }
    }
    
    /**
     * Add performance record using LinkedList's efficient insertion
     * @param performance performance record to add
     */
    public void addPerformanceRecord(Performance performance) {
        if (performance != null) {
            // Remove existing record for same employee and period
            performances.removeIf(perf -> perf.getEmployeeId().equals(performance.getEmployeeId()) &&
                                       perf.getMonth() == performance.getMonth() &&
                                       perf.getYear() == performance.getYear());
            
            performances.add(performance);
            
            // Update employee's performance rating
            Employee employee = findEmployeeById(performance.getEmployeeId());
            if (employee != null) {
                employee.setPerformanceRating(performance.getRating());
            }
            
            System.out.println("Performance record added for employee " + performance.getEmployeeId());
        }
    }
    
    /**
     * Add salary record using LinkedList's efficient insertion
     * @param salaryRecord salary record to add
     */
    public void addSalaryRecord(SalaryRecord salaryRecord) {
        if (salaryRecord != null) {
            // Remove existing record for same employee and period
            salaryRecords.removeIf(sal -> sal.getEmployeeId().equals(salaryRecord.getEmployeeId()) &&
                                        sal.getMonth() == salaryRecord.getMonth() &&
                                        sal.getYear() == salaryRecord.getYear());
            
            salaryRecords.add(salaryRecord);
            System.out.println("Salary record added for employee " + salaryRecord.getEmployeeId());
        }
    }
    
    /**
     * Issue warning letter to employee
     * @param employeeId employee ID
     */
    public void issueWarningLetter(String employeeId) {
        Employee employee = findEmployeeById(employeeId);
        if (employee != null) {
            // Add to request queue for processing
            employeeRequestQueue.offer("WARNING:" + employeeId);
            System.out.println("Warning letter issued to " + employee.getFullName());
            
            // Update performance rating if it's not already poor
            if (employee.getPerformanceRating() > 2) {
                employee.setPerformanceRating(2); // Set to poor performance
            }
        } else {
            System.err.println("Employee not found for warning letter.");
        }
    }
    
    /**
     * Issue appreciation letter to employee
     * @param employeeId employee ID
     */
    public void issueAppreciationLetter(String employeeId) {
        Employee employee = findEmployeeById(employeeId);
        if (employee != null) {
            // Add to request queue for processing
            employeeRequestQueue.offer("APPRECIATION:" + employeeId);
            System.out.println("Appreciation letter issued to " + employee.getFullName());
            
            // Update performance rating if it's not already excellent
            if (employee.getPerformanceRating() < 5) {
                employee.setPerformanceRating(5); // Set to excellent performance
            }
        } else {
            System.err.println("Employee not found for appreciation letter.");
        }
    }
    
    /**
     * Award bonus to employee
     * @param employeeId employee ID
     * @param amount bonus amount
     */
    public void awardBonus(String employeeId, double amount) {
        Employee employee = findEmployeeById(employeeId);
        if (employee != null && amount > 0) {
            // Add to request queue for processing
            employeeRequestQueue.offer("BONUS:" + employeeId + ":" + amount);
            System.out.println("Bonus of $" + amount + " awarded to " + employee.getFullName());
            
            // Create or update salary record for current month
            Calendar cal = Calendar.getInstance();
            int currentMonth = cal.get(Calendar.MONTH) + 1;
            int currentYear = cal.get(Calendar.YEAR);
            
            SalaryRecord existingRecord = salaryRecords.stream()
                                                     .filter(sal -> sal.getEmployeeId().equals(employeeId) &&
                                                                  sal.getMonth() == currentMonth &&
                                                                  sal.getYear() == currentYear)
                                                     .findFirst()
                                                     .orElse(null);
            
            if (existingRecord != null) {
                existingRecord.addBonus(amount);
            } else {
                SalaryRecord newRecord = new SalaryRecord(employeeId, currentMonth, currentYear,
                                                        employee.getBaseSalary(), amount, 0.0);
                salaryRecords.add(newRecord);
            }
        } else {
            System.err.println("Employee not found or invalid bonus amount.");
        }
    }
    
    /**
     * Apply fine to employee
     * @param employeeId employee ID
     * @param amount fine amount
     */
    public void applyFine(String employeeId, double amount) {
        Employee employee = findEmployeeById(employeeId);
        if (employee != null && amount > 0) {
            // Add to request queue for processing
            employeeRequestQueue.offer("FINE:" + employeeId + ":" + amount);
            System.out.println("Fine of $" + amount + " applied to " + employee.getFullName());
            
            // Create or update salary record for current month
            Calendar cal = Calendar.getInstance();
            int currentMonth = cal.get(Calendar.MONTH) + 1;
            int currentYear = cal.get(Calendar.YEAR);
            
            SalaryRecord existingRecord = salaryRecords.stream()
                                                     .filter(sal -> sal.getEmployeeId().equals(employeeId) &&
                                                                  sal.getMonth() == currentMonth &&
                                                                  sal.getYear() == currentYear)
                                                     .findFirst()
                                                     .orElse(null);
            
            if (existingRecord != null) {
                existingRecord.addFine(amount);
            } else {
                SalaryRecord newRecord = new SalaryRecord(employeeId, currentMonth, currentYear,
                                                        employee.getBaseSalary(), 0.0, amount);
                salaryRecords.add(newRecord);
            }
        } else {
            System.err.println("Employee not found or invalid fine amount.");
        }
    }
    
    /**
     * Process employee requests from queue (FIFO order)
     * Demonstrates Queue usage for workflow management
     */
    public void processEmployeeRequests() {
        System.out.println("Processing employee requests...");
        while (!employeeRequestQueue.isEmpty()) {
            String request = employeeRequestQueue.poll();
            System.out.println("Processing request: " + request);
            // In a real system, this would trigger actual processing workflows
        }
        System.out.println("All requests processed.");
    }
    
    /**
     * Get all employees
     * @return list of all employees
     */
    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees);
    }
    
    /**
     * Get all performance records
     * @return list of all performance records
     */
    public List<Performance> getAllPerformances() {
        return new ArrayList<>(performances);
    }
    
    /**
     * Get all salary records
     * @return list of all salary records
     */
    public List<SalaryRecord> getAllSalaryRecords() {
        return new ArrayList<>(salaryRecords);
    }
    
    /**
     * Get performance records for specific employee
     */
    public List<Performance> getPerformanceRecords(String employeeId) {
        List<Performance> result = new ArrayList<>();
        for (Performance perf : performances) {
            if (perf.getEmployeeId().equals(employeeId)) {
                result.add(perf);
            }
        }
        return result;
    }
    
    /**
     * Get salary records for specific employee
     */
    public List<SalaryRecord> getSalaryRecords(String employeeId) {
        List<SalaryRecord> result = new ArrayList<>();
        for (SalaryRecord sal : salaryRecords) {
            if (sal.getEmployeeId().equals(employeeId)) {
                result.add(sal);
            }
        }
        return result;
    }
    
    /**
     * Get system statistics
     */
    public Map<String, Object> getSystemStatistics() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("Total Employees", employees.size());
        stats.put("Total Performance Records", performances.size());
        stats.put("Total Salary Records", salaryRecords.size());
        stats.put("Pending Requests", employeeRequestQueue.size());
        
        // Count by employee type
        Map<String, Integer> employeeTypeCount = new HashMap<>();
        for (Employee emp : employees) {
            String type = emp.getEmployeeType();
            employeeTypeCount.put(type, employeeTypeCount.getOrDefault(type, 0) + 1);
        }
        stats.put("Employee Type Distribution", employeeTypeCount);
        
        return stats;
    }
}
