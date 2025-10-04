package com.ems.ui;

import com.ems.model.*;
import com.ems.service.EmployeeManagementSystem;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

/**
 * Dialog for quick search functionality (equivalent to text-based query options)
 */
public class QuickSearchDialog extends JDialog {
    
    private EmployeeManagementSystem ems;
    private List<Employee> searchResults = new ArrayList<>();
    private boolean hasResults = false;
    
    public QuickSearchDialog(JFrame parent, EmployeeManagementSystem ems) {
        super(parent, "Quick Search", true);
        this.ems = ems;
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        pack();
        setLocationRelativeTo(parent);
    }
    
    private void initializeComponents() {
        // Components will be created in setupLayout
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        JPanel mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // Header
        JLabel headerLabel = new JLabel("Quick Search Options");
        headerLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 16));
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        mainPanel.add(headerLabel, gbc);
        
        // Search options
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        
        JButton searchByIdBtn = new JButton("🔍 Search by Employee ID");
        JButton searchByNameBtn = new JButton("👤 Search by Name");
        JButton searchByRatingBtn = new JButton("⭐ Search by Performance Rating");
        JButton viewAllBtn = new JButton("📋 View All Employees");
        JButton closeBtn = new JButton("❌ Close");
        
        gbc.gridx = 0; gbc.gridy = 1;
        mainPanel.add(searchByIdBtn, gbc);
        gbc.gridx = 1; gbc.gridy = 1;
        mainPanel.add(searchByNameBtn, gbc);
        gbc.gridx = 0; gbc.gridy = 2;
        mainPanel.add(searchByRatingBtn, gbc);
        gbc.gridx = 1; gbc.gridy = 2;
        mainPanel.add(viewAllBtn, gbc);
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        mainPanel.add(closeBtn, gbc);
        
        add(mainPanel, BorderLayout.CENTER);
        
        // Store button references
        searchByIdBtn.setActionCommand("SEARCH_BY_ID");
        searchByNameBtn.setActionCommand("SEARCH_BY_NAME");
        searchByRatingBtn.setActionCommand("SEARCH_BY_RATING");
        viewAllBtn.setActionCommand("VIEW_ALL");
        closeBtn.setActionCommand("CLOSE");
    }
    
    private void setupEventHandlers() {
        ActionListener buttonListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String command = e.getActionCommand();
                switch (command) {
                    case "SEARCH_BY_ID":
                        searchById();
                        break;
                    case "SEARCH_BY_NAME":
                        searchByName();
                        break;
                    case "SEARCH_BY_RATING":
                        searchByRating();
                        break;
                    case "VIEW_ALL":
                        viewAllEmployees();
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
    
    private void searchById() {
        String employeeId = JOptionPane.showInputDialog(this, "Enter Employee ID:", "Search by ID", JOptionPane.QUESTION_MESSAGE);
        if (employeeId != null && !employeeId.trim().isEmpty()) {
            Employee employee = ems.findEmployeeById(employeeId.trim());
            if (employee != null) {
                searchResults.clear();
                searchResults.add(employee);
                hasResults = true;
                JOptionPane.showMessageDialog(this, "Employee found!", "Search Result", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Employee not found!", "No Results", JOptionPane.WARNING_MESSAGE);
            }
        }
    }
    
    private void searchByName() {
        String name = JOptionPane.showInputDialog(this, "Enter Name to search:", "Search by Name", JOptionPane.QUESTION_MESSAGE);
        if (name != null && !name.trim().isEmpty()) {
            List<Employee> employees = ems.findEmployeesByName(name.trim());
            if (!employees.isEmpty()) {
                searchResults = employees;
                hasResults = true;
                JOptionPane.showMessageDialog(this, "Found " + employees.size() + " employee(s)!", "Search Results", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "No employees found with that name!", "No Results", JOptionPane.WARNING_MESSAGE);
            }
        }
    }
    
    private void searchByRating() {
        String ratingStr = JOptionPane.showInputDialog(this, "Enter Performance Rating (1-5):", "Search by Rating", JOptionPane.QUESTION_MESSAGE);
        if (ratingStr != null && !ratingStr.trim().isEmpty()) {
            try {
                int rating = Integer.parseInt(ratingStr.trim());
                if (rating >= 1 && rating <= 5) {
                    List<Employee> employees = ems.findEmployeesByPerformance(rating);
                    if (!employees.isEmpty()) {
                        searchResults = employees;
                        hasResults = true;
                        JOptionPane.showMessageDialog(this, "Found " + employees.size() + " employee(s) with rating " + rating + "!", "Search Results", JOptionPane.INFORMATION_MESSAGE);
                        dispose();
                    } else {
                        JOptionPane.showMessageDialog(this, "No employees found with that performance rating!", "No Results", JOptionPane.WARNING_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Performance rating must be between 1 and 5!", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Please enter a valid number!", "Invalid Input", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void viewAllEmployees() {
        List<Employee> allEmployees = ems.getAllEmployees();
        if (!allEmployees.isEmpty()) {
            searchResults = allEmployees;
            hasResults = true;
            JOptionPane.showMessageDialog(this, "Displaying all " + allEmployees.size() + " employees!", "All Employees", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "No employees in the system!", "No Data", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    public boolean hasSearchResults() {
        return hasResults;
    }
    
    public List<Employee> getSearchResults() {
        return searchResults;
    }
}
