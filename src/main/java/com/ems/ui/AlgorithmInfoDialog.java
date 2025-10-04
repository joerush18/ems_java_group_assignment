package com.ems.ui;

import com.ems.service.EmployeeManagementSystem;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Map;

/**
 * Dialog for displaying algorithm complexity information
 */
public class AlgorithmInfoDialog extends JDialog {
    
    private EmployeeManagementSystem ems;
    private JTable complexityTable;
    private DefaultTableModel tableModel;
    
    public AlgorithmInfoDialog(JFrame parent, EmployeeManagementSystem ems) {
        super(parent, "Algorithm Complexity Information", true);
        this.ems = ems;
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        loadComplexityData();
        pack();
        setLocationRelativeTo(parent);
    }
    
    private void initializeComponents() {
        String[] columnNames = {"Algorithm", "Time Complexity", "Space Complexity", "Stable", "Best Case", "Worst Case"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        complexityTable = new JTable(tableModel);
        complexityTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Set column widths
        complexityTable.getColumnModel().getColumn(0).setPreferredWidth(200);
        complexityTable.getColumnModel().getColumn(1).setPreferredWidth(150);
        complexityTable.getColumnModel().getColumn(2).setPreferredWidth(120);
        complexityTable.getColumnModel().getColumn(3).setPreferredWidth(80);
        complexityTable.getColumnModel().getColumn(4).setPreferredWidth(100);
        complexityTable.getColumnModel().getColumn(5).setPreferredWidth(100);
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Table panel
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.add(new JScrollPane(complexityTable), BorderLayout.CENTER);
        tablePanel.setBorder(BorderFactory.createTitledBorder("Algorithm Complexity Analysis"));
        
        // Information panel
        JPanel infoPanel = new JPanel(new BorderLayout());
        infoPanel.setBorder(BorderFactory.createTitledBorder("Algorithm Selection Rationale"));
        
        JTextArea infoText = new JTextArea(8, 50);
        infoText.setEditable(false);
        infoText.setWrapStyleWord(true);
        infoText.setLineWrap(true);
        infoText.setText(getAlgorithmRationale());
        
        infoPanel.add(new JScrollPane(infoText), BorderLayout.CENTER);
        
        // Optimization suggestions panel
        JPanel optimizationPanel = new JPanel(new BorderLayout());
        optimizationPanel.setBorder(BorderFactory.createTitledBorder("Optimization Suggestions"));
        
        JTextArea optimizationText = new JTextArea(6, 50);
        optimizationText.setEditable(false);
        optimizationText.setWrapStyleWord(true);
        optimizationText.setLineWrap(true);
        optimizationText.setText(getOptimizationSuggestions());
        
        optimizationPanel.add(new JScrollPane(optimizationText), BorderLayout.CENTER);
        
        // Main layout
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(tablePanel, BorderLayout.CENTER);
        
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(infoPanel, BorderLayout.CENTER);
        bottomPanel.add(optimizationPanel, BorderLayout.SOUTH);
        
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        // Close button
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton closeButton = new JButton("Close");
        buttonPanel.add(closeButton);
        
        add(mainPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        
        // Store button reference
        closeButton.setActionCommand("CLOSE");
    }
    
    private void setupEventHandlers() {
        ActionListener buttonListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if ("CLOSE".equals(e.getActionCommand())) {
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
    
    private void loadComplexityData() {
        Map<String, Map<String, String>> complexityInfo = ems.getAlgorithmComplexityInfo();
        
        for (Map.Entry<String, Map<String, String>> entry : complexityInfo.entrySet()) {
            String algorithm = entry.getKey();
            Map<String, String> details = entry.getValue();
            
            Object[] row = {
                algorithm,
                details.get("Time Complexity"),
                details.get("Space Complexity"),
                details.get("Stable"),
                details.get("Best Case"),
                details.get("Worst Case")
            };
            tableModel.addRow(row);
        }
    }
    
    private String getAlgorithmRationale() {
        return "ALGORITHM SELECTION RATIONALE:\n\n" +
               "1. MERGE SORT (Name Sorting):\n" +
               "   - Chosen for stable sorting of employee names\n" +
               "   - Guaranteed O(n log n) performance regardless of input\n" +
               "   - Maintains relative order of equal elements\n" +
               "   - Suitable for alphabetical sorting requirements\n\n" +
               "2. QUICK SORT (Salary Sorting):\n" +
               "   - Optimal for salary-based sorting (typically random distribution)\n" +
               "   - In-place sorting with O(log n) space complexity\n" +
               "   - Excellent average-case performance O(n log n)\n" +
               "   - Efficient for large datasets\n\n" +
               "3. HEAP SORT (Performance Sorting):\n" +
               "   - Guaranteed O(n log n) time complexity\n" +
               "   - In-place sorting with O(1) space complexity\n" +
               "   - Consistent performance regardless of input distribution\n" +
               "   - Ideal for performance rating sorting\n\n" +
               "4. INSERTION SORT (Department Sorting):\n" +
               "   - Simple and efficient for small datasets\n" +
               "   - Stable sorting algorithm\n" +
               "   - Excellent for nearly sorted data\n" +
               "   - Low overhead for department-based grouping\n\n" +
               "5. BINARY SEARCH (ID Lookup):\n" +
               "   - O(log n) time complexity for ID-based searches\n" +
               "   - Optimal for sorted employee ID lookups\n" +
               "   - Significantly faster than linear search for large datasets\n\n" +
               "6. LINEAR SEARCH (Multi-criteria):\n" +
               "   - Flexible for complex search criteria\n" +
               "   - No sorting prerequisites required\n" +
               "   - Suitable for range queries and multiple conditions";
    }
    
    private String getOptimizationSuggestions() {
        return "OPTIMIZATION SUGGESTIONS:\n\n" +
               "1. DATABASE INTEGRATION:\n" +
               "   - Replace file-based storage with database (MySQL/PostgreSQL)\n" +
               "   - Implement indexed searches for O(log n) lookups\n" +
               "   - Use SQL queries for complex filtering and sorting\n\n" +
               "2. CACHING STRATEGIES:\n" +
               "   - Implement LRU cache for frequently accessed employees\n" +
               "   - Cache sorted lists to avoid repeated sorting operations\n" +
               "   - Use HashMap for O(1) employee ID lookups\n\n" +
               "3. ALGORITHM IMPROVEMENTS:\n" +
               "   - Use TimSort (hybrid stable sort) for better performance\n" +
               "   - Implement parallel sorting for large datasets\n" +
               "   - Use radix sort for integer-based sorting (performance ratings)\n\n" +
               "4. DATA STRUCTURE OPTIMIZATION:\n" +
               "   - Use TreeMap for automatic sorting by key\n" +
               "   - Implement B-tree for large-scale data management\n" +
               "   - Use Bloom filters for fast existence checks\n\n" +
               "5. MEMORY OPTIMIZATION:\n" +
               "   - Implement lazy loading for large datasets\n" +
               "   - Use object pooling to reduce garbage collection\n" +
               "   - Implement pagination for large result sets";
    }
}
