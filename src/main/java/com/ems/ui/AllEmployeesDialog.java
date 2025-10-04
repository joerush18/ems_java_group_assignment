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
 * Dialog for displaying all employees with detailed information
 */
public class AllEmployeesDialog extends JDialog {
    
    private EmployeeManagementSystem ems;
    private List<Employee> employees;
    private JTable employeeTable;
    private DefaultTableModel tableModel;
    
    public AllEmployeesDialog(JFrame parent, EmployeeManagementSystem ems, List<Employee> employees) {
        super(parent, "All Employees (" + employees.size() + " total)", true);
        this.ems = ems;
        this.employees = employees;
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        loadEmployeeData();
        pack();
        setLocationRelativeTo(parent);
        setSize(1000, 600);
    }
    
    private void initializeComponents() {
        String[] columnNames = {
            "ID", "Name", "Type", "Department", "Base Salary", "Performance", "Total Salary", "Email", "Phone"
        };
        
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        employeeTable = new JTable(tableModel);
        employeeTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Set column widths
        employeeTable.getColumnModel().getColumn(0).setPreferredWidth(80);  // ID
        employeeTable.getColumnModel().getColumn(1).setPreferredWidth(150); // Name
        employeeTable.getColumnModel().getColumn(2).setPreferredWidth(80);  // Type
        employeeTable.getColumnModel().getColumn(3).setPreferredWidth(120); // Department
        employeeTable.getColumnModel().getColumn(4).setPreferredWidth(100); // Base Salary
        employeeTable.getColumnModel().getColumn(5).setPreferredWidth(80);  // Performance
        employeeTable.getColumnModel().getColumn(6).setPreferredWidth(100); // Total Salary
        employeeTable.getColumnModel().getColumn(7).setPreferredWidth(200); // Email
        employeeTable.getColumnModel().getColumn(8).setPreferredWidth(120); // Phone
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Table panel
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.add(new JScrollPane(employeeTable), BorderLayout.CENTER);
        tablePanel.setBorder(BorderFactory.createTitledBorder("Employee List"));
        
        // Summary panel
        JPanel summaryPanel = new JPanel(new GridLayout(0, 2, 10, 5));
        summaryPanel.setBorder(BorderFactory.createTitledBorder("Summary"));
        
        // Calculate summary statistics
        int totalEmployees = employees.size();
        int managers = 0, regulars = 0, interns = 0;
        double totalSalary = 0, avgSalary = 0;
        
        for (Employee emp : employees) {
            totalSalary += emp.calculateSalary();
            switch (emp.getEmployeeType()) {
                case "Manager": managers++; break;
                case "Regular": regulars++; break;
                case "Intern": interns++; break;
            }
        }
        
        if (totalEmployees > 0) {
            avgSalary = totalSalary / totalEmployees;
        }
        
        summaryPanel.add(new JLabel("Total Employees:"));
        summaryPanel.add(new JLabel(String.valueOf(totalEmployees)));
        summaryPanel.add(new JLabel("Managers:"));
        summaryPanel.add(new JLabel(String.valueOf(managers)));
        summaryPanel.add(new JLabel("Regular Employees:"));
        summaryPanel.add(new JLabel(String.valueOf(regulars)));
        summaryPanel.add(new JLabel("Interns:"));
        summaryPanel.add(new JLabel(String.valueOf(interns)));
        summaryPanel.add(new JLabel("Total Salary Cost:"));
        summaryPanel.add(new JLabel("$" + new DecimalFormat("#,##0.00").format(totalSalary)));
        summaryPanel.add(new JLabel("Average Salary:"));
        summaryPanel.add(new JLabel("$" + new DecimalFormat("#,##0.00").format(avgSalary)));
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton refreshBtn = new JButton("🔄 Refresh");
        JButton exportBtn = new JButton("📄 Export Data");
        JButton closeBtn = new JButton("❌ Close");
        
        buttonPanel.add(refreshBtn);
        buttonPanel.add(exportBtn);
        buttonPanel.add(closeBtn);
        
        // Main layout
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(tablePanel, BorderLayout.CENTER);
        mainPanel.add(summaryPanel, BorderLayout.SOUTH);
        
        add(mainPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        
        // Store button references
        refreshBtn.setActionCommand("REFRESH");
        exportBtn.setActionCommand("EXPORT");
        closeBtn.setActionCommand("CLOSE");
    }
    
    private void setupEventHandlers() {
        ActionListener buttonListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String command = e.getActionCommand();
                switch (command) {
                    case "REFRESH":
                        refreshData();
                        break;
                    case "EXPORT":
                        exportData();
                        break;
                    case "CLOSE":
                        dispose();
                        break;
                }
            }
        };
        
        // Add listeners to buttons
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
    
    private void loadEmployeeData() {
        tableModel.setRowCount(0);
        
        DecimalFormat df = new DecimalFormat("#,##0.00");
        
        for (Employee emp : employees) {
            Object[] row = {
                emp.getEmployeeId(),
                emp.getFullName(),
                emp.getEmployeeType(),
                emp.getDepartment(),
                "$" + df.format(emp.getBaseSalary()),
                emp.getPerformanceRating() + "/5",
                "$" + df.format(emp.calculateSalary()),
                emp.getEmail(),
                emp.getPhoneNumber()
            };
            tableModel.addRow(row);
        }
    }
    
    private void refreshData() {
        employees = ems.getAllEmployees();
        loadEmployeeData();
        setTitle("All Employees (" + employees.size() + " total)");
        JOptionPane.showMessageDialog(this, "Data refreshed successfully!", "Refresh Complete", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void exportData() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Export Employee Data");
        fileChooser.setSelectedFile(new java.io.File("employee_export.csv"));
        
        if (fileChooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                java.io.File file = fileChooser.getSelectedFile();
                // Simple CSV export
                java.io.PrintWriter writer = new java.io.PrintWriter(file);
                writer.println("ID,Name,Type,Department,Base Salary,Performance,Total Salary,Email,Phone");
                
                for (Employee emp : employees) {
                    writer.printf("%s,%s,%s,%s,%.2f,%d,%.2f,%s,%s%n",
                        emp.getEmployeeId(),
                        emp.getFullName(),
                        emp.getEmployeeType(),
                        emp.getDepartment(),
                        emp.getBaseSalary(),
                        emp.getPerformanceRating(),
                        emp.calculateSalary(),
                        emp.getEmail(),
                        emp.getPhoneNumber()
                    );
                }
                writer.close();
                
                JOptionPane.showMessageDialog(this, "Data exported successfully to " + file.getName(), 
                    "Export Complete", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error exporting data: " + e.getMessage(), 
                    "Export Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
