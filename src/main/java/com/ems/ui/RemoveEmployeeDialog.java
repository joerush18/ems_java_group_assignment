package com.ems.ui;

import com.ems.model.Employee;
import com.ems.service.EmployeeManagementSystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * Dialog for removing employees with enhanced search and selection capabilities
 */
public class RemoveEmployeeDialog extends JDialog {
    private EmployeeManagementSystem ems;
    private JTable employeeTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JComboBox<String> searchTypeCombo;
    private JButton searchBtn;
    private JButton removeBtn;
    private JButton closeBtn;
    private boolean employeeRemoved = false;
    
    public RemoveEmployeeDialog(JFrame parent, EmployeeManagementSystem ems) {
        super(parent, "Remove Employee", true);
        this.ems = ems;
        
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        loadEmployees();
        
        setSize(800, 600);
        setLocationRelativeTo(parent);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }
    
    private void initializeComponents() {
        // Search components
        searchField = new JTextField(20);
        searchTypeCombo = new JComboBox<>(new String[]{
            "Search by ID", "Search by Name", "Search by Department", "Show All"
        });
        searchBtn = new JButton("🔍 Search");
        
        // Table
        String[] columnNames = {"ID", "Name", "Department", "Position", "Type", "Salary"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table read-only
            }
        };
        employeeTable = new JTable(tableModel);
        employeeTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        employeeTable.setRowHeight(25);
        
        // Buttons
        removeBtn = new JButton("🗑️ Remove Selected");
        closeBtn = new JButton("❌ Close");
        
        // Style components
        searchBtn.setPreferredSize(new Dimension(120, 30));
        removeBtn.setPreferredSize(new Dimension(150, 30));
        closeBtn.setPreferredSize(new Dimension(100, 30));
        
        removeBtn.setBackground(new Color(220, 53, 69));
        removeBtn.setForeground(Color.WHITE);
        removeBtn.setFocusPainted(false);
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Header panel
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        headerPanel.setBackground(new Color(248, 249, 250));
        
        JLabel titleLabel = new JLabel("🗑️ Remove Employee");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setForeground(new Color(220, 53, 69));
        headerPanel.add(titleLabel);
        
        // Search panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(searchField);
        searchPanel.add(searchTypeCombo);
        searchPanel.add(searchBtn);
        
        // Table panel
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JScrollPane scrollPane = new JScrollPane(employeeTable);
        scrollPane.setPreferredSize(new Dimension(750, 400));
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        buttonPanel.add(removeBtn);
        buttonPanel.add(closeBtn);
        
        // Warning panel
        JPanel warningPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        warningPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        warningPanel.setBackground(new Color(255, 243, 205));
        
        JLabel warningLabel = new JLabel("⚠️ Warning: This action cannot be undone!");
        warningLabel.setForeground(new Color(138, 43, 226));
        warningLabel.setFont(new Font("Arial", Font.BOLD, 12));
        warningPanel.add(warningLabel);
        
        // Add components to main layout
        add(headerPanel, BorderLayout.NORTH);
        add(warningPanel, BorderLayout.CENTER);
        add(tablePanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        
        // Reorganize layout
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(headerPanel, BorderLayout.NORTH);
        topPanel.add(searchPanel, BorderLayout.CENTER);
        topPanel.add(warningPanel, BorderLayout.SOUTH);
        
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(tablePanel, BorderLayout.CENTER);
        
        add(topPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private void setupEventHandlers() {
        searchBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performSearch();
            }
        });
        
        searchField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performSearch();
            }
        });
        
        removeBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removeSelectedEmployee();
            }
        });
        
        closeBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        
        // Double-click to remove
        employeeTable.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    removeSelectedEmployee();
                }
            }
        });
    }
    
    private void loadEmployees() {
        try {
            List<Employee> employees = ems.getAllEmployees();
            populateTable(employees);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading employees: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void performSearch() {
        String searchTerm = searchField.getText().trim();
        String searchType = (String) searchTypeCombo.getSelectedItem();
        
        try {
            List<Employee> results;
            
            if ("Show All".equals(searchType)) {
                results = ems.getAllEmployees();
            } else if (searchTerm.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a search term.",
                    "Search Error", JOptionPane.WARNING_MESSAGE);
                return;
            } else {
                switch (searchType) {
                    case "Search by ID":
                        Employee emp = ems.findEmployeeById(searchTerm);
                        results = (emp != null) ? List.of(emp) : List.of();
                        break;
                    case "Search by Name":
                        results = ems.findEmployeesByName(searchTerm);
                        break;
                    case "Search by Department":
                        results = ems.findEmployeesByName(searchTerm); // Use name search as fallback
                        break;
                    default:
                        results = ems.getAllEmployees();
                        break;
                }
            }
            
            populateTable(results);
            
            if (results.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No employees found matching the search criteria.",
                    "No Results", JOptionPane.INFORMATION_MESSAGE);
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error performing search: " + e.getMessage(),
                "Search Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void populateTable(List<Employee> employees) {
        tableModel.setRowCount(0);
        
        for (Employee emp : employees) {
            Object[] row = {
                emp.getEmployeeId(),
                emp.getFullName(),
                emp.getDepartment(),
                emp.getEmployeeType(),
                emp.getClass().getSimpleName(),
                String.format("$%,.2f", emp.calculateSalary())
            };
            tableModel.addRow(row);
        }
    }
    
    private void removeSelectedEmployee() {
        int selectedRow = employeeTable.getSelectedRow();
        
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an employee to remove.",
                "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String employeeId = (String) tableModel.getValueAt(selectedRow, 0);
        String employeeName = (String) tableModel.getValueAt(selectedRow, 1);
        
        // Confirmation dialog
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to remove employee:\n\n" +
            "ID: " + employeeId + "\n" +
            "Name: " + employeeName + "\n\n" +
            "This action cannot be undone!",
            "Confirm Removal",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                Employee employeeToDelete = ems.findEmployeeById(employeeId);
                if (employeeToDelete != null) {
                    ems.deleteEmployee(employeeId);
                    employeeRemoved = true;
                    JOptionPane.showMessageDialog(this,
                        "Employee " + employeeName + " has been successfully removed.",
                        "Removal Successful",
                        JOptionPane.INFORMATION_MESSAGE);
                    
                    // Refresh the table
                    performSearch();
                } else {
                    JOptionPane.showMessageDialog(this,
                        "Employee not found.",
                        "Removal Failed",
                        JOptionPane.ERROR_MESSAGE);
                }
                
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this,
                    "Error removing employee: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    public boolean isEmployeeRemoved() {
        return employeeRemoved;
    }
}
