package com.ems.model;

import java.util.Date;

/**
 * Intern class extends Employee and demonstrates inheritance.
 * Interns have university affiliation and internship end date.
 * This class shows polymorphism through different salary calculation logic.
 */
public class Intern extends Employee {
    
    private String university;
    private Date internshipEndDate;
    private double stipend;
    
    /**
     * Constructor for Intern class
     * @param employeeId Unique identifier
     * @param firstName First name
     * @param lastName Last name
     * @param email Email address
     * @param phoneNumber Phone number
     * @param department Department
     * @param university University name
     * @param internshipEndDate End date of internship
     */
    public Intern(String employeeId, String firstName, String lastName, 
                 String email, String phoneNumber, String department, 
                 String university, Date internshipEndDate) {
        super(employeeId, firstName, lastName, email, phoneNumber, department, 0.0); // Interns have no base salary
        this.university = university;
        this.internshipEndDate = internshipEndDate;
        this.stipend = 0.0;
    }
    
    /**
     * Override calculateSalary method to demonstrate polymorphism.
     * Interns receive stipend instead of salary, with performance-based adjustments.
     * @return calculated stipend amount
     */
    @Override
    public double calculateSalary() {
        double performanceAdjustment = 0.0;
        
        // Performance-based stipend adjustment
        switch (performanceRating) {
            case 5: // Excellent
                performanceAdjustment = stipend * 0.20; // 20% bonus
                break;
            case 4: // Good
                performanceAdjustment = stipend * 0.10; // 10% bonus
                break;
            case 3: // Average
                performanceAdjustment = 0.0; // No adjustment
                break;
            case 2: // Below Average
                performanceAdjustment = -stipend * 0.10; // 10% reduction
                break;
            case 1: // Poor
                performanceAdjustment = -stipend * 0.20; // 20% reduction
                break;
        }
        
        return stipend + performanceAdjustment;
    }
    
    /**
     * Override getEmployeeType method for polymorphism
     * @return "Intern"
     */
    @Override
    public String getEmployeeType() {
        return "Intern";
    }
    
    // Getters and Setters for Intern-specific attributes
    public String getUniversity() {
        return university;
    }
    
    public void setUniversity(String university) {
        if (university != null && !university.trim().isEmpty()) {
            this.university = university;
        } else {
            throw new IllegalArgumentException("University cannot be null or empty");
        }
    }
    
    public Date getInternshipEndDate() {
        return internshipEndDate;
    }
    
    public void setInternshipEndDate(Date internshipEndDate) {
        if (internshipEndDate != null) {
            this.internshipEndDate = internshipEndDate;
        } else {
            throw new IllegalArgumentException("Internship end date cannot be null");
        }
    }
    
    public double getStipend() {
        return stipend;
    }
    
    public void setStipend(double stipend) {
        if (stipend >= 0) {
            this.stipend = stipend;
        } else {
            throw new IllegalArgumentException("Stipend cannot be negative");
        }
    }
    
    /**
     * Check if internship is still active
     * @return true if internship hasn't ended
     */
    public boolean isInternshipActive() {
        return internshipEndDate.after(new Date());
    }
    
    /**
     * Get days remaining in internship
     * @return number of days remaining
     */
    public long getDaysRemaining() {
        long diffInMillies = internshipEndDate.getTime() - new Date().getTime();
        return diffInMillies / (24 * 60 * 60 * 1000);
    }
    
    /**
     * Enhanced toString method for Intern
     * @return formatted string with intern-specific details
     */
    @Override
    public String toString() {
        return super.toString() + String.format(", University: %s, Internship End Date: %s, " +
                                               "Stipend: $%.2f, Total Stipend: $%.2f, Days Remaining: %d",
                                               university, internshipEndDate.toString(), 
                                               stipend, calculateSalary(), getDaysRemaining());
    }
}
