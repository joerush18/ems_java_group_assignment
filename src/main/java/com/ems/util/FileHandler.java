package com.ems.util;

import com.ems.model.*;
import java.io.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * FileHandler utility class for CSV file operations.
 * This class demonstrates file I/O operations and exception handling
 * with try-catch blocks for various file operations.
 */
public class FileHandler {
    
    private static final String CSV_SEPARATOR = ",";
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");
    
    /**
     * Load employees from CSV file
     * @param filePath path to the CSV file
     * @return list of employees loaded from file
     * @throws IOException if file cannot be read
     */
    public static List<Employee> loadEmployeesFromFile(String filePath) throws IOException {
        List<Employee> employees = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean isFirstLine = true;
            
            while ((line = reader.readLine()) != null) {
                // Skip header line
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }
                
                try {
                    Employee employee = parseEmployeeFromCSV(line);
                    if (employee != null) {
                        employees.add(employee);
                    }
                } catch (Exception e) {
                    System.err.println("Error parsing line: " + line + " - " + e.getMessage());
                    // Continue processing other lines
                }
            }
        } catch (FileNotFoundException e) {
            throw new IOException("File not found: " + filePath, e);
        } catch (IOException e) {
            throw new IOException("Error reading file: " + filePath, e);
        }
        
        return employees;
    }
    
    /**
     * Save employees to CSV file
     * @param employees list of employees to save
     * @param filePath path to save the CSV file
     * @throws IOException if file cannot be written
     */
    public static void saveEmployeesToFile(List<Employee> employees, String filePath) throws IOException {
        // Do not overwrite the file with an empty dataset
        if (employees == null || employees.isEmpty()) {
            System.out.println("Warning: Attempted to save 0 employees. Skipping write to avoid emptying file: " + filePath);
            return;
        }

        // Create a backup before writing
        try {
            if (fileExists(filePath)) {
                String backupPath = filePath.replace(".csv", "_backup.csv");
                createBackup(filePath, backupPath);
            }
        } catch (IOException backupEx) {
            System.err.println("Warning: Could not create backup before saving: " + backupEx.getMessage());
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            // Write header
            writer.println("EmployeeType,EmployeeID,FirstName,LastName,Email,PhoneNumber," +
                          "Department,BaseSalary,PerformanceRating,AdditionalInfo1,AdditionalInfo2");
            
            // Write employee data
            for (Employee employee : employees) {
                writer.println(employeeToCSV(employee));
            }
        } catch (IOException e) {
            throw new IOException("Error writing to file: " + filePath, e);
        }
    }
    
    /**
     * Parse employee from CSV line
     * @param line CSV line
     * @return Employee object or null if parsing fails
     */
    private static Employee parseEmployeeFromCSV(String line) {
        try {
            String[] fields = line.split(CSV_SEPARATOR);
            
            if (fields.length < 8) {
                throw new IllegalArgumentException("Insufficient fields in CSV line");
            }
            
            String employeeType = fields[0].trim();
            String employeeId = fields[1].trim();
            String firstName = fields[2].trim();
            String lastName = fields[3].trim();
            String email = fields[4].trim();
            String phoneNumber = fields[5].trim();
            String department = fields[6].trim();
            double baseSalary = Double.parseDouble(fields[7].trim());
            int performanceRating = Integer.parseInt(fields[8].trim());
            
            // Create appropriate employee type
            switch (employeeType.toUpperCase()) {
                case "MANAGER":
                    if (fields.length >= 10) {
                        int teamSize = Integer.parseInt(fields[9].trim());
                        Manager manager = new Manager(employeeId, firstName, lastName, 
                                                    email, phoneNumber, department, baseSalary, teamSize);
                        manager.setPerformanceRating(performanceRating);
                        if (fields.length >= 11) {
                            double managementBonus = Double.parseDouble(fields[10].trim());
                            manager.setManagementBonus(managementBonus);
                        }
                        return manager;
                    }
                    break;
                    
                case "REGULAR":
                    if (fields.length >= 10) {
                        int yearsOfExperience = Integer.parseInt(fields[9].trim());
                        Regular regular = new Regular(employeeId, firstName, lastName, 
                                                    email, phoneNumber, department, baseSalary, yearsOfExperience);
                        regular.setPerformanceRating(performanceRating);
                        if (fields.length >= 11) {
                            double experienceBonus = Double.parseDouble(fields[10].trim());
                            regular.setExperienceBonus(experienceBonus);
                        }
                        return regular;
                    }
                    break;
                    
                case "INTERN":
                    if (fields.length >= 11) {
                        String university = fields[9].trim();
                        Date internshipEndDate = DATE_FORMAT.parse(fields[10].trim());
                        Intern intern = new Intern(employeeId, firstName, lastName, 
                                                  email, phoneNumber, department, university, internshipEndDate);
                        intern.setPerformanceRating(performanceRating);
                        if (fields.length >= 12) {
                            double stipend = Double.parseDouble(fields[11].trim());
                            intern.setStipend(stipend);
                        }
                        return intern;
                    }
                    break;
                    
                default:
                    throw new IllegalArgumentException("Unknown employee type: " + employeeType);
            }
            
        } catch (ParseException e) {
            throw new IllegalArgumentException("Error parsing date: " + e.getMessage());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Error parsing number: " + e.getMessage());
        }
        
        return null;
    }
    
    /**
     * Convert employee to CSV line
     * @param employee employee object
     * @return CSV line string
     */
    private static String employeeToCSV(Employee employee) {
        StringBuilder csv = new StringBuilder();
        
        csv.append(employee.getEmployeeType()).append(CSV_SEPARATOR);
        csv.append(employee.getEmployeeId()).append(CSV_SEPARATOR);
        csv.append(employee.getFirstName()).append(CSV_SEPARATOR);
        csv.append(employee.getLastName()).append(CSV_SEPARATOR);
        csv.append(employee.getEmail()).append(CSV_SEPARATOR);
        csv.append(employee.getPhoneNumber()).append(CSV_SEPARATOR);
        csv.append(employee.getDepartment()).append(CSV_SEPARATOR);
        csv.append(employee.getBaseSalary()).append(CSV_SEPARATOR);
        csv.append(employee.getPerformanceRating()).append(CSV_SEPARATOR);
        
        // Add type-specific information
        if (employee instanceof Manager) {
            Manager manager = (Manager) employee;
            csv.append(manager.getTeamSize()).append(CSV_SEPARATOR);
            csv.append(manager.getManagementBonus());
        } else if (employee instanceof Regular) {
            Regular regular = (Regular) employee;
            csv.append(regular.getYearsOfExperience()).append(CSV_SEPARATOR);
            csv.append(regular.getExperienceBonus());
        } else if (employee instanceof Intern) {
            Intern intern = (Intern) employee;
            csv.append(intern.getUniversity()).append(CSV_SEPARATOR);
            csv.append(DATE_FORMAT.format(intern.getInternshipEndDate())).append(CSV_SEPARATOR);
            csv.append(intern.getStipend());
        }
        
        return csv.toString();
    }
    
    /**
     * Load performance records from CSV file
     * @param filePath path to the CSV file
     * @return list of performance records
     * @throws IOException if file cannot be read
     */
    public static List<Performance> loadPerformanceFromFile(String filePath) throws IOException {
        List<Performance> performances = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean isFirstLine = true;
            
            while ((line = reader.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }
                
                try {
                    String[] fields = line.split(CSV_SEPARATOR);
                    if (fields.length >= 5) {
                        String employeeId = fields[0].trim();
                        int month = Integer.parseInt(fields[1].trim());
                        int year = Integer.parseInt(fields[2].trim());
                        int rating = Integer.parseInt(fields[3].trim());
                        String comments = fields[4].trim();
                        
                        Performance performance = new Performance(employeeId, month, year, rating, comments);
                        performances.add(performance);
                    }
                } catch (Exception e) {
                    System.err.println("Error parsing performance line: " + line + " - " + e.getMessage());
                }
            }
        }
        
        return performances;
    }
    
    /**
     * Save performance records to CSV file
     * @param performances list of performance records
     * @param filePath path to save the CSV file
     * @throws IOException if file cannot be written
     */
    public static void savePerformanceToFile(List<Performance> performances, String filePath) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            writer.println("EmployeeID,Month,Year,Rating,Comments");
            
            for (Performance performance : performances) {
                writer.println(performance.getEmployeeId() + CSV_SEPARATOR +
                             performance.getMonth() + CSV_SEPARATOR +
                             performance.getYear() + CSV_SEPARATOR +
                             performance.getRating() + CSV_SEPARATOR +
                             performance.getComments());
            }
        }
    }
    
    /**
     * Check if file exists
     * @param filePath path to check
     * @return true if file exists
     */
    public static boolean fileExists(String filePath) {
        return new File(filePath).exists();
    }
    
    /**
     * Create backup of existing file
     * @param originalPath original file path
     * @param backupPath backup file path
     * @throws IOException if backup cannot be created
     */
    public static void createBackup(String originalPath, String backupPath) throws IOException {
        try (FileInputStream fis = new FileInputStream(originalPath);
             FileOutputStream fos = new FileOutputStream(backupPath)) {
            
            byte[] buffer = new byte[1024];
            int length;
            while ((length = fis.read(buffer)) > 0) {
                fos.write(buffer, 0, length);
            }
        }
    }
    
    /**
     * Save performance records to default file
     * @param performances list of performance records
     * @throws IOException if file cannot be written
     */
    public void savePerformanceRecords(List<Performance> performances) throws IOException {
        savePerformanceToFile(performances, "data/performance_records.csv");
    }
    
    /**
     * Save salary records to default file
     * @param salaryRecords list of salary records
     * @throws IOException if file cannot be written
     */
    public void saveSalaryRecords(List<SalaryRecord> salaryRecords) throws IOException {
        saveSalaryToFile(salaryRecords, "data/salary_records.csv");
    }
    
    /**
     * Save salary records to CSV file
     * @param salaryRecords list of salary records
     * @param filePath path to save the CSV file
     * @throws IOException if file cannot be written
     */
    public static void saveSalaryToFile(List<SalaryRecord> salaryRecords, String filePath) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            writer.println("EmployeeID,Month,Year,BaseSalary,Bonus,Fine");
            
            for (SalaryRecord record : salaryRecords) {
                writer.println(record.getEmployeeId() + CSV_SEPARATOR +
                             record.getMonth() + CSV_SEPARATOR +
                             record.getYear() + CSV_SEPARATOR +
                             record.getBaseSalary() + CSV_SEPARATOR +
                             record.getBonus() + CSV_SEPARATOR +
                             record.getFine());
            }
        }
    }
}
