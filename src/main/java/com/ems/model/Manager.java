package com.ems.model;

/**
 * Manager class extends Employee and demonstrates inheritance.
 * Managers have additional attributes like team size and management bonus.
 * This class shows polymorphism through different salary calculation logic.
 */
public class Manager extends Employee {
    
    private int teamSize;
    private double managementBonus;
    
    /**
     * Constructor for Manager class
     * @param employeeId Unique identifier
     * @param firstName First name
     * @param lastName Last name
     * @param email Email address
     * @param phoneNumber Phone number
     * @param department Department
     * @param baseSalary Base salary
     * @param teamSize Number of team members managed
     */
    public Manager(String employeeId, String firstName, String lastName, 
                  String email, String phoneNumber, String department, 
                  double baseSalary, int teamSize) {
        super(employeeId, firstName, lastName, email, phoneNumber, department, baseSalary);
        this.teamSize = teamSize;
        this.managementBonus = 0.0;
    }
    
    /**
     * Override calculateSalary method to demonstrate polymorphism.
     * Managers get base salary plus management bonus plus performance bonus.
     * @return calculated total salary
     */
    @Override
    public double calculateSalary() {
        double performanceBonus = 0.0;
        
        // Performance-based bonus calculation
        switch (performanceRating) {
            case 5: // Excellent
                performanceBonus = baseSalary * 0.15;
                break;
            case 4: // Good
                performanceBonus = baseSalary * 0.10;
                break;
            case 3: // Average
                performanceBonus = baseSalary * 0.05;
                break;
            case 2: // Below Average
                performanceBonus = 0.0;
                break;
            case 1: // Poor
                performanceBonus = -baseSalary * 0.05; // Deduction
                break;
        }
        
        return baseSalary + managementBonus + performanceBonus;
    }
    
    /**
     * Override getEmployeeType method for polymorphism
     * @return "Manager"
     */
    @Override
    public String getEmployeeType() {
        return "Manager";
    }
    
    // Getters and Setters for Manager-specific attributes
    public int getTeamSize() {
        return teamSize;
    }
    
    public void setTeamSize(int teamSize) {
        if (teamSize >= 0) {
            this.teamSize = teamSize;
        } else {
            throw new IllegalArgumentException("Team size cannot be negative");
        }
    }
    
    public double getManagementBonus() {
        return managementBonus;
    }
    
    public void setManagementBonus(double managementBonus) {
        if (managementBonus >= 0) {
            this.managementBonus = managementBonus;
        } else {
            throw new IllegalArgumentException("Management bonus cannot be negative");
        }
    }
    
    /**
     * Enhanced toString method for Manager
     * @return formatted string with manager-specific details
     */
    @Override
    public String toString() {
        return super.toString() + String.format(", Team Size: %d, Management Bonus: $%.2f, Total Salary: $%.2f",
                                               teamSize, managementBonus, calculateSalary());
    }
}
