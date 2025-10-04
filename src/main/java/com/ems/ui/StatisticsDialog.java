package com.ems.ui;

import com.ems.service.EmployeeManagementSystem;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Map;

/**
 * Dialog for displaying comprehensive system statistics
 */
public class StatisticsDialog extends JDialog {
    
    private EmployeeManagementSystem ems;
    
    public StatisticsDialog(JFrame parent, EmployeeManagementSystem ems) {
        super(parent, "System Statistics", true);
        this.ems = ems;
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        pack();
        setLocationRelativeTo(parent);
        setSize(600, 500);
    }
    
    private void initializeComponents() {
        // Components will be created in setupLayout
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        JPanel mainPanel = new JPanel(new BorderLayout());
        
        // Statistics display panel
        JPanel statsPanel = new JPanel(new GridBagLayout());
        statsPanel.setBorder(BorderFactory.createTitledBorder("System Statistics"));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Get system statistics
        Map<String, Object> stats = ems.getSystemStatistics();
        
        // Basic statistics
        JLabel titleLabel = new JLabel("📊 SYSTEM OVERVIEW");
        titleLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 16));
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        statsPanel.add(titleLabel, gbc);
        
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        
        // Employee count
        gbc.gridx = 0; gbc.gridy = 1;
        statsPanel.add(new JLabel("👥 Total Employees:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1;
        statsPanel.add(new JLabel(String.valueOf(stats.get("Total Employees"))), gbc);
        
        // Performance records
        gbc.gridx = 0; gbc.gridy = 2;
        statsPanel.add(new JLabel("📈 Performance Records:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2;
        statsPanel.add(new JLabel(String.valueOf(stats.get("Total Performance Records"))), gbc);
        
        // Salary records
        gbc.gridx = 0; gbc.gridy = 3;
        statsPanel.add(new JLabel("💰 Salary Records:"), gbc);
        gbc.gridx = 1; gbc.gridy = 3;
        statsPanel.add(new JLabel(String.valueOf(stats.get("Total Salary Records"))), gbc);
        
        // Pending requests
        gbc.gridx = 0; gbc.gridy = 4;
        statsPanel.add(new JLabel("⏳ Pending Requests:"), gbc);
        gbc.gridx = 1; gbc.gridy = 4;
        statsPanel.add(new JLabel(String.valueOf(stats.get("Pending Requests"))), gbc);
        
        // Employee type distribution
        @SuppressWarnings("unchecked")
        Map<String, Integer> employeeTypes = (Map<String, Integer>) stats.get("Employee Type Distribution");
        
        int row = 6; // Initialize row counter
        
        if (employeeTypes != null && !employeeTypes.isEmpty()) {
            gbc.gridx = 0; gbc.gridy = 5;
            gbc.gridwidth = 2;
            gbc.anchor = GridBagConstraints.CENTER;
            statsPanel.add(new JLabel("📋 EMPLOYEE TYPE DISTRIBUTION"), gbc);
            
            gbc.gridwidth = 1;
            gbc.anchor = GridBagConstraints.WEST;
            
            for (Map.Entry<String, Integer> entry : employeeTypes.entrySet()) {
                String type = entry.getKey();
                int count = entry.getValue();
                String icon = getEmployeeTypeIcon(type);
                
                gbc.gridx = 0; gbc.gridy = row;
                statsPanel.add(new JLabel(icon + " " + type + ":"), gbc);
                gbc.gridx = 1; gbc.gridy = row;
                statsPanel.add(new JLabel(String.valueOf(count)), gbc);
                row++;
            }
        }
        
        // Performance analysis
        gbc.gridx = 0; gbc.gridy = row;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        statsPanel.add(new JLabel("⭐ PERFORMANCE ANALYSIS"), gbc);
        
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        row++;
        
        // Calculate performance statistics
        Map<String, Integer> performanceStats = calculatePerformanceStats();
        for (Map.Entry<String, Integer> entry : performanceStats.entrySet()) {
            gbc.gridx = 0; gbc.gridy = row;
            statsPanel.add(new JLabel(entry.getKey() + ":"), gbc);
            gbc.gridx = 1; gbc.gridy = row;
            statsPanel.add(new JLabel(String.valueOf(entry.getValue())), gbc);
            row++;
        }
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton refreshBtn = new JButton("🔄 Refresh Statistics");
        JButton closeBtn = new JButton("❌ Close");
        
        buttonPanel.add(refreshBtn);
        buttonPanel.add(closeBtn);
        
        mainPanel.add(new JScrollPane(statsPanel), BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel, BorderLayout.CENTER);
        
        // Store button references
        refreshBtn.setActionCommand("REFRESH");
        closeBtn.setActionCommand("CLOSE");
    }
    
    private void setupEventHandlers() {
        ActionListener buttonListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String command = e.getActionCommand();
                switch (command) {
                    case "REFRESH":
                        refreshStatistics();
                        break;
                    case "CLOSE":
                        dispose();
                        break;
                }
            }
        };
        
        // Add listeners to buttons
        Component[] components = getContentPane().getComponents();
        for (Component comp : components) {
            if (comp instanceof JPanel) {
                addListenersToPanel((JPanel) comp, buttonListener);
            }
        }
    }
    
    private void addListenersToPanel(JPanel panel, ActionListener listener) {
        for (Component comp : panel.getComponents()) {
            if (comp instanceof JButton) {
                ((JButton) comp).addActionListener(listener);
            } else if (comp instanceof JPanel) {
                addListenersToPanel((JPanel) comp, listener);
            }
        }
    }
    
    private String getEmployeeTypeIcon(String type) {
        switch (type) {
            case "Manager": return "👔";
            case "Regular": return "👤";
            case "Intern": return "🎓";
            default: return "👤";
        }
    }
    
    private Map<String, Integer> calculatePerformanceStats() {
        Map<String, Integer> stats = new java.util.HashMap<>();
        
        int excellent = 0, good = 0, average = 0, belowAverage = 0, poor = 0;
        
        for (com.ems.model.Employee emp : ems.getAllEmployees()) {
            int rating = emp.getPerformanceRating();
            switch (rating) {
                case 5: excellent++; break;
                case 4: good++; break;
                case 3: average++; break;
                case 2: belowAverage++; break;
                case 1: poor++; break;
            }
        }
        
        stats.put("⭐ Excellent (5)", excellent);
        stats.put("👍 Good (4)", good);
        stats.put("😐 Average (3)", average);
        stats.put("👎 Below Average (2)", belowAverage);
        stats.put("❌ Poor (1)", poor);
        
        return stats;
    }
    
    private void refreshStatistics() {
        // Close and reopen dialog to refresh
        dispose();
        StatisticsDialog newDialog = new StatisticsDialog((JFrame) getParent(), ems);
        newDialog.setVisible(true);
    }
}
