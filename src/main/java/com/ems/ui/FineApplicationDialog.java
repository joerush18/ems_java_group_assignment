package com.ems.ui;

import com.ems.model.Employee;
import com.ems.model.SalaryRecord;
import com.ems.service.EmployeeManagementSystem;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;

/**
 * Dialog for applying fines to employees
 */
public class FineApplicationDialog extends JDialog {
    private Employee employee;
    private EmployeeManagementSystem ems;
    private JTextField amountField;
    private JTextField reasonField;
    private JComboBox<String> monthCombo;
    private JComboBox<String> yearCombo;
    private JButton applyBtn;
    private JButton cancelBtn;
    private boolean fineApplied = false;
    
    public FineApplicationDialog(JFrame parent, Employee employee, EmployeeManagementSystem ems) {
        super(parent, "Apply Fine - " + employee.getFullName(), true);
        this.employee = employee;
        this.ems = ems;
        
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        
        setSize(500, 400);
        setLocationRelativeTo(parent);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }
    
    private void initializeComponents() {
        // Amount field
        amountField = new JTextField(15);
        amountField.setFont(new Font("Arial", Font.PLAIN, 14));
        
        // Reason field
        reasonField = new JTextField(30);
        reasonField.setFont(new Font("Arial", Font.PLAIN, 12));
        
        // Month and year combos
        String[] months = {"January", "February", "March", "April", "May", "June",
                          "July", "August", "September", "October", "November", "December"};
        monthCombo = new JComboBox<>(months);
        monthCombo.setSelectedIndex(LocalDate.now().getMonthValue() - 1);
        
        String[] years = new String[5];
        int currentYear = LocalDate.now().getYear();
        for (int i = 0; i < 5; i++) {
            years[i] = String.valueOf(currentYear - 2 + i);
        }
        yearCombo = new JComboBox<>(years);
        yearCombo.setSelectedItem(String.valueOf(currentYear));
        
        // Buttons
        applyBtn = new JButton("⚠️ Apply Fine");
        cancelBtn = new JButton("❌ Cancel");
        
        // Style buttons
        applyBtn.setBackground(new Color(220, 53, 69));
        applyBtn.setForeground(Color.WHITE);
        applyBtn.setFocusPainted(false);
        applyBtn.setPreferredSize(new Dimension(150, 35));
        
        cancelBtn.setPreferredSize(new Dimension(100, 35));
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Header panel
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        headerPanel.setBackground(new Color(255, 243, 205));
        
        JLabel titleLabel = new JLabel("⚠️ APPLY FINE");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setForeground(new Color(220, 53, 69));
        headerPanel.add(titleLabel);
        
        // Employee info panel
        JPanel employeePanel = new JPanel(new GridBagLayout());
        employeePanel.setBorder(BorderFactory.createTitledBorder("Employee Information"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        gbc.gridx = 0; gbc.gridy = 0;
        employeePanel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1; gbc.gridy = 0;
        employeePanel.add(new JLabel(employee.getFullName()), gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        employeePanel.add(new JLabel("ID:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1;
        employeePanel.add(new JLabel(employee.getEmployeeId()), gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        employeePanel.add(new JLabel("Department:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2;
        employeePanel.add(new JLabel(employee.getDepartment()), gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        employeePanel.add(new JLabel("Current Salary:"), gbc);
        gbc.gridx = 1; gbc.gridy = 3;
        employeePanel.add(new JLabel(String.format("$%,.2f", employee.calculateSalary())), gbc);
        
        // Fine details panel
        JPanel finePanel = new JPanel(new GridBagLayout());
        finePanel.setBorder(BorderFactory.createTitledBorder("Fine Details"));
        gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        gbc.gridx = 0; gbc.gridy = 0;
        finePanel.add(new JLabel("Fine Amount ($):"), gbc);
        gbc.gridx = 1; gbc.gridy = 0;
        finePanel.add(amountField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        finePanel.add(new JLabel("Reason for Fine:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1;
        finePanel.add(reasonField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        finePanel.add(new JLabel("Month:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2;
        finePanel.add(monthCombo, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        finePanel.add(new JLabel("Year:"), gbc);
        gbc.gridx = 1; gbc.gridy = 3;
        finePanel.add(yearCombo, gbc);
        
        // Warning panel
        JPanel warningPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        warningPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        warningPanel.setBackground(new Color(248, 215, 218));
        
        JLabel warningLabel = new JLabel("⚠️ Warning: Fines will be deducted from employee's salary!");
        warningLabel.setForeground(new Color(114, 28, 36));
        warningLabel.setFont(new Font("Arial", Font.BOLD, 12));
        warningPanel.add(warningLabel);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        buttonPanel.add(applyBtn);
        buttonPanel.add(cancelBtn);
        
        // Main layout
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(employeePanel, BorderLayout.NORTH);
        mainPanel.add(finePanel, BorderLayout.CENTER);
        mainPanel.add(warningPanel, BorderLayout.SOUTH);
        
        add(headerPanel, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private void setupEventHandlers() {
        applyBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                applyFine();
            }
        });
        
        cancelBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        
        // Enter key support
        amountField.addActionListener(e -> applyFine());
        reasonField.addActionListener(e -> applyFine());
    }
    
    private void applyFine() {
        try {
            // Validate input
            String amountText = amountField.getText().trim();
            String reason = reasonField.getText().trim();
            
            if (amountText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter fine amount!", 
                    "Input Required", JOptionPane.WARNING_MESSAGE);
                amountField.requestFocus();
                return;
            }
            
            if (reason.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter reason for fine!", 
                    "Input Required", JOptionPane.WARNING_MESSAGE);
                reasonField.requestFocus();
                return;
            }
            
            double fineAmount = Double.parseDouble(amountText);
            if (fineAmount <= 0) {
                JOptionPane.showMessageDialog(this, "Fine amount must be greater than zero!", 
                    "Invalid Amount", JOptionPane.ERROR_MESSAGE);
                amountField.requestFocus();
                return;
            }
            
            if (fineAmount > employee.calculateSalary() * 0.3) {
                int confirm = JOptionPane.showConfirmDialog(this,
                    "Fine amount ($" + String.format("%,.2f", fineAmount) + ") is more than 30% of employee's salary.\n" +
                    "This is a significant deduction. Are you sure you want to proceed?",
                    "High Fine Amount",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);
                
                if (confirm != JOptionPane.YES_OPTION) {
                    return;
                }
            }
            
            // Final confirmation
            int finalConfirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to apply a fine of $" + String.format("%,.2f", fineAmount) + 
                " to " + employee.getFullName() + "?\n\nReason: " + reason,
                "Confirm Fine Application",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
            
            if (finalConfirm != JOptionPane.YES_OPTION) {
                return;
            }
            
            // Get selected month and year
            int month = monthCombo.getSelectedIndex() + 1;
            int year = Integer.parseInt((String) yearCombo.getSelectedItem());
            
            // Create salary record with fine
            SalaryRecord salaryRecord = new SalaryRecord(
                employee.getEmployeeId(), 
                month, 
                year, 
                employee.getBaseSalary(), 
                0.0, // No bonus
                fineAmount // Fine amount
            );
            
            // Add to system
            ems.addSalaryRecord(salaryRecord);
            ems.saveEmployeesToFile();
            
            fineApplied = true;
            
            JOptionPane.showMessageDialog(this,
                "Fine of $" + String.format("%,.2f", fineAmount) + " has been successfully applied to " + 
                employee.getFullName() + ".\n\nReason: " + reason,
                "Fine Applied",
                JOptionPane.INFORMATION_MESSAGE);
            
            dispose();
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid fine amount!", 
                "Invalid Amount", JOptionPane.ERROR_MESSAGE);
            amountField.requestFocus();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error applying fine: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public boolean isFineApplied() {
        return fineApplied;
    }
}

