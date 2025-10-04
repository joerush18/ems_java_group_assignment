package com.ems.ui;

import com.ems.model.Employee;
import com.ems.service.EmployeeManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Map;

/**
 * Dialog for comprehensive system operations and maintenance
 */
public class CompleteSystemDialog extends JDialog {
    private EmployeeManagementSystem ems;
    private JTextArea logArea;
    private JButton processRequestsBtn;
    private JButton saveAllBtn;
    private JButton generateReportBtn;
    private JButton cleanupBtn;
    private JButton closeBtn;
    private boolean systemUpdated = false;
    
    public CompleteSystemDialog(JFrame parent, EmployeeManagementSystem ems) {
        super(parent, "Complete System Operations", true);
        this.ems = ems;
        
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        generateSystemReport();
        
        setSize(700, 500);
        setLocationRelativeTo(parent);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }
    
    private void initializeComponents() {
        // Log area
        logArea = new JTextArea(20, 60);
        logArea.setEditable(false);
        logArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        logArea.setBackground(new Color(248, 249, 250));
        logArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Buttons
        processRequestsBtn = new JButton("⚙️ Process All Requests");
        saveAllBtn = new JButton("💾 Save All Data");
        generateReportBtn = new JButton("📊 Generate Report");
        cleanupBtn = new JButton("🧹 System Cleanup");
        closeBtn = new JButton("❌ Close");
        
        // Style buttons
        processRequestsBtn.setPreferredSize(new Dimension(180, 35));
        saveAllBtn.setPreferredSize(new Dimension(150, 35));
        generateReportBtn.setPreferredSize(new Dimension(150, 35));
        cleanupBtn.setPreferredSize(new Dimension(150, 35));
        closeBtn.setPreferredSize(new Dimension(100, 35));
        
        processRequestsBtn.setBackground(new Color(40, 167, 69));
        processRequestsBtn.setForeground(Color.WHITE);
        saveAllBtn.setBackground(new Color(0, 123, 255));
        saveAllBtn.setForeground(Color.WHITE);
        generateReportBtn.setBackground(new Color(255, 193, 7));
        generateReportBtn.setForeground(Color.BLACK);
        cleanupBtn.setBackground(new Color(108, 117, 125));
        cleanupBtn.setForeground(Color.WHITE);
        
        // Remove focus painting
        for (JButton btn : new JButton[]{processRequestsBtn, saveAllBtn, generateReportBtn, cleanupBtn, closeBtn}) {
            btn.setFocusPainted(false);
        }
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Header panel
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        headerPanel.setBackground(new Color(248, 249, 250));
        
        JLabel titleLabel = new JLabel("⚙️ Complete System Operations");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setForeground(new Color(0, 123, 255));
        headerPanel.add(titleLabel);
        
        // Log panel
        JPanel logPanel = new JPanel(new BorderLayout());
        logPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JScrollPane scrollPane = new JScrollPane(logArea);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        logPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        buttonPanel.add(processRequestsBtn);
        buttonPanel.add(saveAllBtn);
        buttonPanel.add(generateReportBtn);
        buttonPanel.add(cleanupBtn);
        buttonPanel.add(closeBtn);
        
        // Add components
        add(headerPanel, BorderLayout.NORTH);
        add(logPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private void setupEventHandlers() {
        processRequestsBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                processAllRequests();
            }
        });
        
        saveAllBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveAllData();
            }
        });
        
        generateReportBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                generateSystemReport();
            }
        });
        
        cleanupBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performSystemCleanup();
            }
        });
        
        closeBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }
    
    private void logMessage(String message) {
        logArea.append(message + "\n");
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }
    
    private void processAllRequests() {
        logMessage("\n" + "=".repeat(50));
        logMessage("⚙️ PROCESSING ALL EMPLOYEE REQUESTS");
        logMessage("=".repeat(50));
        
        try {
            int initialCount = ems.getPendingRequestsCount();
            logMessage("📋 Initial pending requests: " + initialCount);
            
            if (initialCount > 0) {
                ems.processEmployeeRequests();
                int remainingCount = ems.getPendingRequestsCount();
                int processedCount = initialCount - remainingCount;
                
                logMessage("✅ Successfully processed: " + processedCount + " requests");
                logMessage("📋 Remaining requests: " + remainingCount);
                systemUpdated = true;
            } else {
                logMessage("ℹ️ No pending requests to process");
            }
            
        } catch (Exception e) {
            logMessage("❌ Error processing requests: " + e.getMessage());
        }
        
        logMessage("✅ Request processing completed\n");
    }
    
    private void saveAllData() {
        logMessage("\n" + "=".repeat(50));
        logMessage("💾 SAVING ALL SYSTEM DATA");
        logMessage("=".repeat(50));
        
        try {
            // Save employees
            ems.saveEmployeesToFile();
            logMessage("✅ Employee data saved successfully");
            
            // Save performance records
            ems.savePerformanceRecords();
            logMessage("✅ Performance records saved successfully");
            
            // Save salary records
            ems.saveSalaryRecords();
            logMessage("✅ Salary records saved successfully");
            
            systemUpdated = true;
            logMessage("🎉 All data saved successfully!");
            
        } catch (Exception e) {
            logMessage("❌ Error saving data: " + e.getMessage());
        }
        
        logMessage("✅ Data saving completed\n");
    }
    
    private void generateSystemReport() {
        logMessage("\n" + "=".repeat(50));
        logMessage("📊 GENERATING SYSTEM REPORT");
        logMessage("=".repeat(50));
        
        try {
            // Get system statistics
            Map<String, Object> stats = ems.getSystemStatistics();
            
            logMessage("📈 SYSTEM STATISTICS:");
            logMessage("├─ Total Employees: " + stats.get("Total Employees"));
            logMessage("├─ Performance Records: " + stats.get("Total Performance Records"));
            logMessage("├─ Salary Records: " + stats.get("Total Salary Records"));
            logMessage("└─ Pending Requests: " + stats.get("Pending Requests"));
            
            // Employee type distribution
            @SuppressWarnings("unchecked")
            Map<String, Integer> employeeTypes = (Map<String, Integer>) stats.get("Employee Type Distribution");
            if (employeeTypes != null && !employeeTypes.isEmpty()) {
                logMessage("\n👥 EMPLOYEE TYPE DISTRIBUTION:");
                for (Map.Entry<String, Integer> entry : employeeTypes.entrySet()) {
                    logMessage("├─ " + entry.getKey() + ": " + entry.getValue());
                }
            }
            
            // Performance analysis
            Map<String, Integer> performanceStats = calculatePerformanceStats();
            if (!performanceStats.isEmpty()) {
                logMessage("\n⭐ PERFORMANCE ANALYSIS:");
                for (Map.Entry<String, Integer> entry : performanceStats.entrySet()) {
                    logMessage("├─ " + entry.getKey() + ": " + entry.getValue());
                }
            }
            
            logMessage("\n📅 Report generated at: " + java.time.LocalDateTime.now());
            
        } catch (Exception e) {
            logMessage("❌ Error generating report: " + e.getMessage());
        }
        
        logMessage("✅ Report generation completed\n");
    }
    
    private void performSystemCleanup() {
        logMessage("\n" + "=".repeat(50));
        logMessage("🧹 PERFORMING SYSTEM CLEANUP");
        logMessage("=".repeat(50));
        
        try {
            // Clean up orphaned records
            int cleanedRecords = ems.cleanupOrphanedRecords();
            logMessage("🗑️ Cleaned up orphaned records: " + cleanedRecords);
            
            // Validate data integrity
            boolean isValid = ems.validateDataIntegrity();
            logMessage("✅ Data integrity check: " + (isValid ? "PASSED" : "FAILED"));
            
            // Optimize data structures
            ems.optimizeDataStructures();
            logMessage("⚡ Data structures optimized");
            
            systemUpdated = true;
            logMessage("🎉 System cleanup completed successfully!");
            
        } catch (Exception e) {
            logMessage("❌ Error during cleanup: " + e.getMessage());
        }
        
        logMessage("✅ System cleanup completed\n");
    }
    
    private Map<String, Integer> calculatePerformanceStats() {
        try {
            List<Employee> employees = ems.getAllEmployees();
            Map<String, Integer> stats = new java.util.HashMap<>();
            
            int excellent = 0, good = 0, average = 0, poor = 0;
            
            for (Employee emp : employees) {
                try {
                    double avgRating = ems.getAveragePerformanceRating(emp.getEmployeeId());
                    if (avgRating >= 4.5) excellent++;
                    else if (avgRating >= 3.5) good++;
                    else if (avgRating >= 2.5) average++;
                    else poor++;
                } catch (Exception e) {
                    // Employee has no performance records
                }
            }
            
            stats.put("Excellent (4.5+)", excellent);
            stats.put("Good (3.5-4.4)", good);
            stats.put("Average (2.5-3.4)", average);
            stats.put("Poor (<2.5)", poor);
            
            return stats;
        } catch (Exception e) {
            return new java.util.HashMap<>();
        }
    }
    
    public boolean isSystemUpdated() {
        return systemUpdated;
    }
}
