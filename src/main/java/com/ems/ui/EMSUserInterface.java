package com.ems.ui;

import com.ems.model.*;
import com.ems.service.EmployeeManagementSystem;
import java.util.*;

/**
 * EMSUserInterface class provides a text-based user interface for the
 * Employee Management System. This class demonstrates a clear, interactive,
 * and intuitive command-line interface with proper exception handling.
 */
public class EMSUserInterface {
    
    private EmployeeManagementSystem ems;
    private Scanner scanner;
    
    /**
     * Constructor for EMSUserInterface
     * @param ems EmployeeManagementSystem instance
     */
    public EMSUserInterface(EmployeeManagementSystem ems) {
        this.ems = ems;
        this.scanner = new Scanner(System.in);
    }
    
    /**
     * Main menu loop
     */
    public void start() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("    📝 EMPLOYEE MANAGEMENT SYSTEM");
        System.out.println("=".repeat(60));
        System.out.println();
        System.out.println("Welcome to the Employee Management System!");
        System.out.println("This interface provides all functionality through command-line menus.");
        System.out.println();
        System.out.println("💡 TIP: Start by loading existing records (Option 1) to see current data.");
        System.out.println();
        
        boolean running = true;
        while (running) {
            try {
                displayMainMenu();
                int choice = getIntInput("Please choose an option: ");
                
                switch (choice) {
                    case 1:
                        loadRecords();
                        break;
                    case 2:
                        addNewEmployee();
                        break;
                    case 3:
                        updateEmployeeInfo();
                        break;
                    case 4:
                        deleteEmployee();
                        break;
                    case 5:
                        queryEmployeeDetails();
                        break;
                    case 6:
                        exitSystem();
                        running = false;
                        break;
                    default:
                        System.out.println("\n❌ Invalid option. Please try again.");
                        System.out.println("Valid options are: 1, 2, 3, 4, 5, or 6");
                }
            } catch (Exception e) {
                System.err.println("\n❌ An error occurred: " + e.getMessage());
                System.out.println("Please try again.");
            }
        }
    }
    
    /**
     * Display the main menu
     */
    private void displayMainMenu() {
        System.out.println("\n" + "─".repeat(50));
        System.out.println("    📋 MAIN MENU");
        System.out.println("─".repeat(50));
        System.out.println();
        System.out.println("1. 📂 Load records from file");
        System.out.println("   └─ Access latest employee data");
        System.out.println();
        System.out.println("2. ➕ Add new employees");
        System.out.println("   └─ Create and save new employee records");
        System.out.println();
        System.out.println("3. ✏️  Update employee information");
        System.out.println("   └─ Modify existing employee details");
        System.out.println();
        System.out.println("4. 🗑️  Delete employee");
        System.out.println("   └─ Remove employee from system");
        System.out.println();
        System.out.println("5. 🔍 Query employee details");
        System.out.println("   └─ Search and view employee information");
        System.out.println();
        System.out.println("6. 🚪 Exit system");
        System.out.println("   └─ Save data and close application");
        System.out.println();
        System.out.println("─".repeat(50));
    }
    
    /**
     * Load records from file
     */
    private void loadRecords() {
        System.out.println("\n" + "─".repeat(40));
        System.out.println("    📂 LOADING EMPLOYEE RECORDS");
        System.out.println("─".repeat(40));
        System.out.println();
        
        System.out.println("🔄 Loading data from file...");
        ems.loadEmployeesFromFile();
        
        // Display system statistics
        Map<String, Object> stats = ems.getSystemStatistics();
        System.out.println("\n📊 SYSTEM STATISTICS:");
        System.out.println("─".repeat(25));
        System.out.println("👥 Total Employees: " + stats.get("Total Employees"));
        System.out.println("📈 Performance Records: " + stats.get("Total Performance Records"));
        System.out.println("💰 Salary Records: " + stats.get("Total Salary Records"));
        
        @SuppressWarnings("unchecked")
        Map<String, Integer> employeeTypes = (Map<String, Integer>) stats.get("Employee Type Distribution");
        if (employeeTypes != null && !employeeTypes.isEmpty()) {
            System.out.println("\n📋 EMPLOYEE TYPE DISTRIBUTION:");
            System.out.println("─".repeat(30));
            employeeTypes.forEach((type, count) -> {
                String icon = type.equals("Manager") ? "👔" : 
                             type.equals("Regular") ? "👤" : "🎓";
                System.out.println(icon + " " + type + ": " + count);
            });
        }
        
        System.out.println("\n✅ Records loaded successfully!");
        System.out.println("💡 You can now use other menu options to manage employees.");
    }
    
    /**
     * Add new employee
     */
    private void addNewEmployee() {
        System.out.println("\n--- Add New Employee ---");
        
        try {
            String employeeId = getStringInput("Enter Employee ID: ");
            
            // Check if employee already exists
            if (ems.findEmployeeById(employeeId) != null) {
                System.out.println("Employee with ID " + employeeId + " already exists!");
                return;
            }
            
            String firstName = getStringInput("Enter First Name: ");
            String lastName = getStringInput("Enter Last Name: ");
            String email = getStringInput("Enter Email: ");
            String phoneNumber = getStringInput("Enter Phone Number: ");
            String department = getStringInput("Enter Department: ");
            
            System.out.println("\nSelect Employee Type:");
            System.out.println("1. Manager");
            System.out.println("2. Regular Employee");
            System.out.println("3. Intern");
            
            int employeeType = getIntInput("Enter choice (1-3): ");
            
            Employee employee = null;
            
            switch (employeeType) {
                case 1: // Manager
                    double baseSalary = getDoubleInput("Enter Base Salary: ");
                    int teamSize = getIntInput("Enter Team Size: ");
                    employee = new Manager(employeeId, firstName, lastName, email, 
                                         phoneNumber, department, baseSalary, teamSize);
                    break;
                    
                case 2: // Regular
                    baseSalary = getDoubleInput("Enter Base Salary: ");
                    int yearsOfExperience = getIntInput("Enter Years of Experience: ");
                    employee = new Regular(employeeId, firstName, lastName, email, 
                                        phoneNumber, department, baseSalary, yearsOfExperience);
                    break;
                    
                case 3: // Intern
                    String university = getStringInput("Enter University: ");
                    System.out.println("Enter Internship End Date (YYYY-MM-DD): ");
                    String endDateStr = scanner.nextLine();
                    java.util.Date endDate = java.sql.Date.valueOf(endDateStr);
                    employee = new Intern(employeeId, firstName, lastName, email, 
                                        phoneNumber, department, university, endDate);
                    break;
                    
                default:
                    System.out.println("Invalid employee type!");
                    return;
            }
            
            if (employee != null) {
                ems.addEmployee(employee);
                ems.saveEmployeesToFile();
                System.out.println("Employee added and saved successfully!");
            }
            
        } catch (Exception e) {
            System.err.println("Error adding employee: " + e.getMessage());
        }
    }
    
    /**
     * Update employee information
     */
    private void updateEmployeeInfo() {
        System.out.println("\n--- Update Employee Information ---");
        
        try {
            String employeeId = getStringInput("Enter Employee ID to update: ");
            Employee employee = ems.findEmployeeById(employeeId);
            
            if (employee == null) {
                System.out.println("Employee not found!");
                return;
            }
            
            System.out.println("Current Employee Information:");
            displayEmployeeDetails(employee);
            
            System.out.println("\nWhat would you like to update?");
            System.out.println("1. Personal Details (Email, Phone)");
            System.out.println("2. Performance Rating");
            System.out.println("3. Salary Information");
            System.out.println("4. Issue Warning Letter");
            System.out.println("5. Issue Appreciation Letter");
            System.out.println("6. Award Bonus");
            System.out.println("7. Apply Fine");
            
            int updateChoice = getIntInput("Enter choice (1-7): ");
            
            switch (updateChoice) {
                case 1:
                    String newEmail = getStringInput("Enter new Email (or press Enter to keep current): ");
                    String newPhone = getStringInput("Enter new Phone (or press Enter to keep current): ");
                    if (!newEmail.trim().isEmpty()) employee.updatePersonalDetails(newEmail, employee.getPhoneNumber());
                    if (!newPhone.trim().isEmpty()) employee.updatePersonalDetails(employee.getEmail(), newPhone);
                    break;
                    
                case 2:
                    int newRating = getIntInput("Enter new Performance Rating (1-5): ");
                    employee.setPerformanceRating(newRating);
                    break;
                    
                case 3:
                    if (employee instanceof Manager) {
                        double managementBonus = getDoubleInput("Enter Management Bonus: ");
                        ((Manager) employee).setManagementBonus(managementBonus);
                    } else if (employee instanceof Regular) {
                        double experienceBonus = getDoubleInput("Enter Experience Bonus: ");
                        ((Regular) employee).setExperienceBonus(experienceBonus);
                    } else if (employee instanceof Intern) {
                        double stipend = getDoubleInput("Enter Stipend: ");
                        ((Intern) employee).setStipend(stipend);
                    }
                    break;
                    
                case 4:
                    ems.issueWarningLetter(employeeId);
                    break;
                    
                case 5:
                    ems.issueAppreciationLetter(employeeId);
                    break;
                    
                case 6:
                    double bonusAmount = getDoubleInput("Enter Bonus Amount: ");
                    ems.awardBonus(employeeId, bonusAmount);
                    break;
                    
                case 7:
                    double fineAmount = getDoubleInput("Enter Fine Amount: ");
                    ems.applyFine(employeeId, fineAmount);
                    break;
                    
                default:
                    System.out.println("Invalid choice!");
                    return;
            }
            
            ems.updateEmployee(employee);
            ems.saveEmployeesToFile();
            System.out.println("Employee information updated and saved successfully!");
            
        } catch (Exception e) {
            System.err.println("Error updating employee: " + e.getMessage());
        }
    }
    
    /**
     * Delete employee
     */
    private void deleteEmployee() {
        System.out.println("\n--- Delete Employee ---");
        
        try {
            String employeeId = getStringInput("Enter Employee ID to delete: ");
            Employee employee = ems.findEmployeeById(employeeId);
            
            if (employee == null) {
                System.out.println("Employee not found!");
                return;
            }
            
            System.out.println("Employee to be deleted:");
            displayEmployeeDetails(employee);
            
            String confirmation = getStringInput("Are you sure you want to delete this employee? (yes/no): ");
            if (confirmation.toLowerCase().equals("yes")) {
                ems.deleteEmployee(employeeId);
                ems.saveEmployeesToFile();
                System.out.println("Employee deleted and changes saved successfully!");
            } else {
                System.out.println("Deletion cancelled.");
            }
            
        } catch (Exception e) {
            System.err.println("Error deleting employee: " + e.getMessage());
        }
    }
    
    /**
     * Query employee details
     */
    private void queryEmployeeDetails() {
        System.out.println("\n--- Query Employee Details ---");
        
        try {
            System.out.println("Search Options:");
            System.out.println("1. Search by Employee ID");
            System.out.println("2. Search by Name");
            System.out.println("3. Search by Performance Rating");
            System.out.println("4. View All Employees");
            System.out.println("5. View Performance Records");
            System.out.println("6. View Salary Records");
            
            int searchChoice = getIntInput("Enter choice (1-6): ");
            
            switch (searchChoice) {
                case 1:
                    String employeeId = getStringInput("Enter Employee ID: ");
                    Employee employee = ems.findEmployeeById(employeeId);
                    if (employee != null) {
                        displayEmployeeDetails(employee);
                        displayPerformanceDetails(employeeId);
                        displaySalaryDetails(employeeId);
                    } else {
                        System.out.println("Employee not found!");
                    }
                    break;
                    
                case 2:
                    String name = getStringInput("Enter Name to search: ");
                    List<Employee> employeesByName = ems.findEmployeesByName(name);
                    if (!employeesByName.isEmpty()) {
                        System.out.println("Found " + employeesByName.size() + " employee(s):");
                        for (Employee emp : employeesByName) {
                            displayEmployeeDetails(emp);
                            System.out.println("---");
                        }
                    } else {
                        System.out.println("No employees found with that name!");
                    }
                    break;
                    
                case 3:
                    int rating = getIntInput("Enter Performance Rating (1-5): ");
                    List<Employee> employeesByRating = ems.findEmployeesByPerformance(rating);
                    if (!employeesByRating.isEmpty()) {
                        System.out.println("Found " + employeesByRating.size() + " employee(s) with rating " + rating + ":");
                        for (Employee emp : employeesByRating) {
                            displayEmployeeDetails(emp);
                            System.out.println("---");
                        }
                    } else {
                        System.out.println("No employees found with that performance rating!");
                    }
                    break;
                    
                case 4:
                    List<Employee> allEmployees = ems.getAllEmployees();
                    if (!allEmployees.isEmpty()) {
                        System.out.println("All Employees (" + allEmployees.size() + " total):");
                        for (Employee emp : allEmployees) {
                            displayEmployeeDetails(emp);
                            System.out.println("---");
                        }
                    } else {
                        System.out.println("No employees in the system!");
                    }
                    break;
                    
                case 5:
                    String empId = getStringInput("Enter Employee ID for performance records: ");
                    displayPerformanceDetails(empId);
                    break;
                    
                case 6:
                    String empId2 = getStringInput("Enter Employee ID for salary records: ");
                    displaySalaryDetails(empId2);
                    break;
                    
                default:
                    System.out.println("Invalid choice!");
            }
            
        } catch (Exception e) {
            System.err.println("Error querying employee details: " + e.getMessage());
        }
    }
    
    /**
     * Display employee details
     * @param employee employee to display
     */
    private void displayEmployeeDetails(Employee employee) {
        System.out.println("\nEmployee Details:");
        System.out.println("==================");
        System.out.println(employee.toString());
        System.out.println("Calculated Salary: $" + String.format("%.2f", employee.calculateSalary()));
    }
    
    /**
     * Display performance details for employee
     * @param employeeId employee ID
     */
    private void displayPerformanceDetails(String employeeId) {
        List<Performance> performances = ems.getPerformanceRecords(employeeId);
        if (!performances.isEmpty()) {
            System.out.println("\nPerformance Records:");
            System.out.println("===================");
            for (Performance perf : performances) {
                System.out.println(perf.toString());
            }
        } else {
            System.out.println("\nNo performance records found for this employee.");
        }
    }
    
    /**
     * Display salary details for employee
     * @param employeeId employee ID
     */
    private void displaySalaryDetails(String employeeId) {
        List<SalaryRecord> salaryRecords = ems.getSalaryRecords(employeeId);
        if (!salaryRecords.isEmpty()) {
            System.out.println("\nSalary Records:");
            System.out.println("===============");
            for (SalaryRecord sal : salaryRecords) {
                System.out.println(sal.toString());
            }
        } else {
            System.out.println("\nNo salary records found for this employee.");
        }
    }
    
    /**
     * Exit system
     */
    private void exitSystem() {
        System.out.println("\n" + "─".repeat(50));
        System.out.println("    🚪 EXITING SYSTEM");
        System.out.println("─".repeat(50));
        System.out.println();
        
        System.out.println("🔄 Processing pending requests...");
        ems.processEmployeeRequests();
        
        System.out.println("💾 Saving all data to file...");
        ems.saveEmployeesToFile();
        
        System.out.println("\n✅ All data saved successfully!");
        System.out.println();
        System.out.println("👋 Thank you for using the Employee Management System!");
        System.out.println("📝 Command Line Interface - Session Complete");
        System.out.println();
        System.out.println("=".repeat(50));
        System.out.println("    GOODBYE! 👋");
        System.out.println("=".repeat(50));
        
        scanner.close();
    }
    
    // Helper methods for input validation with exception handling
    
    /**
     * Get string input from user
     * @param prompt prompt message
     * @return user input string
     */
    private String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
    
    /**
     * Get integer input from user with exception handling
     * @param prompt prompt message
     * @return user input integer
     */
    private int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }
    
    /**
     * Get double input from user with exception handling
     * @param prompt prompt message
     * @return user input double
     */
    private double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }
}
