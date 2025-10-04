package com.ems.ui;

import com.ems.model.*;
import com.ems.service.EmployeeManagementSystem;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Date;

/**
 * Dialog for adding new employees
 */
public class AddEmployeeDialog extends JDialog {
    
    private EmployeeManagementSystem ems;
    private boolean employeeAdded = false;
    
    // Form fields
    private JTextField idField, firstNameField, lastNameField, emailField, phoneField, departmentField;
    private JTextField baseSalaryField, teamSizeField, experienceField, universityField, endDateField;
    private JComboBox<String> typeCombo;
    private JPanel dynamicPanel;
    
    public AddEmployeeDialog(JFrame parent, EmployeeManagementSystem ems) {
        super(parent, "Add New Employee", true);
        this.ems = ems;
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        pack();
        setLocationRelativeTo(parent);
    }
    
    private void initializeComponents() {
        // Basic fields
        idField = new JTextField(20);
        firstNameField = new JTextField(20);
        lastNameField = new JTextField(20);
        emailField = new JTextField(20);
        phoneField = new JTextField(20);
        departmentField = new JTextField(20);
        baseSalaryField = new JTextField(20);
        
        // Employee type selection
        typeCombo = new JComboBox<>(new String[]{"Manager", "Regular", "Intern"});
        
        // Dynamic fields panel
        dynamicPanel = new JPanel();
        dynamicPanel.setLayout(new GridLayout(0, 2, 5, 5));
        
        // Type-specific fields
        teamSizeField = new JTextField(20);
        experienceField = new JTextField(20);
        universityField = new JTextField(20);
        endDateField = new JTextField(20);
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        JPanel mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Employee Type
        gbc.gridx = 0; gbc.gridy = 0;
        mainPanel.add(new JLabel("Employee Type:"), gbc);
        gbc.gridx = 1;
        mainPanel.add(typeCombo, gbc);
        
        // Employee ID
        gbc.gridx = 0; gbc.gridy = 1;
        mainPanel.add(new JLabel("Employee ID:"), gbc);
        gbc.gridx = 1;
        mainPanel.add(idField, gbc);
        
        // First Name
        gbc.gridx = 0; gbc.gridy = 2;
        mainPanel.add(new JLabel("First Name:"), gbc);
        gbc.gridx = 1;
        mainPanel.add(firstNameField, gbc);
        
        // Last Name
        gbc.gridx = 0; gbc.gridy = 3;
        mainPanel.add(new JLabel("Last Name:"), gbc);
        gbc.gridx = 1;
        mainPanel.add(lastNameField, gbc);
        
        // Email
        gbc.gridx = 0; gbc.gridy = 4;
        mainPanel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        mainPanel.add(emailField, gbc);
        
        // Phone
        gbc.gridx = 0; gbc.gridy = 5;
        mainPanel.add(new JLabel("Phone:"), gbc);
        gbc.gridx = 1;
        mainPanel.add(phoneField, gbc);
        
        // Department
        gbc.gridx = 0; gbc.gridy = 6;
        mainPanel.add(new JLabel("Department:"), gbc);
        gbc.gridx = 1;
        mainPanel.add(departmentField, gbc);
        
        // Base Salary
        gbc.gridx = 0; gbc.gridy = 7;
        mainPanel.add(new JLabel("Base Salary:"), gbc);
        gbc.gridx = 1;
        mainPanel.add(baseSalaryField, gbc);
        
        // Dynamic fields panel
        gbc.gridx = 0; gbc.gridy = 8;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        mainPanel.add(dynamicPanel, gbc);
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Employee");
        JButton cancelButton = new JButton("Cancel");
        buttonPanel.add(addButton);
        buttonPanel.add(cancelButton);
        
        add(mainPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        
        // Store button references
        addButton.setActionCommand("ADD");
        cancelButton.setActionCommand("CANCEL");
        
        // Initial dynamic panel setup
        updateDynamicFields();
    }
    
    private void setupEventHandlers() {
        // Type combo listener
        typeCombo.addActionListener(e -> updateDynamicFields());
        
        // Button listeners
        ActionListener buttonListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String command = e.getActionCommand();
                if ("ADD".equals(command)) {
                    addEmployee();
                } else if ("CANCEL".equals(command)) {
                    dispose();
                }
            }
        };
        
        for (Component comp : ((JPanel) getContentPane().getComponent(1)).getComponents()) {
            if (comp instanceof JButton) {
                ((JButton) comp).addActionListener(buttonListener);
            }
        }
    }
    
    private void updateDynamicFields() {
        dynamicPanel.removeAll();
        
        String selectedType = (String) typeCombo.getSelectedItem();
        
        switch (selectedType) {
            case "Manager":
                dynamicPanel.add(new JLabel("Team Size:"));
                dynamicPanel.add(teamSizeField);
                break;
            case "Regular":
                dynamicPanel.add(new JLabel("Years of Experience:"));
                dynamicPanel.add(experienceField);
                break;
            case "Intern":
                dynamicPanel.add(new JLabel("University:"));
                dynamicPanel.add(universityField);
                dynamicPanel.add(new JLabel("End Date (YYYY-MM-DD):"));
                dynamicPanel.add(endDateField);
                break;
        }
        
        dynamicPanel.revalidate();
        dynamicPanel.repaint();
        pack();
    }
    
    private void addEmployee() {
        try {
            // Validate required fields
            if (!validateFields()) {
                return;
            }
            
            String employeeId = idField.getText().trim();
            
            // Check if employee already exists
            if (ems.findEmployeeById(employeeId) != null) {
                JOptionPane.showMessageDialog(this, "Employee with ID " + employeeId + " already exists!", 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Get common fields
            String firstName = firstNameField.getText().trim();
            String lastName = lastNameField.getText().trim();
            String email = emailField.getText().trim();
            String phone = phoneField.getText().trim();
            String department = departmentField.getText().trim();
            double baseSalary = Double.parseDouble(baseSalaryField.getText().trim());
            
            Employee employee = null;
            String selectedType = (String) typeCombo.getSelectedItem();
            
            switch (selectedType) {
                case "Manager":
                    int teamSize = Integer.parseInt(teamSizeField.getText().trim());
                    employee = new Manager(employeeId, firstName, lastName, email, phone, department, baseSalary, teamSize);
                    break;
                    
                case "Regular":
                    int experience = Integer.parseInt(experienceField.getText().trim());
                    employee = new Regular(employeeId, firstName, lastName, email, phone, department, baseSalary, experience);
                    break;
                    
                case "Intern":
                    String university = universityField.getText().trim();
                    String endDateStr = endDateField.getText().trim();
                    Date endDate = Date.valueOf(endDateStr);
                    employee = new Intern(employeeId, firstName, lastName, email, phone, department, university, endDate);
                    break;
            }
            
            if (employee != null) {
                ems.addEmployee(employee);
                ems.saveEmployeesToFile();
                employeeAdded = true;
                JOptionPane.showMessageDialog(this, "Employee added successfully!", 
                    "Success", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            }
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid numeric values!", 
                "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, "Invalid date format! Use YYYY-MM-DD", 
                "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error adding employee: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private boolean validateFields() {
        if (idField.getText().trim().isEmpty() ||
            firstNameField.getText().trim().isEmpty() ||
            lastNameField.getText().trim().isEmpty() ||
            emailField.getText().trim().isEmpty() ||
            phoneField.getText().trim().isEmpty() ||
            departmentField.getText().trim().isEmpty() ||
            baseSalaryField.getText().trim().isEmpty()) {
            
            JOptionPane.showMessageDialog(this, "Please fill in all required fields!", 
                "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        String selectedType = (String) typeCombo.getSelectedItem();
        switch (selectedType) {
            case "Manager":
                if (teamSizeField.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please enter team size!", 
                        "Error", JOptionPane.ERROR_MESSAGE);
                    return false;
                }
                break;
            case "Regular":
                if (experienceField.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please enter years of experience!", 
                        "Error", JOptionPane.ERROR_MESSAGE);
                    return false;
                }
                break;
            case "Intern":
                if (universityField.getText().trim().isEmpty() ||
                    endDateField.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please fill in university and end date!", 
                        "Error", JOptionPane.ERROR_MESSAGE);
                    return false;
                }
                break;
        }
        
        return true;
    }
    
    public boolean isEmployeeAdded() {
        return employeeAdded;
    }
}
