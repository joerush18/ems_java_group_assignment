package com.ems;

import com.ems.service.EmployeeManagementSystem;
import com.ems.ui.EMSUserInterface;
import com.ems.ui.EMSSwingUI;
import javax.swing.*;
import java.util.Scanner;

/**
 * Main application class for the Employee Management System.
 * Provides interface selection between GUI and Text-based UI.
 */
public class EMSApplication {
    
    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("    🏢 EMPLOYEE MANAGEMENT SYSTEM (EMS)");
        System.out.println("=".repeat(60));
        System.out.println();
        System.out.println("Welcome to the Enhanced Employee Management System!");
        System.out.println("Choose your preferred interface to get started.");
        System.out.println();
        
        // Create the Employee Management System
        String dataFilePath = "data/employee_data.csv";
        EmployeeManagementSystem ems = new EmployeeManagementSystem(dataFilePath);
        
        // Allow user to choose interface
        selectInterface(ems);
    }
    
    /**
     * Allow user to select between GUI and Text-based interface
     */
    private static void selectInterface(EmployeeManagementSystem ems) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("\n" + "=".repeat(50));
        System.out.println("    INTERFACE SELECTION");
        System.out.println("=".repeat(50));
        System.out.println();
        System.out.println("Please select your preferred interface:");
        System.out.println();
        System.out.println("1. 🖥️  Graphical Interface (GUI)");
        System.out.println("   └─ Modern, intuitive interface with visual components");
        System.out.println("   └─ Recommended for most users");
        System.out.println();
        System.out.println("2. 📝 Command Line Interface");
        System.out.println("   └─ Traditional command-line interface");
        System.out.println("   └─ Lightweight and fast");
        System.out.println();
        System.out.println("3. ❌ Exit Application");
        System.out.println();
        System.out.print("Enter your choice (1-3): ");
        
        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());
            
            switch (choice) {
                case 1:
                    System.out.println("\n🖥️  Starting Graphical Interface...");
                    System.out.println("Please wait while the GUI initializes...");
                    startGUI(ems);
                    break;
                case 2:
                    System.out.println("\n📝 Starting Command Line Interface...");
                    System.out.println("Switching to command-line mode...");
                    System.out.println();
                    startTextUI(ems);
                    break;
                case 3:
                    System.out.println("\n👋 Thank you for using the Employee Management System!");
                    System.out.println("Goodbye!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("\n❌ Invalid choice. Please run the program again.");
                    System.out.println("Valid options are: 1, 2, or 3");
                    System.exit(1);
            }
        } catch (NumberFormatException e) {
            System.out.println("\n❌ Invalid input. Please enter a number (1, 2, or 3).");
            System.out.println("Please run the program again.");
            System.exit(1);
        } finally {
            scanner.close();
        }
    }
    
    /**
     * Start the GUI interface
     */
    private static void startGUI(EmployeeManagementSystem ems) {
        try {
            // Set look and feel to system default
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("Could not set system look and feel: " + e.getMessage());
        }
        
        // Create and show GUI on Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            try {
                EMSSwingUI gui = new EMSSwingUI(ems);
                gui.showGUI();
            } catch (Exception e) {
                System.err.println("Error starting GUI: " + e.getMessage());
                e.printStackTrace();
                // Fallback to text interface
                System.out.println("Falling back to text-based interface...");
                startTextUI(ems);
            }
        });
    }
    
    /**
     * Start the Text-based UI
     */
    private static void startTextUI(EmployeeManagementSystem ems) {
        try {
            EMSUserInterface textUI = new EMSUserInterface(ems);
            textUI.start();
        } catch (Exception e) {
            System.err.println("Error starting text interface: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
