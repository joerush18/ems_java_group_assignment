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
    
    // File handler for data persistence
    private FileHandler fileHandler;
    
    /**
     * Constructor - creates new EmployeeManagementSystem
     */
    public EmployeeManagementSystem(String dataFilePath) {
        this.employees = new ArrayList<>();
        this.performances = new ArrayList<>();
        this.salaryRecords = new ArrayList<>();
        this.employeeRequestQueue = new LinkedList<>();
        this.dataFilePath = dataFilePath;
        this.fileHandler = new FileHandler();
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
    
    // ==================== SORTING ALGORITHMS ====================
    
    /**
     * Sort employees by name using Merge Sort algorithm
     * Time Complexity: O(n log n)
     * Space Complexity: O(n)
     * @return sorted list of employees by name
     */
    public List<Employee> sortEmployeesByName() {
        List<Employee> sortedList = new ArrayList<>(employees);
        mergeSortByName(sortedList, 0, sortedList.size() - 1);
        return sortedList;
    }
    
    /**
     * Merge sort implementation for sorting by name
     */
    private void mergeSortByName(List<Employee> list, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSortByName(list, left, mid);
            mergeSortByName(list, mid + 1, right);
            mergeByName(list, left, mid, right);
        }
    }
    
    /**
     * Merge operation for merge sort by name
     */
    private void mergeByName(List<Employee> list, int left, int mid, int right) {
        List<Employee> leftArray = new ArrayList<>();
        List<Employee> rightArray = new ArrayList<>();
        
        // Copy data to temp arrays
        for (int i = left; i <= mid; i++) {
            leftArray.add(list.get(i));
        }
        for (int i = mid + 1; i <= right; i++) {
            rightArray.add(list.get(i));
        }
        
        // Merge the temp arrays back
        int i = 0, j = 0, k = left;
        
        while (i < leftArray.size() && j < rightArray.size()) {
            if (leftArray.get(i).getFullName().compareToIgnoreCase(rightArray.get(j).getFullName()) <= 0) {
                list.set(k, leftArray.get(i));
                i++;
            } else {
                list.set(k, rightArray.get(j));
                j++;
            }
            k++;
        }
        
        // Copy remaining elements
        while (i < leftArray.size()) {
            list.set(k, leftArray.get(i));
            i++;
            k++;
        }
        while (j < rightArray.size()) {
            list.set(k, rightArray.get(j));
            j++;
            k++;
        }
    }
    
    /**
     * Sort employees by salary using Quick Sort algorithm
     * Time Complexity: O(n log n) average, O(n²) worst case
     * Space Complexity: O(log n)
     * @return sorted list of employees by salary (descending)
     */
    public List<Employee> sortEmployeesBySalary() {
        List<Employee> sortedList = new ArrayList<>(employees);
        quickSortBySalary(sortedList, 0, sortedList.size() - 1);
        return sortedList;
    }
    
    /**
     * Quick sort implementation for sorting by salary
     */
    private void quickSortBySalary(List<Employee> list, int low, int high) {
        if (low < high) {
            int pivotIndex = partitionBySalary(list, low, high);
            quickSortBySalary(list, low, pivotIndex - 1);
            quickSortBySalary(list, pivotIndex + 1, high);
        }
    }
    
    /**
     * Partition operation for quick sort by salary
     */
    private int partitionBySalary(List<Employee> list, int low, int high) {
        double pivot = list.get(high).calculateSalary();
        int i = low - 1;
        
        for (int j = low; j < high; j++) {
            if (list.get(j).calculateSalary() >= pivot) {
                i++;
                swap(list, i, j);
            }
        }
        swap(list, i + 1, high);
        return i + 1;
    }
    
    /**
     * Sort employees by performance rating using Heap Sort algorithm
     * Time Complexity: O(n log n)
     * Space Complexity: O(1)
     * @return sorted list of employees by performance (descending)
     */
    public List<Employee> sortEmployeesByPerformance() {
        List<Employee> sortedList = new ArrayList<>(employees);
        heapSortByPerformance(sortedList);
        return sortedList;
    }
    
    /**
     * Heap sort implementation for sorting by performance
     */
    private void heapSortByPerformance(List<Employee> list) {
        int n = list.size();
        
        // Build max heap
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapifyByPerformance(list, n, i);
        }
        
        // Extract elements from heap one by one
        for (int i = n - 1; i > 0; i--) {
            swap(list, 0, i);
            heapifyByPerformance(list, i, 0);
        }
    }
    
    /**
     * Heapify operation for heap sort by performance
     */
    private void heapifyByPerformance(List<Employee> list, int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;
        
        if (left < n && list.get(left).getPerformanceRating() > list.get(largest).getPerformanceRating()) {
            largest = left;
        }
        
        if (right < n && list.get(right).getPerformanceRating() > list.get(largest).getPerformanceRating()) {
            largest = right;
        }
        
        if (largest != i) {
            swap(list, i, largest);
            heapifyByPerformance(list, n, largest);
        }
    }
    
    /**
     * Sort employees by department using Insertion Sort algorithm
     * Time Complexity: O(n²)
     * Space Complexity: O(1)
     * @return sorted list of employees by department
     */
    public List<Employee> sortEmployeesByDepartment() {
        List<Employee> sortedList = new ArrayList<>(employees);
        insertionSortByDepartment(sortedList);
        return sortedList;
    }
    
    /**
     * Insertion sort implementation for sorting by department
     */
    private void insertionSortByDepartment(List<Employee> list) {
        for (int i = 1; i < list.size(); i++) {
            Employee key = list.get(i);
            int j = i - 1;
            
            while (j >= 0 && list.get(j).getDepartment().compareToIgnoreCase(key.getDepartment()) > 0) {
                list.set(j + 1, list.get(j));
                j--;
            }
            list.set(j + 1, key);
        }
    }
    
    /**
     * Utility method to swap elements in a list
     */
    private void swap(List<Employee> list, int i, int j) {
        Employee temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }
    
    // ==================== SEARCHING ALGORITHMS ====================
    
    /**
     * Binary search for finding employee by ID
     * Time Complexity: O(log n)
     * Space Complexity: O(1)
     * Prerequisite: List must be sorted by ID
     * @param employeeId ID to search for
     * @return Employee if found, null otherwise
     */
    public Employee binarySearchById(String employeeId) {
        List<Employee> sortedList = new ArrayList<>(employees);
        // Sort by ID first (using merge sort)
        mergeSortById(sortedList, 0, sortedList.size() - 1);
        
        int left = 0, right = sortedList.size() - 1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            String midId = sortedList.get(mid).getEmployeeId();
            
            int comparison = employeeId.compareTo(midId);
            if (comparison == 0) {
                return sortedList.get(mid);
            } else if (comparison < 0) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return null;
    }
    
    /**
     * Merge sort implementation for sorting by ID
     */
    private void mergeSortById(List<Employee> list, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSortById(list, left, mid);
            mergeSortById(list, mid + 1, right);
            mergeById(list, left, mid, right);
        }
    }
    
    /**
     * Merge operation for merge sort by ID
     */
    private void mergeById(List<Employee> list, int left, int mid, int right) {
        List<Employee> leftArray = new ArrayList<>();
        List<Employee> rightArray = new ArrayList<>();
        
        for (int i = left; i <= mid; i++) {
            leftArray.add(list.get(i));
        }
        for (int i = mid + 1; i <= right; i++) {
            rightArray.add(list.get(i));
        }
        
        int i = 0, j = 0, k = left;
        
        while (i < leftArray.size() && j < rightArray.size()) {
            if (leftArray.get(i).getEmployeeId().compareTo(rightArray.get(j).getEmployeeId()) <= 0) {
                list.set(k, leftArray.get(i));
                i++;
            } else {
                list.set(k, rightArray.get(j));
                j++;
            }
            k++;
        }
        
        while (i < leftArray.size()) {
            list.set(k, leftArray.get(i));
            i++;
            k++;
        }
        while (j < rightArray.size()) {
            list.set(k, rightArray.get(j));
            j++;
            k++;
        }
    }
    
    /**
     * Linear search with multiple criteria
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     * @param criteria search criteria
     * @return list of matching employees
     */
    public List<Employee> linearSearchByCriteria(Map<String, Object> criteria) {
        List<Employee> results = new ArrayList<>();
        
        for (Employee emp : employees) {
            boolean matches = true;
            
            for (Map.Entry<String, Object> entry : criteria.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                
                switch (key.toLowerCase()) {
                    case "name":
                        if (!emp.getFullName().toLowerCase().contains(value.toString().toLowerCase())) {
                            matches = false;
                        }
                        break;
                    case "department":
                        if (!emp.getDepartment().toLowerCase().contains(value.toString().toLowerCase())) {
                            matches = false;
                        }
                        break;
                    case "type":
                        if (!emp.getEmployeeType().toLowerCase().contains(value.toString().toLowerCase())) {
                            matches = false;
                        }
                        break;
                    case "performance":
                        if (emp.getPerformanceRating() != (Integer) value) {
                            matches = false;
                        }
                        break;
                    case "minsalary":
                        if (emp.calculateSalary() < (Double) value) {
                            matches = false;
                        }
                        break;
                    case "maxsalary":
                        if (emp.calculateSalary() > (Double) value) {
                            matches = false;
                        }
                        break;
                }
                
                if (!matches) break;
            }
            
            if (matches) {
                results.add(emp);
            }
        }
        
        return results;
    }
    
    /**
     * Advanced search with range queries
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     * @param minSalary minimum salary threshold
     * @param maxSalary maximum salary threshold
     * @param minPerformance minimum performance rating
     * @param maxPerformance maximum performance rating
     * @return list of employees within specified ranges
     */
    public List<Employee> rangeSearch(double minSalary, double maxSalary, 
                                   int minPerformance, int maxPerformance) {
        List<Employee> results = new ArrayList<>();
        
        for (Employee emp : employees) {
            double salary = emp.calculateSalary();
            int performance = emp.getPerformanceRating();
            
            if (salary >= minSalary && salary <= maxSalary &&
                performance >= minPerformance && performance <= maxPerformance) {
                results.add(emp);
            }
        }
        
        return results;
    }
    
    /**
     * Get algorithm complexity information
     * @return map containing complexity information for each algorithm
     */
    public Map<String, Map<String, String>> getAlgorithmComplexityInfo() {
        Map<String, Map<String, String>> complexityInfo = new HashMap<>();
        
        // Merge Sort (Name)
        Map<String, String> mergeSortInfo = new HashMap<>();
        mergeSortInfo.put("Time Complexity", "O(n log n)");
        mergeSortInfo.put("Space Complexity", "O(n)");
        mergeSortInfo.put("Stable", "Yes");
        mergeSortInfo.put("Best Case", "O(n log n)");
        mergeSortInfo.put("Worst Case", "O(n log n)");
        complexityInfo.put("Merge Sort (Name)", mergeSortInfo);
        
        // Quick Sort (Salary)
        Map<String, String> quickSortInfo = new HashMap<>();
        quickSortInfo.put("Time Complexity", "O(n log n) average, O(n²) worst");
        quickSortInfo.put("Space Complexity", "O(log n)");
        quickSortInfo.put("Stable", "No");
        quickSortInfo.put("Best Case", "O(n log n)");
        quickSortInfo.put("Worst Case", "O(n²)");
        complexityInfo.put("Quick Sort (Salary)", quickSortInfo);
        
        // Heap Sort (Performance)
        Map<String, String> heapSortInfo = new HashMap<>();
        heapSortInfo.put("Time Complexity", "O(n log n)");
        heapSortInfo.put("Space Complexity", "O(1)");
        heapSortInfo.put("Stable", "No");
        heapSortInfo.put("Best Case", "O(n log n)");
        heapSortInfo.put("Worst Case", "O(n log n)");
        complexityInfo.put("Heap Sort (Performance)", heapSortInfo);
        
        // Insertion Sort (Department)
        Map<String, String> insertionSortInfo = new HashMap<>();
        insertionSortInfo.put("Time Complexity", "O(n²)");
        insertionSortInfo.put("Space Complexity", "O(1)");
        insertionSortInfo.put("Stable", "Yes");
        insertionSortInfo.put("Best Case", "O(n)");
        insertionSortInfo.put("Worst Case", "O(n²)");
        complexityInfo.put("Insertion Sort (Department)", insertionSortInfo);
        
        // Binary Search (ID)
        Map<String, String> binarySearchInfo = new HashMap<>();
        binarySearchInfo.put("Time Complexity", "O(log n)");
        binarySearchInfo.put("Space Complexity", "O(1)");
        binarySearchInfo.put("Prerequisite", "Sorted array");
        binarySearchInfo.put("Best Case", "O(1)");
        binarySearchInfo.put("Worst Case", "O(log n)");
        complexityInfo.put("Binary Search (ID)", binarySearchInfo);
        
        // Linear Search (Criteria)
        Map<String, String> linearSearchInfo = new HashMap<>();
        linearSearchInfo.put("Time Complexity", "O(n)");
        linearSearchInfo.put("Space Complexity", "O(1)");
        linearSearchInfo.put("Prerequisite", "None");
        linearSearchInfo.put("Best Case", "O(1)");
        linearSearchInfo.put("Worst Case", "O(n)");
        complexityInfo.put("Linear Search (Criteria)", linearSearchInfo);
        
        return complexityInfo;
    }
    
    /**
     * Get the count of pending employee requests
     */
    public int getPendingRequestsCount() {
        return employeeRequestQueue.size();
    }
    
    /**
     * Save performance records to file
     */
    public void savePerformanceRecords() throws Exception {
        fileHandler.savePerformanceRecords(performances);
    }
    
    /**
     * Save salary records to file
     */
    public void saveSalaryRecords() throws Exception {
        fileHandler.saveSalaryRecords(salaryRecords);
    }
    
    /**
     * Clean up orphaned records
     */
    public int cleanupOrphanedRecords() {
        int cleanedCount = 0;
        
        // Remove performance records for non-existent employees
        performances.removeIf(record -> {
            try {
                return findEmployeeById(record.getEmployeeId()) == null;
            } catch (Exception e) {
                return true;
            }
        });
        
        // Remove salary records for non-existent employees
        salaryRecords.removeIf(record -> {
            try {
                return findEmployeeById(record.getEmployeeId()) == null;
            } catch (Exception e) {
                return true;
            }
        });
        
        return cleanedCount;
    }
    
    /**
     * Validate data integrity
     */
    public boolean validateDataIntegrity() {
        try {
            // Check if all performance records have valid employee IDs
            for (Performance record : performances) {
                if (findEmployeeById(record.getEmployeeId()) == null) {
                    return false;
                }
            }
            
            // Check if all salary records have valid employee IDs
            for (SalaryRecord record : salaryRecords) {
                if (findEmployeeById(record.getEmployeeId()) == null) {
                    return false;
                }
            }
            
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Optimize data structures
     */
    public void optimizeDataStructures() {
        // Trim array lists to their actual size
        if (employees instanceof ArrayList) {
            ((ArrayList<Employee>) employees).trimToSize();
        }
        if (performances instanceof ArrayList) {
            ((ArrayList<Performance>) performances).trimToSize();
        }
        if (salaryRecords instanceof ArrayList) {
            ((ArrayList<SalaryRecord>) salaryRecords).trimToSize();
        }
    }
    
    /**
     * Get average performance rating for an employee
     */
    public double getAveragePerformanceRating(String employeeId) throws Exception {
        List<Performance> employeePerformances = performances.stream()
            .filter(p -> p.getEmployeeId().equals(employeeId))
            .collect(java.util.stream.Collectors.toList());
        
        if (employeePerformances.isEmpty()) {
            throw new Exception("No performance records found for employee: " + employeeId);
        }
        
        double totalRating = employeePerformances.stream()
            .mapToDouble(Performance::getRating)
            .sum();
        
        return totalRating / employeePerformances.size();
    }
}
