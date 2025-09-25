package com.ems;

import com.ems.service.EmployeeManagementSystem;
import com.ems.ui.EMSUserInterface;
// Application entrypoint (CLI only)

/**
 * Main application class for the Employee Management System.
 * Starts Text-based UI.
 */
public class EMSApplication {
    
    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("    Employee Management System (EMS)");
        System.out.println("==========================================");
        
        // Create the Employee Management System
        String dataFilePath = "data/employee_data.csv";
        EmployeeManagementSystem ems = new EmployeeManagementSystem(dataFilePath);
        
        // Start Text-based UI
        startTextUI(ems);
    }
    
    // UI selection method removed (CLI only)
    
    private static void startTextUI(EmployeeManagementSystem ems) {
        try {
            EMSUserInterface textUI = new EMSUserInterface(ems);
            textUI.start();
        } catch (Exception e) {
            System.err.println("Error starting text interface: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    // GUI start method removed (CLI only)
}
