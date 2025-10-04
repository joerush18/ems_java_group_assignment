package com.ems.ui;

import com.ems.model.*;
import com.ems.service.EmployeeManagementSystem;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * Dialog for managing performance records
 */
public class PerformanceDialog extends JDialog {
    
    private EmployeeManagementSystem ems;
    private String employeeId;
    private JFrame parent;
    private JTable performanceTable;
    private DefaultTableModel tableModel;
    
    public PerformanceDialog(JFrame parent, EmployeeManagementSystem ems, String employeeId) {
        super(parent, "Performance Records - " + employeeId, true);
        this.parent = parent;
        this.ems = ems;
        this.employeeId = employeeId;
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        loadPerformanceData();
        pack();
        setLocationRelativeTo(parent);
    }
    
    private void initializeComponents() {
        String[] columnNames = {"Month", "Year", "Rating", "Comments"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        performanceTable = new JTable(tableModel);
        performanceTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Table panel
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.add(new JScrollPane(performanceTable), BorderLayout.CENTER);
        tablePanel.setBorder(BorderFactory.createTitledBorder("Performance Records"));
        
        // Add new record panel
        JPanel addPanel = new JPanel(new GridLayout(0, 2, 5, 5));
        addPanel.setBorder(BorderFactory.createTitledBorder("Add New Performance Record"));
        
        JTextField monthField = new JTextField(10);
        JTextField yearField = new JTextField(10);
        JTextField ratingField = new JTextField(10);
        JTextField commentsField = new JTextField(20);
        
        addPanel.add(new JLabel("Month (1-12):"));
        addPanel.add(monthField);
        addPanel.add(new JLabel("Year:"));
        addPanel.add(yearField);
        addPanel.add(new JLabel("Rating (1-5):"));
        addPanel.add(ratingField);
        addPanel.add(new JLabel("Comments:"));
        addPanel.add(commentsField);
        
        JButton addButton = new JButton("Add Record");
        JButton warningButton = new JButton("⚠️ Issue Warning Letter");
        JButton appreciationButton = new JButton("🏆 Issue Appreciation Letter");
        JButton closeButton = new JButton("Close");
        
        // Style buttons
        warningButton.setBackground(new Color(220, 53, 69));
        warningButton.setForeground(Color.WHITE);
        warningButton.setFocusPainted(false);
        
        appreciationButton.setBackground(new Color(40, 167, 69));
        appreciationButton.setForeground(Color.WHITE);
        appreciationButton.setFocusPainted(false);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(addButton);
        buttonPanel.add(warningButton);
        buttonPanel.add(appreciationButton);
        buttonPanel.add(closeButton);
        
        addPanel.add(new JLabel(""));
        addPanel.add(buttonPanel);
        
        // Main layout
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(tablePanel, BorderLayout.CENTER);
        mainPanel.add(addPanel, BorderLayout.SOUTH);
        
        add(mainPanel, BorderLayout.CENTER);
        
        // Store references for event handling
        addButton.setActionCommand("ADD");
        warningButton.setActionCommand("WARNING");
        appreciationButton.setActionCommand("APPRECIATION");
        closeButton.setActionCommand("CLOSE");
        
        // Store field references
        addButton.putClientProperty("monthField", monthField);
        addButton.putClientProperty("yearField", yearField);
        addButton.putClientProperty("ratingField", ratingField);
        addButton.putClientProperty("commentsField", commentsField);
    }
    
    private void setupEventHandlers() {
        ActionListener buttonListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String command = e.getActionCommand();
                if ("ADD".equals(command)) {
                    addPerformanceRecord(e);
                } else if ("WARNING".equals(command)) {
                    issueWarningLetter();
                } else if ("APPRECIATION".equals(command)) {
                    issueAppreciationLetter();
                } else if ("CLOSE".equals(command)) {
                    dispose();
                }
            }
        };
        
        // Find and add listeners to buttons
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
    
    private void loadPerformanceData() {
        tableModel.setRowCount(0);
        
        List<Performance> performances = ems.getPerformanceRecords(employeeId);
        for (Performance perf : performances) {
            Object[] row = {
                perf.getMonth(),
                perf.getYear(),
                perf.getRating(),
                perf.getComments()
            };
            tableModel.addRow(row);
        }
    }
    
    private void addPerformanceRecord(ActionEvent e) {
        try {
            JButton button = (JButton) e.getSource();
            JTextField monthField = (JTextField) button.getClientProperty("monthField");
            JTextField yearField = (JTextField) button.getClientProperty("yearField");
            JTextField ratingField = (JTextField) button.getClientProperty("ratingField");
            JTextField commentsField = (JTextField) button.getClientProperty("commentsField");
            
            int month = Integer.parseInt(monthField.getText().trim());
            int year = Integer.parseInt(yearField.getText().trim());
            int rating = Integer.parseInt(ratingField.getText().trim());
            String comments = commentsField.getText().trim();
            
            if (month < 1 || month > 12) {
                JOptionPane.showMessageDialog(this, "Month must be between 1 and 12!", 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (rating < 1 || rating > 5) {
                JOptionPane.showMessageDialog(this, "Rating must be between 1 and 5!", 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Performance performance = new Performance(employeeId, month, year, rating, comments);
            ems.addPerformanceRecord(performance);
            ems.saveEmployeesToFile();
            
            // Clear fields
            monthField.setText("");
            yearField.setText("");
            ratingField.setText("");
            commentsField.setText("");
            
            // Refresh table
            loadPerformanceData();
            
            JOptionPane.showMessageDialog(this, "Performance record added successfully!", 
                "Success", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numeric values!", 
                "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error adding performance record: " + ex.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Issue a warning letter for poor performance
     */
    private void issueWarningLetter() {
        try {
            Employee employee = ems.findEmployeeById(employeeId);
            if (employee == null) {
                JOptionPane.showMessageDialog(this, "Employee not found!", 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Get average performance rating
            double avgRating = ems.getAveragePerformanceRating(employeeId);
            
            if (avgRating >= 3.0) {
                JOptionPane.showMessageDialog(this, 
                    "Employee's average performance rating (" + String.format("%.1f", avgRating) + 
                    ") does not warrant a warning letter.\nWarning letters are typically issued for ratings below 3.0.", 
                    "Warning Letter Not Recommended", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // Show warning letter dialog
            WarningLetterDialog dialog = new WarningLetterDialog(parent, employee, avgRating);
            dialog.setVisible(true);
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error issuing warning letter: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Issue an appreciation letter for excellent performance
     */
    private void issueAppreciationLetter() {
        try {
            Employee employee = ems.findEmployeeById(employeeId);
            if (employee == null) {
                JOptionPane.showMessageDialog(this, "Employee not found!", 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Get average performance rating
            double avgRating = ems.getAveragePerformanceRating(employeeId);
            
            if (avgRating < 4.0) {
                JOptionPane.showMessageDialog(this, 
                    "Employee's average performance rating (" + String.format("%.1f", avgRating) + 
                    ") does not warrant an appreciation letter.\nAppreciation letters are typically issued for ratings 4.0 and above.", 
                    "Appreciation Letter Not Recommended", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // Show appreciation letter dialog
            AppreciationLetterDialog dialog = new AppreciationLetterDialog(parent, employee, avgRating);
            dialog.setVisible(true);
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error issuing appreciation letter: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
