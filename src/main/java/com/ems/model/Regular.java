package com.ems.model;

/**
 * Regular class extends Employee and demonstrates inheritance.
 * Regular employees have years of experience and experience-based bonuses.
 * This class shows polymorphism through different salary calculation logic.
 */
public class Regular extends Employee {
    
    private int yearsOfExperience;
    private double experienceBonus;
    
    /**
     * Constructor for Regular class
     * @param employeeId Unique identifier
     * @param firstName First name
     * @param lastName Last name
     * @param email Email address
     * @param phoneNumber Phone number
     * @param department Department
     * @param baseSalary Base salary
     * @param yearsOfExperience Years of work experience
     */
    public Regular(String employeeId, String firstName, String lastName, 
                  String email, String phoneNumber, String department, 
                  double baseSalary, int yearsOfExperience) {
        super(employeeId, firstName, lastName, email, phoneNumber, department, baseSalary);
        this.yearsOfExperience = yearsOfExperience;
        this.experienceBonus = 0.0;
    }
    
    /**
     * Override calculateSalary method to demonstrate polymorphism.
     * Regular employees get base salary plus experience bonus plus performance bonus.
     * @return calculated total salary
     */
    @Override
    public double calculateSalary() {
        double performanceBonus = 0.0;
        
        // Performance-based bonus calculation
        switch (performanceRating) {
            case 5: // Excellent
                performanceBonus = baseSalary * 0.12;
                break;
            case 4: // Good
                performanceBonus = baseSalary * 0.08;
                break;
            case 3: // Average
                performanceBonus = baseSalary * 0.04;
                break;
            case 2: // Below Average
                performanceBonus = 0.0;
                break;
            case 1: // Poor
                performanceBonus = -baseSalary * 0.03; // Deduction
                break;
        }
        
        return baseSalary + experienceBonus + performanceBonus;
    }
    
    /**
     * Override getEmployeeType method for polymorphism
     * @return "Regular"
     */
    @Override
    public String getEmployeeType() {
        return "Regular";
    }
    
    // Getters and Setters for Regular-specific attributes
    public int getYearsOfExperience() {
        return yearsOfExperience;
    }
    
    public void setYearsOfExperience(int yearsOfExperience) {
        if (yearsOfExperience >= 0) {
            this.yearsOfExperience = yearsOfExperience;
        } else {
            throw new IllegalArgumentException("Years of experience cannot be negative");
        }
    }
    
    public double getExperienceBonus() {
        return experienceBonus;
    }
    
    public void setExperienceBonus(double experienceBonus) {
        if (experienceBonus >= 0) {
            this.experienceBonus = experienceBonus;
        } else {
            throw new IllegalArgumentException("Experience bonus cannot be negative");
        }
    }
    
    /**
     * Method to calculate experience bonus based on years of experience
     */
    public void calculateExperienceBonus() {
        if (yearsOfExperience >= 10) {
            experienceBonus = baseSalary * 0.15; // 15% for 10+ years
        } else if (yearsOfExperience >= 5) {
            experienceBonus = baseSalary * 0.10; // 10% for 5-9 years
        } else if (yearsOfExperience >= 2) {
            experienceBonus = baseSalary * 0.05; // 5% for 2-4 years
        } else {
            experienceBonus = 0.0; // No bonus for less than 2 years
        }
    }
    
    /**
     * Enhanced toString method for Regular employee
     * @return formatted string with regular employee-specific details
     */
    @Override
    public String toString() {
        return super.toString() + String.format(", Years of Experience: %d, Experience Bonus: $%.2f, Total Salary: $%.2f",
                                               yearsOfExperience, experienceBonus, calculateSalary());
    }
}
