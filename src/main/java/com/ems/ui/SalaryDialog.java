package com.ems.ui;

import com.ems.model.*;
import com.ems.service.EmployeeManagementSystem;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;
import java.util.List;

/**
 * Dialog for managing salary records
 */
public class SalaryDialog extends JDialog {
    
    private EmployeeManagementSystem ems;
    private String employeeId;
    private JFrame parent;
    private JTable salaryTable;
    private DefaultTableModel tableModel;
    
    public SalaryDialog(JFrame parent, EmployeeManagementSystem ems, String employeeId) {
        super(parent, "Salary Records - " + employeeId, true);
        this.parent = parent;
        this.ems = ems;
        this.employeeId = employeeId;
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        loadSalaryData();
        pack();
        setLocationRelativeTo(parent);
    }
    
    private void initializeComponents() {
        String[] columnNames = {"Month", "Year", "Base Salary", "Bonus", "Fine", "Total Salary"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        salaryTable = new JTable(tableModel);
        salaryTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Table panel
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.add(new JScrollPane(salaryTable), BorderLayout.CENTER);
        tablePanel.setBorder(BorderFactory.createTitledBorder("Salary Records"));
        
        // Add new record panel
        JPanel addPanel = new JPanel(new GridLayout(0, 2, 5, 5));
        addPanel.setBorder(BorderFactory.createTitledBorder("Add New Salary Record"));
        
        JTextField monthField = new JTextField(10);
        JTextField yearField = new JTextField(10);
        JTextField baseSalaryField = new JTextField(10);
        JTextField bonusField = new JTextField(10);
        JTextField fineField = new JTextField(10);
        
        addPanel.add(new JLabel("Month (1-12):"));
        addPanel.add(monthField);
        addPanel.add(new JLabel("Year:"));
        addPanel.add(yearField);
        addPanel.add(new JLabel("Base Salary:"));
        addPanel.add(baseSalaryField);
        addPanel.add(new JLabel("Bonus:"));
        addPanel.add(bonusField);
        addPanel.add(new JLabel("Fine:"));
        addPanel.add(fineField);
        
        JButton addButton = new JButton("Add Record");
        JButton bonusButton = new JButton("💰 Award Bonus");
        JButton fineButton = new JButton("⚠️ Apply Fine");
        JButton closeButton = new JButton("Close");
        
        // Style buttons
        bonusButton.setBackground(new Color(40, 167, 69));
        bonusButton.setForeground(Color.WHITE);
        bonusButton.setFocusPainted(false);
        
        fineButton.setBackground(new Color(220, 53, 69));
        fineButton.setForeground(Color.WHITE);
        fineButton.setFocusPainted(false);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(addButton);
        buttonPanel.add(bonusButton);
        buttonPanel.add(fineButton);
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
        bonusButton.setActionCommand("BONUS");
        fineButton.setActionCommand("FINE");
        closeButton.setActionCommand("CLOSE");
        
        // Store field references
        addButton.putClientProperty("monthField", monthField);
        addButton.putClientProperty("yearField", yearField);
        addButton.putClientProperty("baseSalaryField", baseSalaryField);
        addButton.putClientProperty("bonusField", bonusField);
        addButton.putClientProperty("fineField", fineField);
    }
    
    private void setupEventHandlers() {
        ActionListener buttonListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String command = e.getActionCommand();
                if ("ADD".equals(command)) {
                    addSalaryRecord(e);
                } else if ("BONUS".equals(command)) {
                    awardBonus();
                } else if ("FINE".equals(command)) {
                    applyFine();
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
    
    private void loadSalaryData() {
        tableModel.setRowCount(0);
        
        List<SalaryRecord> salaryRecords = ems.getSalaryRecords(employeeId);
        DecimalFormat df = new DecimalFormat("#,##0.00");
        
        for (SalaryRecord record : salaryRecords) {
            Object[] row = {
                record.getMonth(),
                record.getYear(),
                "$" + df.format(record.getBaseSalary()),
                "$" + df.format(record.getBonus()),
                "$" + df.format(record.getFine()),
                "$" + df.format(record.getBaseSalary() + record.getBonus() - record.getFine())
            };
            tableModel.addRow(row);
        }
    }
    
    private void addSalaryRecord(ActionEvent e) {
        try {
            JButton button = (JButton) e.getSource();
            JTextField monthField = (JTextField) button.getClientProperty("monthField");
            JTextField yearField = (JTextField) button.getClientProperty("yearField");
            JTextField baseSalaryField = (JTextField) button.getClientProperty("baseSalaryField");
            JTextField bonusField = (JTextField) button.getClientProperty("bonusField");
            JTextField fineField = (JTextField) button.getClientProperty("fineField");
            
            int month = Integer.parseInt(monthField.getText().trim());
            int year = Integer.parseInt(yearField.getText().trim());
            double baseSalary = Double.parseDouble(baseSalaryField.getText().trim());
            double bonus = Double.parseDouble(bonusField.getText().trim());
            double fine = Double.parseDouble(fineField.getText().trim());
            
            if (month < 1 || month > 12) {
                JOptionPane.showMessageDialog(this, "Month must be between 1 and 12!", 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (baseSalary < 0 || bonus < 0 || fine < 0) {
                JOptionPane.showMessageDialog(this, "Salary values cannot be negative!", 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            SalaryRecord salaryRecord = new SalaryRecord(employeeId, month, year, baseSalary, bonus, fine);
            ems.addSalaryRecord(salaryRecord);
            ems.saveEmployeesToFile();
            
            // Clear fields
            monthField.setText("");
            yearField.setText("");
            baseSalaryField.setText("");
            bonusField.setText("");
            fineField.setText("");
            
            // Refresh table
            loadSalaryData();
            
            JOptionPane.showMessageDialog(this, "Salary record added successfully!", 
                "Success", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numeric values!", 
                "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error adding salary record: " + ex.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Award bonus to employee
     */
    private void awardBonus() {
        try {
            Employee employee = ems.findEmployeeById(employeeId);
            if (employee == null) {
                JOptionPane.showMessageDialog(this, "Employee not found!", 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Show bonus award dialog
            BonusAwardDialog dialog = new BonusAwardDialog(parent, employee, ems);
            dialog.setVisible(true);
            
            // Refresh table if bonus was awarded
            if (dialog.isBonusAwarded()) {
                loadSalaryData();
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error awarding bonus: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Apply fine to employee
     */
    private void applyFine() {
        try {
            Employee employee = ems.findEmployeeById(employeeId);
            if (employee == null) {
                JOptionPane.showMessageDialog(this, "Employee not found!", 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Show fine application dialog
            FineApplicationDialog dialog = new FineApplicationDialog(parent, employee, ems);
            dialog.setVisible(true);
            
            // Refresh table if fine was applied
            if (dialog.isFineApplied()) {
                loadSalaryData();
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error applying fine: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
