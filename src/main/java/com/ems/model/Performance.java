package com.ems.model;

/**
 * Performance class to track employee performance records.
 * This class demonstrates encapsulation by keeping performance data
 * private and providing controlled access through methods.
 */
public class Performance {
    
    private String employeeId;
    private int month;
    private int year;
    private int rating; // 1-5 scale
    private String comments;
    private String status; // EXCELLENT, GOOD, AVERAGE, POOR
    
    /**
     * Constructor for Performance class
     * @param employeeId Employee ID
     * @param month Month (1-12)
     * @param year Year
     * @param rating Performance rating (1-5)
     * @param comments Performance comments
     */
    public Performance(String employeeId, int month, int year, int rating, String comments) {
        this.employeeId = employeeId;
        this.month = month;
        this.year = year;
        this.rating = rating;
        this.comments = comments;
        this.status = determineStatus(rating);
    }
    
    /**
     * Determine status based on rating
     * @param rating performance rating
     * @return status string
     */
    private String determineStatus(int rating) {
        switch (rating) {
            case 5:
                return "EXCELLENT";
            case 4:
                return "GOOD";
            case 3:
                return "AVERAGE";
            case 2:
                return "POOR";
            case 1:
                return "POOR";
            default:
                return "UNKNOWN";
        }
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
    
    public int getRating() {
        return rating;
    }
    
    public void setRating(int rating) {
        if (rating >= 1 && rating <= 5) {
            this.rating = rating;
            this.status = determineStatus(rating);
        } else {
            throw new IllegalArgumentException("Rating must be between 1 and 5");
        }
    }
    
    public String getComments() {
        return comments;
    }
    
    public void setComments(String comments) {
        this.comments = comments;
    }
    
    public String getStatus() {
        return status;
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
     * Check if performance is excellent
     * @return true if rating is 5
     */
    public boolean isExcellent() {
        return rating == 5;
    }
    
    /**
     * Check if performance is poor
     * @return true if rating is 1 or 2
     */
    public boolean isPoor() {
        return rating <= 2;
    }
    
    /**
     * String representation of performance record
     * @return formatted string
     */
    @Override
    public String toString() {
        return String.format("Employee ID: %s, Period: %s, Rating: %d/5 (%s), Comments: %s",
                           employeeId, getFormattedDate(), rating, status, comments);
    }
    
    /**
     * Check if two performance records are equal
     * @param obj object to compare
     * @return true if same employee, month, and year
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Performance that = (Performance) obj;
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
