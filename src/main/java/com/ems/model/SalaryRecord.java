package com.ems.model;

/**
 * SalaryRecord class to track employee salary details.
 * This class demonstrates encapsulation and handles salary calculations
 * including bonuses, fines, and final salary computation.
 */
public class SalaryRecord {
    
    private String employeeId;
    private int month;
    private int year;
    private double baseSalary;
    private double bonus;
    private double fine;
    private double finalSalary;
    private String status; // PENDING, APPROVED, PAID
    
    /**
     * Constructor for SalaryRecord class
     * @param employeeId Employee ID
     * @param month Month (1-12)
     * @param year Year
     * @param baseSalary Base salary amount
     * @param bonus Bonus amount
     * @param fine Fine amount
     */
    public SalaryRecord(String employeeId, int month, int year, 
                       double baseSalary, double bonus, double fine) {
        this.employeeId = employeeId;
        this.month = month;
        this.year = year;
        this.baseSalary = baseSalary;
        this.bonus = bonus;
        this.fine = fine;
        this.status = "PENDING";
        calculateFinalSalary();
    }
    
    // Getters and Setters
    public String getEmployeeId() {
        return employeeId;
    }
    
    public int getMonth() {
        return month;
    }
    
    public void setMonth(int month) {
        if (month >= 1 && month <= 12) {
            this.month = month;
        } else {
            throw new IllegalArgumentException("Month must be between 1 and 12");
        }
    }
    
    public int getYear() {
        return year;
    }
    
    public void setYear(int year) {
        if (year > 0) {
            this.year = year;
        } else {
            throw new IllegalArgumentException("Year must be positive");
        }
    }
    
    public double getBaseSalary() {
        return baseSalary;
    }
    
    public void setBaseSalary(double baseSalary) {
        if (baseSalary >= 0) {
            this.baseSalary = baseSalary;
            calculateFinalSalary();
        } else {
            throw new IllegalArgumentException("Base salary cannot be negative");
        }
    }
    
    public double getBonus() {
        return bonus;
    }
    
    public void setBonus(double bonus) {
        if (bonus >= 0) {
            this.bonus = bonus;
            calculateFinalSalary();
        } else {
            throw new IllegalArgumentException("Bonus cannot be negative");
        }
    }
    
    public double getFine() {
        return fine;
    }
    
    public void setFine(double fine) {
        if (fine >= 0) {
            this.fine = fine;
            calculateFinalSalary();
        } else {
            throw new IllegalArgumentException("Fine cannot be negative");
        }
    }
    
    public double getFinalSalary() {
        return finalSalary;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        if (status != null && (status.equals("PENDING") || status.equals("APPROVED") || status.equals("PAID"))) {
            this.status = status;
        } else {
            throw new IllegalArgumentException("Status must be PENDING, APPROVED, or PAID");
        }
    }
    
    /**
     * Calculate final salary based on base salary, bonus, and fine
     */
    public void calculateFinalSalary() {
        this.finalSalary = baseSalary + bonus - fine;
        if (finalSalary < 0) {
            finalSalary = 0; // Ensure salary doesn't go negative
        }
    }
    
    /**
     * Add bonus amount to existing bonus
     * @param additionalBonus amount to add
     */
    public void addBonus(double additionalBonus) {
        if (additionalBonus > 0) {
            this.bonus += additionalBonus;
            calculateFinalSalary();
        }
    }
    
    /**
     * Add fine amount to existing fine
     * @param additionalFine amount to add
     */
    public void addFine(double additionalFine) {
        if (additionalFine > 0) {
            this.fine += additionalFine;
            calculateFinalSalary();
        }
    }
    
    /**
     * Get formatted date string
     * @return formatted month/year string
     */
    public String getFormattedDate() {
        String[] monthNames = {"", "January", "February", "March", "April", "May", "June",
                              "July", "August", "September", "October", "November", "December"};
        return monthNames[month] + " " + year;
    }
    
    /**
     * Check if salary record is approved
     * @return true if status is APPROVED or PAID
     */
    public boolean isApproved() {
        return status.equals("APPROVED") || status.equals("PAID");
    }
    
    /**
     * Check if salary record is paid
     * @return true if status is PAID
     */
    public boolean isPaid() {
        return status.equals("PAID");
    }
    
    /**
     * Get net amount (final salary)
     * @return net salary amount
     */
    public double getNetAmount() {
        return finalSalary;
    }
    
    /**
     * String representation of salary record
     * @return formatted string
     */
    @Override
    public String toString() {
        return String.format("Employee ID: %s, Period: %s, Base: $%.2f, Bonus: $%.2f, " +
                           "Fine: $%.2f, Final: $%.2f, Status: %s",
                           employeeId, getFormattedDate(), baseSalary, bonus, fine, finalSalary, status);
    }
    
    /**
     * Check if two salary records are equal
     * @param obj object to compare
     * @return true if same employee, month, and year
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        SalaryRecord that = (SalaryRecord) obj;
        return employeeId.equals(that.employeeId) && 
               month == that.month && 
               year == that.year;
    }
    
    /**
     * Hash code based on employee ID, month, and year
     * @return hash code
     */
    @Override
    public int hashCode() {
        return employeeId.hashCode() + month * 31 + year * 31 * 31;
    }
}
