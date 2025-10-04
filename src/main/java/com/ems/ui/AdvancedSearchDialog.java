package com.ems.ui;

import com.ems.model.*;
import com.ems.service.EmployeeManagementSystem;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Dialog for advanced search functionality
 */
public class AdvancedSearchDialog extends JDialog {
    
    private EmployeeManagementSystem ems;
    private List<Employee> searchResults = new ArrayList<>();
    private boolean hasResults = false;
    
    // Search criteria fields
    private JTextField nameField, departmentField, typeField;
    private JTextField minSalaryField, maxSalaryField;
    private JTextField minPerformanceField, maxPerformanceField;
    private JComboBox<String> sortCombo;
    
    public AdvancedSearchDialog(JFrame parent, EmployeeManagementSystem ems) {
        super(parent, "Advanced Search", true);
        this.ems = ems;
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        pack();
        setLocationRelativeTo(parent);
    }
    
    private void initializeComponents() {
        nameField = new JTextField(20);
        departmentField = new JTextField(20);
        typeField = new JTextField(20);
        minSalaryField = new JTextField(20);
        maxSalaryField = new JTextField(20);
        minPerformanceField = new JTextField(20);
        maxPerformanceField = new JTextField(20);
        sortCombo = new JComboBox<>(new String[]{"None", "Name", "Salary", "Performance", "Department"});
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        JPanel mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Search criteria section
        JPanel criteriaPanel = new JPanel(new GridLayout(0, 2, 5, 5));
        criteriaPanel.setBorder(BorderFactory.createTitledBorder("Search Criteria"));
        
        criteriaPanel.add(new JLabel("Name (contains):"));
        criteriaPanel.add(nameField);
        criteriaPanel.add(new JLabel("Department (contains):"));
        criteriaPanel.add(departmentField);
        criteriaPanel.add(new JLabel("Type (contains):"));
        criteriaPanel.add(typeField);
        criteriaPanel.add(new JLabel("Min Salary:"));
        criteriaPanel.add(minSalaryField);
        criteriaPanel.add(new JLabel("Max Salary:"));
        criteriaPanel.add(maxSalaryField);
        criteriaPanel.add(new JLabel("Min Performance (1-5):"));
        criteriaPanel.add(minPerformanceField);
        criteriaPanel.add(new JLabel("Max Performance (1-5):"));
        criteriaPanel.add(maxPerformanceField);
        criteriaPanel.add(new JLabel("Sort Results By:"));
        criteriaPanel.add(sortCombo);
        
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        mainPanel.add(criteriaPanel, gbc);
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton searchButton = new JButton("Search");
        JButton clearButton = new JButton("Clear");
        JButton closeButton = new JButton("Close");
        
        buttonPanel.add(searchButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(closeButton);
        
        gbc.gridy = 1;
        mainPanel.add(buttonPanel, gbc);
        
        add(mainPanel, BorderLayout.CENTER);
        
        // Store button references
        searchButton.setActionCommand("SEARCH");
        clearButton.setActionCommand("CLEAR");
        closeButton.setActionCommand("CLOSE");
    }
    
    private void setupEventHandlers() {
        ActionListener buttonListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String command = e.getActionCommand();
                switch (command) {
                    case "SEARCH":
                        performSearch();
                        break;
                    case "CLEAR":
                        clearFields();
                        break;
                    case "CLOSE":
                        dispose();
                        break;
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
    
    private void performSearch() {
        try {
            Map<String, Object> criteria = new HashMap<>();
            
            // Add text criteria
            if (!nameField.getText().trim().isEmpty()) {
                criteria.put("name", nameField.getText().trim());
            }
            if (!departmentField.getText().trim().isEmpty()) {
                criteria.put("department", departmentField.getText().trim());
            }
            if (!typeField.getText().trim().isEmpty()) {
                criteria.put("type", typeField.getText().trim());
            }
            
            // Add numeric criteria
            if (!minSalaryField.getText().trim().isEmpty()) {
                criteria.put("minsalary", Double.parseDouble(minSalaryField.getText().trim()));
            }
            if (!maxSalaryField.getText().trim().isEmpty()) {
                criteria.put("maxsalary", Double.parseDouble(maxSalaryField.getText().trim()));
            }
            if (!minPerformanceField.getText().trim().isEmpty()) {
                criteria.put("minperformance", Integer.parseInt(minPerformanceField.getText().trim()));
            }
            if (!maxPerformanceField.getText().trim().isEmpty()) {
                criteria.put("maxperformance", Integer.parseInt(maxPerformanceField.getText().trim()));
            }
            
            // Perform search
            if (criteria.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter at least one search criteria!", 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            searchResults = ems.linearSearchByCriteria(criteria);
            
            // Apply sorting if selected
            String sortType = (String) sortCombo.getSelectedItem();
            if (!"None".equals(sortType)) {
                applySorting(sortType);
            }
            
            hasResults = true;
            
            JOptionPane.showMessageDialog(this, 
                "Search completed! Found " + searchResults.size() + " employee(s).", 
                "Search Results", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid numeric values!", 
                "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error performing search: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void applySorting(String sortType) {
        List<Employee> sortedResults = new ArrayList<>(searchResults);
        switch (sortType) {
            case "Name":
                // Sort the search results by name
                sortedResults.sort((e1, e2) -> e1.getFullName().compareToIgnoreCase(e2.getFullName()));
                break;
            case "Salary":
                // Sort the search results by salary (descending)
                sortedResults.sort((e1, e2) -> Double.compare(e2.calculateSalary(), e1.calculateSalary()));
                break;
            case "Performance":
                // Sort the search results by performance (descending)
                sortedResults.sort((e1, e2) -> Integer.compare(e2.getPerformanceRating(), e1.getPerformanceRating()));
                break;
            case "Department":
                // Sort the search results by department
                sortedResults.sort((e1, e2) -> e1.getDepartment().compareToIgnoreCase(e2.getDepartment()));
                break;
        }
        searchResults = sortedResults;
    }
    
    private void clearFields() {
        nameField.setText("");
        departmentField.setText("");
        typeField.setText("");
        minSalaryField.setText("");
        maxSalaryField.setText("");
        minPerformanceField.setText("");
        maxPerformanceField.setText("");
        sortCombo.setSelectedIndex(0);
    }
    
    public boolean hasSearchResults() {
        return hasResults;
    }
    
    public List<Employee> getSearchResults() {
        return searchResults;
    }
}
