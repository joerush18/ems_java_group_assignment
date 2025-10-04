package com.ems.ui;

import com.ems.model.Employee;
import com.ems.model.SalaryRecord;
import com.ems.service.EmployeeManagementSystem;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Dialog for awarding bonuses to employees
 */
public class BonusAwardDialog extends JDialog {
    private Employee employee;
    private EmployeeManagementSystem ems;
    private JTextField amountField;
    private JTextField reasonField;
    private JComboBox<String> monthCombo;
    private JComboBox<String> yearCombo;
    private JButton awardBtn;
    private JButton cancelBtn;
    private boolean bonusAwarded = false;
    
    public BonusAwardDialog(JFrame parent, Employee employee, EmployeeManagementSystem ems) {
        super(parent, "Award Bonus - " + employee.getFullName(), true);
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
        awardBtn = new JButton("💰 Award Bonus");
        cancelBtn = new JButton("❌ Cancel");
        
        // Style buttons
        awardBtn.setBackground(new Color(40, 167, 69));
        awardBtn.setForeground(Color.WHITE);
        awardBtn.setFocusPainted(false);
        awardBtn.setPreferredSize(new Dimension(150, 35));
        
        cancelBtn.setPreferredSize(new Dimension(100, 35));
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Header panel
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        headerPanel.setBackground(new Color(212, 237, 218));
        
        JLabel titleLabel = new JLabel("💰 AWARD BONUS");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setForeground(new Color(40, 167, 69));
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
        
        // Bonus details panel
        JPanel bonusPanel = new JPanel(new GridBagLayout());
        bonusPanel.setBorder(BorderFactory.createTitledBorder("Bonus Details"));
        gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        gbc.gridx = 0; gbc.gridy = 0;
        bonusPanel.add(new JLabel("Bonus Amount ($):"), gbc);
        gbc.gridx = 1; gbc.gridy = 0;
        bonusPanel.add(amountField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        bonusPanel.add(new JLabel("Reason for Bonus:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1;
        bonusPanel.add(reasonField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        bonusPanel.add(new JLabel("Month:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2;
        bonusPanel.add(monthCombo, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        bonusPanel.add(new JLabel("Year:"), gbc);
        gbc.gridx = 1; gbc.gridy = 3;
        bonusPanel.add(yearCombo, gbc);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        buttonPanel.add(awardBtn);
        buttonPanel.add(cancelBtn);
        
        // Main layout
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(employeePanel, BorderLayout.NORTH);
        mainPanel.add(bonusPanel, BorderLayout.CENTER);
        
        add(headerPanel, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private void setupEventHandlers() {
        awardBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                awardBonus();
            }
        });
        
        cancelBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        
        // Enter key support
        amountField.addActionListener(e -> awardBonus());
        reasonField.addActionListener(e -> awardBonus());
    }
    
    private void awardBonus() {
        try {
            // Validate input
            String amountText = amountField.getText().trim();
            String reason = reasonField.getText().trim();
            
            if (amountText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter bonus amount!", 
                    "Input Required", JOptionPane.WARNING_MESSAGE);
                amountField.requestFocus();
                return;
            }
            
            if (reason.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter reason for bonus!", 
                    "Input Required", JOptionPane.WARNING_MESSAGE);
                reasonField.requestFocus();
                return;
            }
            
            double bonusAmount = Double.parseDouble(amountText);
            if (bonusAmount <= 0) {
                JOptionPane.showMessageDialog(this, "Bonus amount must be greater than zero!", 
                    "Invalid Amount", JOptionPane.ERROR_MESSAGE);
                amountField.requestFocus();
                return;
            }
            
            if (bonusAmount > employee.calculateSalary() * 0.5) {
                int confirm = JOptionPane.showConfirmDialog(this,
                    "Bonus amount ($" + String.format("%,.2f", bonusAmount) + ") is more than 50% of employee's salary.\n" +
                    "Are you sure you want to proceed?",
                    "High Bonus Amount",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);
                
                if (confirm != JOptionPane.YES_OPTION) {
                    return;
                }
            }
            
            // Get selected month and year
            int month = monthCombo.getSelectedIndex() + 1;
            int year = Integer.parseInt((String) yearCombo.getSelectedItem());
            
            // Create salary record with bonus
            SalaryRecord salaryRecord = new SalaryRecord(
                employee.getEmployeeId(), 
                month, 
                year, 
                employee.getBaseSalary(), 
                bonusAmount, 
                0.0 // No fine
            );
            
            // Add to system
            ems.addSalaryRecord(salaryRecord);
            ems.saveEmployeesToFile();
            
            bonusAwarded = true;
            
            JOptionPane.showMessageDialog(this,
                "Bonus of $" + String.format("%,.2f", bonusAmount) + " has been successfully awarded to " + 
                employee.getFullName() + " for " + reason + ".",
                "Bonus Awarded",
                JOptionPane.INFORMATION_MESSAGE);
            
            dispose();
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid bonus amount!", 
                "Invalid Amount", JOptionPane.ERROR_MESSAGE);
            amountField.requestFocus();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error awarding bonus: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public boolean isBonusAwarded() {
        return bonusAwarded;
    }
}

