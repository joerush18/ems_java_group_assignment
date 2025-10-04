package com.ems.ui;

import com.ems.model.*;
import com.ems.service.EmployeeManagementSystem;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;
import java.util.*;
import java.util.List;

/**
 * Swing-based GUI for Employee Management System
 * Provides an intuitive graphical user interface for all EMS operations
 */
public class EMSSwingUI extends JFrame {
    
    private EmployeeManagementSystem ems;
    private JTable employeeTable;
    private DefaultTableModel tableModel;
    private TableRowSorter<DefaultTableModel> tableSorter;
    private JTextField searchField;
    private JComboBox<String> searchTypeCombo;
    private JComboBox<String> sortCombo;
    private JTextArea detailsArea;
    private JLabel statusLabel;
    
    // Button references for event handling
    private JButton loadBtn, addBtn, updateBtn, deleteBtn, refreshBtn, saveBtn;
    private JButton performanceBtn, salaryBtn, quickSearchBtn, viewAllBtn, statisticsBtn;
    private JButton processRequestsBtn, removeEmployeeBtn, completeSystemBtn;
    private JButton advancedSearchBtn, algorithmInfoBtn;
    
    // Table column names
    private final String[] columnNames = {
        "ID", "Name", "Type", "Department", "Base Salary", "Performance", "Total Salary"
    };
    
    public EMSSwingUI(EmployeeManagementSystem ems) {
        this.ems = ems;
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        loadInitialData();
    }
    
    /**
     * Initialize GUI components
     */
    private void initializeComponents() {
        setTitle("Employee Management System - GUI");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);
        
        // Initialize table model
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table read-only
            }
        };
        
        employeeTable = new JTable(tableModel);
        tableSorter = new TableRowSorter<>(tableModel);
        employeeTable.setRowSorter(tableSorter);
        employeeTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Initialize other components
        searchField = new JTextField(20);
        searchTypeCombo = new JComboBox<>(new String[]{"All", "ID", "Name", "Department", "Type"});
        sortCombo = new JComboBox<>(new String[]{"None", "Name", "Salary", "Performance", "Department", "Type"});
        detailsArea = new JTextArea(10, 30);
        detailsArea.setEditable(false);
        statusLabel = new JLabel("Ready");
        
        // Set up table column widths
        employeeTable.getColumnModel().getColumn(0).setPreferredWidth(80);  // ID
        employeeTable.getColumnModel().getColumn(1).setPreferredWidth(150); // Name
        employeeTable.getColumnModel().getColumn(2).setPreferredWidth(80);  // Type
        employeeTable.getColumnModel().getColumn(3).setPreferredWidth(120); // Department
        employeeTable.getColumnModel().getColumn(4).setPreferredWidth(100); // Base Salary
        employeeTable.getColumnModel().getColumn(5).setPreferredWidth(80);  // Performance
        employeeTable.getColumnModel().getColumn(6).setPreferredWidth(100); // Total Salary
    }
    
    /**
     * Setup the layout of the GUI
     */
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Top panel - Search and Sort controls
        JPanel topPanel = new JPanel(new FlowLayout());
        topPanel.add(new JLabel("Search:"));
        topPanel.add(searchField);
        topPanel.add(new JLabel("in"));
        topPanel.add(searchTypeCombo);
        topPanel.add(new JLabel("Sort by:"));
        topPanel.add(sortCombo);
        
        // Center panel - Table and Details
        JPanel centerPanel = new JPanel(new BorderLayout());
        
        // Table panel
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.add(new JScrollPane(employeeTable), BorderLayout.CENTER);
        tablePanel.setBorder(BorderFactory.createTitledBorder("Employee List"));
        
        // Details panel
        JPanel detailsPanel = new JPanel(new BorderLayout());
        detailsPanel.add(new JScrollPane(detailsArea), BorderLayout.CENTER);
        detailsPanel.setBorder(BorderFactory.createTitledBorder("Employee Details"));
        
        centerPanel.add(tablePanel, BorderLayout.CENTER);
        centerPanel.add(detailsPanel, BorderLayout.EAST);
        
        // Bottom panel - Action buttons
        JPanel bottomPanel = new JPanel(new FlowLayout());
        
        loadBtn = new JButton("Load Data");
        addBtn = new JButton("Add Employee");
        updateBtn = new JButton("Update Employee");
        deleteBtn = new JButton("Delete Employee");
        refreshBtn = new JButton("Refresh");
        saveBtn = new JButton("Save Data");
        performanceBtn = new JButton("Performance Records");
        salaryBtn = new JButton("Salary Records");
        advancedSearchBtn = new JButton("Advanced Search");
        algorithmInfoBtn = new JButton("Algorithm Info");
        quickSearchBtn = new JButton("Quick Search");
        viewAllBtn = new JButton("View All");
        statisticsBtn = new JButton("Statistics");
        processRequestsBtn = new JButton("Process Requests");
        removeEmployeeBtn = new JButton("Remove Employee");
        completeSystemBtn = new JButton("Complete System");
        
        bottomPanel.add(loadBtn);
        bottomPanel.add(addBtn);
        bottomPanel.add(updateBtn);
        bottomPanel.add(deleteBtn);
        bottomPanel.add(refreshBtn);
        bottomPanel.add(saveBtn);
        bottomPanel.add(performanceBtn);
        bottomPanel.add(salaryBtn);
        bottomPanel.add(quickSearchBtn);
        bottomPanel.add(viewAllBtn);
        bottomPanel.add(statisticsBtn);
        bottomPanel.add(processRequestsBtn);
        bottomPanel.add(removeEmployeeBtn);
        bottomPanel.add(completeSystemBtn);
        bottomPanel.add(advancedSearchBtn);
        bottomPanel.add(algorithmInfoBtn);
        
        // Status bar
        JPanel statusPanel = new JPanel(new BorderLayout());
        statusPanel.add(statusLabel, BorderLayout.WEST);
        
        // Create a container for bottom panel and status bar
        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.add(bottomPanel, BorderLayout.CENTER);
        southPanel.add(statusPanel, BorderLayout.SOUTH);
        
        // Add panels to main frame
        add(topPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(southPanel, BorderLayout.SOUTH);
        
        // Store button references for event handling
        loadBtn.setActionCommand("LOAD");
        addBtn.setActionCommand("ADD");
        updateBtn.setActionCommand("UPDATE");
        deleteBtn.setActionCommand("DELETE");
        refreshBtn.setActionCommand("REFRESH");
        saveBtn.setActionCommand("SAVE");
        performanceBtn.setActionCommand("PERFORMANCE");
        salaryBtn.setActionCommand("SALARY");
        quickSearchBtn.setActionCommand("QUICK_SEARCH");
        viewAllBtn.setActionCommand("VIEW_ALL");
        statisticsBtn.setActionCommand("STATISTICS");
        processRequestsBtn.setActionCommand("PROCESS_REQUESTS");
        removeEmployeeBtn.setActionCommand("REMOVE_EMPLOYEE");
        completeSystemBtn.setActionCommand("COMPLETE_SYSTEM");
        advancedSearchBtn.setActionCommand("ADVANCED_SEARCH");
        algorithmInfoBtn.setActionCommand("ALGORITHM_INFO");
    }
    
    /**
     * Setup event handlers for GUI components
     */
    private void setupEventHandlers() {
        // Button action listener
        ActionListener buttonListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String command = e.getActionCommand();
                switch (command) {
                    case "LOAD":
                        loadDataFromFile();
                        break;
                    case "ADD":
                        showAddEmployeeDialog();
                        break;
                    case "UPDATE":
                        updateSelectedEmployee();
                        break;
                    case "DELETE":
                        deleteSelectedEmployee();
                        break;
                    case "REFRESH":
                        refreshTable();
                        break;
                    case "SAVE":
                        saveDataToFile();
                        break;
                    case "PERFORMANCE":
                        showPerformanceDialog();
                        break;
                    case "SALARY":
                        showSalaryDialog();
                        break;
                    case "QUICK_SEARCH":
                        showQuickSearchDialog();
                        break;
                    case "VIEW_ALL":
                        showAllEmployees();
                        break;
                    case "STATISTICS":
                        showStatisticsDialog();
                        break;
                    case "PROCESS_REQUESTS":
                        processEmployeeRequests();
                        break;
                    case "REMOVE_EMPLOYEE":
                        showRemoveEmployeeDialog();
                        break;
                    case "COMPLETE_SYSTEM":
                        showCompleteSystemDialog();
                        break;
                    case "ADVANCED_SEARCH":
                        showAdvancedSearchDialog();
                        break;
                    case "ALGORITHM_INFO":
                        showAlgorithmInfoDialog();
                        break;
                }
            }
        };
        
        // Add action listeners to all buttons
        loadBtn.addActionListener(buttonListener);
        addBtn.addActionListener(buttonListener);
        updateBtn.addActionListener(buttonListener);
        deleteBtn.addActionListener(buttonListener);
        refreshBtn.addActionListener(buttonListener);
        saveBtn.addActionListener(buttonListener);
        performanceBtn.addActionListener(buttonListener);
        salaryBtn.addActionListener(buttonListener);
        quickSearchBtn.addActionListener(buttonListener);
        viewAllBtn.addActionListener(buttonListener);
        statisticsBtn.addActionListener(buttonListener);
        processRequestsBtn.addActionListener(buttonListener);
        removeEmployeeBtn.addActionListener(buttonListener);
        completeSystemBtn.addActionListener(buttonListener);
        advancedSearchBtn.addActionListener(buttonListener);
        algorithmInfoBtn.addActionListener(buttonListener);
        
        // Table selection listener
        employeeTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                displaySelectedEmployeeDetails();
            }
        });
        
        // Search field listener
        searchField.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            @Override
            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                performSearch();
            }
            
            @Override
            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                performSearch();
            }
            
            @Override
            public void changedUpdate(javax.swing.event.DocumentEvent e) {
                performSearch();
            }
        });
        
        // Sort combo listener
        sortCombo.addActionListener(e -> performSort());
    }
    
    /**
     * Load initial data and display
     */
    private void loadInitialData() {
        loadDataFromFile();
        updateStatus("Application started. Load data to begin.");
    }
    
    /**
     * Load data from file and refresh table
     */
    private void loadDataFromFile() {
        try {
            ems.loadEmployeesFromFile();
            refreshTable();
            updateStatus("Data loaded successfully from file.");
        } catch (Exception e) {
            showErrorDialog("Error loading data: " + e.getMessage());
        }
    }
    
    /**
     * Save data to file
     */
    private void saveDataToFile() {
        try {
            ems.saveEmployeesToFile();
            updateStatus("Data saved successfully to file.");
        } catch (Exception e) {
            showErrorDialog("Error saving data: " + e.getMessage());
        }
    }
    
    /**
     * Refresh the employee table
     */
    private void refreshTable() {
        tableModel.setRowCount(0); // Clear existing data
        
        List<Employee> employees = ems.getAllEmployees();
        DecimalFormat df = new DecimalFormat("#,##0.00");
        
        for (Employee emp : employees) {
            Object[] row = {
                emp.getEmployeeId(),
                emp.getFullName(),
                emp.getEmployeeType(),
                emp.getDepartment(),
                "$" + df.format(emp.getBaseSalary()),
                emp.getPerformanceRating() + "/5",
                "$" + df.format(emp.calculateSalary())
            };
            tableModel.addRow(row);
        }
        
        updateStatus("Table refreshed. " + employees.size() + " employees displayed.");
    }
    
    /**
     * Display details of selected employee
     */
    private void displaySelectedEmployeeDetails() {
        int selectedRow = employeeTable.getSelectedRow();
        if (selectedRow >= 0) {
            int modelRow = employeeTable.convertRowIndexToModel(selectedRow);
            String employeeId = (String) tableModel.getValueAt(modelRow, 0);
            
            Employee employee = ems.findEmployeeById(employeeId);
            if (employee != null) {
                StringBuilder details = new StringBuilder();
                details.append("EMPLOYEE DETAILS\n");
                details.append("================\n\n");
                details.append("ID: ").append(employee.getEmployeeId()).append("\n");
                details.append("Name: ").append(employee.getFullName()).append("\n");
                details.append("Email: ").append(employee.getEmail()).append("\n");
                details.append("Phone: ").append(employee.getPhoneNumber()).append("\n");
                details.append("Department: ").append(employee.getDepartment()).append("\n");
                details.append("Type: ").append(employee.getEmployeeType()).append("\n");
                details.append("Base Salary: $").append(String.format("%.2f", employee.getBaseSalary())).append("\n");
                details.append("Performance Rating: ").append(employee.getPerformanceRating()).append("/5\n");
                details.append("Calculated Salary: $").append(String.format("%.2f", employee.calculateSalary())).append("\n");
                details.append("Hire Date: ").append(employee.getHireDate()).append("\n\n");
                
                // Add type-specific details
                if (employee instanceof Manager) {
                    Manager manager = (Manager) employee;
                    details.append("MANAGER DETAILS\n");
                    details.append("Team Size: ").append(manager.getTeamSize()).append("\n");
                    details.append("Management Bonus: $").append(String.format("%.2f", manager.getManagementBonus())).append("\n");
                } else if (employee instanceof Regular) {
                    Regular regular = (Regular) employee;
                    details.append("REGULAR EMPLOYEE DETAILS\n");
                    details.append("Years of Experience: ").append(regular.getYearsOfExperience()).append("\n");
                    details.append("Experience Bonus: $").append(String.format("%.2f", regular.getExperienceBonus())).append("\n");
                } else if (employee instanceof Intern) {
                    Intern intern = (Intern) employee;
                    details.append("INTERN DETAILS\n");
                    details.append("University: ").append(intern.getUniversity()).append("\n");
                    details.append("End Date: ").append(intern.getInternshipEndDate()).append("\n");
                    details.append("Stipend: $").append(String.format("%.2f", intern.getStipend())).append("\n");
                }
                
                detailsArea.setText(details.toString());
            }
        }
    }
    
    /**
     * Show add employee dialog
     */
    private void showAddEmployeeDialog() {
        AddEmployeeDialog dialog = new AddEmployeeDialog(this, ems);
        dialog.setVisible(true);
        if (dialog.isEmployeeAdded()) {
            refreshTable();
            updateStatus("Employee added successfully.");
        }
    }
    
    /**
     * Update selected employee
     */
    private void updateSelectedEmployee() {
        int selectedRow = employeeTable.getSelectedRow();
        if (selectedRow < 0) {
            showErrorDialog("Please select an employee to update.");
            return;
        }
        
        int modelRow = employeeTable.convertRowIndexToModel(selectedRow);
        String employeeId = (String) tableModel.getValueAt(modelRow, 0);
        
        Employee employee = ems.findEmployeeById(employeeId);
        if (employee != null) {
            UpdateEmployeeDialog dialog = new UpdateEmployeeDialog(this, ems, employee);
            dialog.setVisible(true);
            if (dialog.isEmployeeUpdated()) {
                refreshTable();
                displaySelectedEmployeeDetails();
                updateStatus("Employee updated successfully.");
            }
        }
    }
    
    /**
     * Delete selected employee
     */
    private void deleteSelectedEmployee() {
        int selectedRow = employeeTable.getSelectedRow();
        if (selectedRow < 0) {
            showErrorDialog("Please select an employee to delete.");
            return;
        }
        
        int modelRow = employeeTable.convertRowIndexToModel(selectedRow);
        String employeeId = (String) tableModel.getValueAt(modelRow, 0);
        
        Employee employee = ems.findEmployeeById(employeeId);
        if (employee != null) {
            int result = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete employee " + employee.getFullName() + "?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);
            
            if (result == JOptionPane.YES_OPTION) {
                ems.deleteEmployee(employeeId);
                refreshTable();
                detailsArea.setText("");
                updateStatus("Employee deleted successfully.");
            }
        }
    }
    
    /**
     * Show performance records dialog
     */
    private void showPerformanceDialog() {
        int selectedRow = employeeTable.getSelectedRow();
        if (selectedRow < 0) {
            showErrorDialog("Please select an employee to view performance records.");
            return;
        }
        
        int modelRow = employeeTable.convertRowIndexToModel(selectedRow);
        String employeeId = (String) tableModel.getValueAt(modelRow, 0);
        
        PerformanceDialog dialog = new PerformanceDialog(this, ems, employeeId);
        dialog.setVisible(true);
        
        // Refresh the main table to show any performance changes
        refreshTable();
    }
    
    /**
     * Show salary records dialog
     */
    private void showSalaryDialog() {
        int selectedRow = employeeTable.getSelectedRow();
        if (selectedRow < 0) {
            showErrorDialog("Please select an employee to view salary records.");
            return;
        }
        
        int modelRow = employeeTable.convertRowIndexToModel(selectedRow);
        String employeeId = (String) tableModel.getValueAt(modelRow, 0);
        
        SalaryDialog dialog = new SalaryDialog(this, ems, employeeId);
        dialog.setVisible(true);
        
        // Refresh the main table to show any salary changes (bonuses/fines)
        refreshTable();
    }
    
    /**
     * Perform search based on search field and type
     */
    private void performSearch() {
        String searchText = searchField.getText().trim();
        String searchType = (String) searchTypeCombo.getSelectedItem();
        
        if (searchText.isEmpty()) {
            tableSorter.setRowFilter(null);
            return;
        }
        
        RowFilter<DefaultTableModel, Object> filter = new RowFilter<DefaultTableModel, Object>() {
            @Override
            public boolean include(Entry<? extends DefaultTableModel, ? extends Object> entry) {
                String text = searchText.toLowerCase();
                
                switch (searchType) {
                    case "ID":
                        return entry.getStringValue(0).toLowerCase().contains(text);
                    case "Name":
                        return entry.getStringValue(1).toLowerCase().contains(text);
                    case "Department":
                        return entry.getStringValue(3).toLowerCase().contains(text);
                    case "Type":
                        return entry.getStringValue(2).toLowerCase().contains(text);
                    case "All":
                    default:
                        for (int i = 0; i < entry.getValueCount(); i++) {
                            if (entry.getStringValue(i).toLowerCase().contains(text)) {
                                return true;
                            }
                        }
                        return false;
                }
            }
        };
        
        tableSorter.setRowFilter(filter);
    }
    
    /**
     * Perform sorting based on selected criteria
     */
    private void performSort() {
        String sortType = (String) sortCombo.getSelectedItem();
        
        switch (sortType) {
            case "Name":
                tableSorter.setSortKeys(Arrays.asList(new RowSorter.SortKey(1, SortOrder.ASCENDING)));
                break;
            case "Salary":
                tableSorter.setSortKeys(Arrays.asList(new RowSorter.SortKey(6, SortOrder.DESCENDING)));
                break;
            case "Performance":
                tableSorter.setSortKeys(Arrays.asList(new RowSorter.SortKey(5, SortOrder.DESCENDING)));
                break;
            case "Department":
                tableSorter.setSortKeys(Arrays.asList(new RowSorter.SortKey(3, SortOrder.ASCENDING)));
                break;
            case "Type":
                tableSorter.setSortKeys(Arrays.asList(new RowSorter.SortKey(2, SortOrder.ASCENDING)));
                break;
            case "None":
            default:
                tableSorter.setSortKeys(null);
                break;
        }
    }
    
    /**
     * Update status label
     */
    private void updateStatus(String message) {
        statusLabel.setText(message);
    }
    
    /**
     * Show advanced search dialog
     */
    private void showAdvancedSearchDialog() {
        AdvancedSearchDialog dialog = new AdvancedSearchDialog(this, ems);
        dialog.setVisible(true);
        if (dialog.hasSearchResults()) {
            displaySearchResults(dialog.getSearchResults());
        }
    }
    
    /**
     * Show algorithm information dialog
     */
    private void showAlgorithmInfoDialog() {
        AlgorithmInfoDialog dialog = new AlgorithmInfoDialog(this, ems);
        dialog.setVisible(true);
    }
    
    /**
     * Display search results in the table
     */
    private void displaySearchResults(List<Employee> results) {
        tableModel.setRowCount(0); // Clear existing data
        
        DecimalFormat df = new DecimalFormat("#,##0.00");
        
        for (Employee emp : results) {
            Object[] row = {
                emp.getEmployeeId(),
                emp.getFullName(),
                emp.getEmployeeType(),
                emp.getDepartment(),
                "$" + df.format(emp.getBaseSalary()),
                emp.getPerformanceRating() + "/5",
                "$" + df.format(emp.calculateSalary())
            };
            tableModel.addRow(row);
        }
        
        updateStatus("Search completed. " + results.size() + " employees found.");
    }
    
    /**
     * Show error dialog
     */
    private void showErrorDialog(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
    
    /**
     * Show quick search dialog with basic search options
     */
    private void showQuickSearchDialog() {
        QuickSearchDialog dialog = new QuickSearchDialog(this, ems);
        dialog.setVisible(true);
        if (dialog.hasSearchResults()) {
            displaySearchResults(dialog.getSearchResults());
        }
    }
    
    /**
     * Show all employees in a dedicated dialog
     */
    private void showAllEmployees() {
        List<Employee> allEmployees = ems.getAllEmployees();
        if (allEmployees.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No employees found in the system!", 
                "No Data", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        AllEmployeesDialog dialog = new AllEmployeesDialog(this, ems, allEmployees);
        dialog.setVisible(true);
    }
    
    /**
     * Show system statistics dialog
     */
    private void showStatisticsDialog() {
        StatisticsDialog dialog = new StatisticsDialog(this, ems);
        dialog.setVisible(true);
    }
    
    /**
     * Process employee requests
     */
    private void processEmployeeRequests() {
        try {
            ems.processEmployeeRequests();
            updateStatus("Employee requests processed successfully.");
            JOptionPane.showMessageDialog(this, "Employee requests processed successfully!", 
                "Process Complete", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            showErrorDialog("Error processing employee requests: " + e.getMessage());
        }
    }
    
    /**
     * Show remove employee dialog
     */
    private void showRemoveEmployeeDialog() {
        RemoveEmployeeDialog dialog = new RemoveEmployeeDialog(this, ems);
        dialog.setVisible(true);
        if (dialog.isEmployeeRemoved()) {
            refreshTable();
            updateStatus("Employee removed successfully.");
        }
    }
    
    /**
     * Show complete system operations dialog
     */
    private void showCompleteSystemDialog() {
        CompleteSystemDialog dialog = new CompleteSystemDialog(this, ems);
        dialog.setVisible(true);
        if (dialog.isSystemUpdated()) {
            refreshTable();
            updateStatus("System operations completed successfully.");
        }
    }
    
    /**
     * Show the GUI
     */
    public void showGUI() {
        // Ensure the window is properly displayed
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
        toFront();
        requestFocus();
    }
}
