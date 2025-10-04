package com.ems.ui;

import com.ems.model.*;
import com.ems.service.EmployeeManagementSystem;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Dialog for updating employee information
 */
public class UpdateEmployeeDialog extends JDialog {
    
    private EmployeeManagementSystem ems;
    private Employee employee;
    private boolean employeeUpdated = false;
    
    // Form fields
    private JTextField emailField, phoneField, performanceField;
    private JTextField managementBonusField, experienceBonusField, stipendField;
    private JTextField bonusAmountField, fineAmountField;
    private JButton updatePersonalBtn, updatePerformanceBtn, updateSalaryBtn;
    private JButton warningBtn, appreciationBtn, bonusBtn, fineBtn;
    
    public UpdateEmployeeDialog(JFrame parent, EmployeeManagementSystem ems, Employee employee) {
        super(parent, "Update Employee: " + employee.getFullName(), true);
        this.ems = ems;
        this.employee = employee;
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        loadEmployeeData();
        pack();
        setLocationRelativeTo(parent);
    }
    
    private void initializeComponents() {
        // Form fields
        emailField = new JTextField(20);
        phoneField = new JTextField(20);
        performanceField = new JTextField(20);
        managementBonusField = new JTextField(20);
        experienceBonusField = new JTextField(20);
        stipendField = new JTextField(20);
        bonusAmountField = new JTextField(20);
        fineAmountField = new JTextField(20);
        
        // Buttons
        updatePersonalBtn = new JButton("Update Personal Details");
        updatePerformanceBtn = new JButton("Update Performance");
        updateSalaryBtn = new JButton("Update Salary Info");
        warningBtn = new JButton("Issue Warning");
        appreciationBtn = new JButton("Issue Appreciation");
        bonusBtn = new JButton("Award Bonus");
        fineBtn = new JButton("Apply Fine");
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        JPanel mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Employee info display
        JPanel infoPanel = new JPanel(new GridLayout(0, 2, 5, 5));
        infoPanel.setBorder(BorderFactory.createTitledBorder("Employee Information"));
        
        infoPanel.add(new JLabel("ID:"));
        infoPanel.add(new JLabel(employee.getEmployeeId()));
        infoPanel.add(new JLabel("Name:"));
        infoPanel.add(new JLabel(employee.getFullName()));
        infoPanel.add(new JLabel("Type:"));
        infoPanel.add(new JLabel(employee.getEmployeeType()));
        infoPanel.add(new JLabel("Department:"));
        infoPanel.add(new JLabel(employee.getDepartment()));
        infoPanel.add(new JLabel("Base Salary:"));
        infoPanel.add(new JLabel("$" + String.format("%.2f", employee.getBaseSalary())));
        
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        mainPanel.add(infoPanel, gbc);
        
        // Personal details section
        JPanel personalPanel = new JPanel(new GridLayout(0, 2, 5, 5));
        personalPanel.setBorder(BorderFactory.createTitledBorder("Personal Details"));
        
        personalPanel.add(new JLabel("Email:"));
        personalPanel.add(emailField);
        personalPanel.add(new JLabel("Phone:"));
        personalPanel.add(phoneField);
        personalPanel.add(new JLabel(""));
        personalPanel.add(updatePersonalBtn);
        
        gbc.gridy = 1;
        mainPanel.add(personalPanel, gbc);
        
        // Performance section
        JPanel performancePanel = new JPanel(new GridLayout(0, 2, 5, 5));
        performancePanel.setBorder(BorderFactory.createTitledBorder("Performance"));
        
        performancePanel.add(new JLabel("Performance Rating (1-5):"));
        performancePanel.add(performanceField);
        performancePanel.add(new JLabel(""));
        performancePanel.add(updatePerformanceBtn);
        
        gbc.gridy = 2;
        mainPanel.add(performancePanel, gbc);
        
        // Salary section
        JPanel salaryPanel = new JPanel(new GridLayout(0, 2, 5, 5));
        salaryPanel.setBorder(BorderFactory.createTitledBorder("Salary Information"));
        
        if (employee instanceof Manager) {
            salaryPanel.add(new JLabel("Management Bonus:"));
            salaryPanel.add(managementBonusField);
        } else if (employee instanceof Regular) {
            salaryPanel.add(new JLabel("Experience Bonus:"));
            salaryPanel.add(experienceBonusField);
        } else if (employee instanceof Intern) {
            salaryPanel.add(new JLabel("Stipend:"));
            salaryPanel.add(stipendField);
        }
        
        salaryPanel.add(new JLabel(""));
        salaryPanel.add(updateSalaryBtn);
        
        gbc.gridy = 3;
        mainPanel.add(salaryPanel, gbc);
        
        // Actions section
        JPanel actionsPanel = new JPanel(new GridLayout(0, 2, 5, 5));
        actionsPanel.setBorder(BorderFactory.createTitledBorder("Employee Actions"));
        
        actionsPanel.add(new JLabel("Bonus Amount:"));
        actionsPanel.add(bonusAmountField);
        actionsPanel.add(new JLabel("Fine Amount:"));
        actionsPanel.add(fineAmountField);
        actionsPanel.add(warningBtn);
        actionsPanel.add(appreciationBtn);
        actionsPanel.add(bonusBtn);
        actionsPanel.add(fineBtn);
        
        gbc.gridy = 4;
        mainPanel.add(actionsPanel, gbc);
        
        // Close button
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton closeButton = new JButton("Close");
        buttonPanel.add(closeButton);
        
        add(mainPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        
        // Store button references
        updatePersonalBtn.setActionCommand("UPDATE_PERSONAL");
        updatePerformanceBtn.setActionCommand("UPDATE_PERFORMANCE");
        updateSalaryBtn.setActionCommand("UPDATE_SALARY");
        warningBtn.setActionCommand("WARNING");
        appreciationBtn.setActionCommand("APPRECIATION");
        bonusBtn.setActionCommand("BONUS");
        fineBtn.setActionCommand("FINE");
        closeButton.setActionCommand("CLOSE");
    }
    
    private void setupEventHandlers() {
        ActionListener buttonListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String command = e.getActionCommand();
                switch (command) {
                    case "UPDATE_PERSONAL":
                        updatePersonalDetails();
                        break;
                    case "UPDATE_PERFORMANCE":
                        updatePerformance();
                        break;
                    case "UPDATE_SALARY":
                        updateSalary();
                        break;
                    case "WARNING":
                        issueWarning();
                        break;
                    case "APPRECIATION":
                        issueAppreciation();
                        break;
                    case "BONUS":
                        awardBonus();
                        break;
                    case "FINE":
                        applyFine();
                        break;
                    case "CLOSE":
                        dispose();
                        break;
                }
            }
        };
        
        // Add listeners to all buttons
        Component[] components = getContentPane().getComponents();
        for (Component comp : components) {
            if (comp instanceof JPanel) {
                addListenersToPanel((JPanel) comp, buttonListener);
            }
        }
        
        // Add listener to close button
        JButton closeButton = (JButton) ((JPanel) getContentPane().getComponent(1)).getComponent(0);
        closeButton.addActionListener(buttonListener);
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
    
    private void loadEmployeeData() {
        emailField.setText(employee.getEmail());
        phoneField.setText(employee.getPhoneNumber());
        performanceField.setText(String.valueOf(employee.getPerformanceRating()));
        
        if (employee instanceof Manager) {
            managementBonusField.setText(String.valueOf(((Manager) employee).getManagementBonus()));
        } else if (employee instanceof Regular) {
            experienceBonusField.setText(String.valueOf(((Regular) employee).getExperienceBonus()));
        } else if (employee instanceof Intern) {
            stipendField.setText(String.valueOf(((Intern) employee).getStipend()));
        }
    }
    
    private void updatePersonalDetails() {
        try {
            String newEmail = emailField.getText().trim();
            String newPhone = phoneField.getText().trim();
            
            if (newEmail.isEmpty() || newPhone.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in both email and phone fields!", 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            employee.updatePersonalDetails(newEmail, newPhone);
            ems.updateEmployee(employee);
            ems.saveEmployeesToFile();
            employeeUpdated = true;
            
            JOptionPane.showMessageDialog(this, "Personal details updated successfully!", 
                "Success", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error updating personal details: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void updatePerformance() {
        try {
            int newRating = Integer.parseInt(performanceField.getText().trim());
            
            if (newRating < 1 || newRating > 5) {
                JOptionPane.showMessageDialog(this, "Performance rating must be between 1 and 5!", 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            employee.setPerformanceRating(newRating);
            ems.updateEmployee(employee);
            ems.saveEmployeesToFile();
            employeeUpdated = true;
            
            JOptionPane.showMessageDialog(this, "Performance rating updated successfully!", 
                "Success", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number!", 
                "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error updating performance: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void updateSalary() {
        try {
            if (employee instanceof Manager) {
                double bonus = Double.parseDouble(managementBonusField.getText().trim());
                ((Manager) employee).setManagementBonus(bonus);
            } else if (employee instanceof Regular) {
                double bonus = Double.parseDouble(experienceBonusField.getText().trim());
                ((Regular) employee).setExperienceBonus(bonus);
            } else if (employee instanceof Intern) {
                double stipend = Double.parseDouble(stipendField.getText().trim());
                ((Intern) employee).setStipend(stipend);
            }
            
            ems.updateEmployee(employee);
            ems.saveEmployeesToFile();
            employeeUpdated = true;
            
            JOptionPane.showMessageDialog(this, "Salary information updated successfully!", 
                "Success", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid numeric values!", 
                "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error updating salary: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void issueWarning() {
        try {
            ems.issueWarningLetter(employee.getEmployeeId());
            ems.saveEmployeesToFile();
            employeeUpdated = true;
            
            JOptionPane.showMessageDialog(this, "Warning letter issued successfully!", 
                "Success", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error issuing warning: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void issueAppreciation() {
        try {
            ems.issueAppreciationLetter(employee.getEmployeeId());
            ems.saveEmployeesToFile();
            employeeUpdated = true;
            
            JOptionPane.showMessageDialog(this, "Appreciation letter issued successfully!", 
                "Success", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error issuing appreciation: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void awardBonus() {
        try {
            String amountText = bonusAmountField.getText().trim();
            if (amountText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter bonus amount!", 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            double amount = Double.parseDouble(amountText);
            if (amount <= 0) {
                JOptionPane.showMessageDialog(this, "Bonus amount must be positive!", 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            ems.awardBonus(employee.getEmployeeId(), amount);
            ems.saveEmployeesToFile();
            employeeUpdated = true;
            
            JOptionPane.showMessageDialog(this, "Bonus awarded successfully!", 
                "Success", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number!", 
                "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error awarding bonus: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void applyFine() {
        try {
            String amountText = fineAmountField.getText().trim();
            if (amountText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter fine amount!", 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            double amount = Double.parseDouble(amountText);
            if (amount <= 0) {
                JOptionPane.showMessageDialog(this, "Fine amount must be positive!", 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            ems.applyFine(employee.getEmployeeId(), amount);
            ems.saveEmployeesToFile();
            employeeUpdated = true;
            
            JOptionPane.showMessageDialog(this, "Fine applied successfully!", 
                "Success", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number!", 
                "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error applying fine: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public boolean isEmployeeUpdated() {
        return employeeUpdated;
    }
}
