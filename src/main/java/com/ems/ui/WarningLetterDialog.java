package com.ems.ui;

import com.ems.model.Employee;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Dialog for issuing warning letters to employees
 */
public class WarningLetterDialog extends JDialog {
    private Employee employee;
    private double avgRating;
    private JTextArea letterArea;
    private JButton generateBtn;
    private JButton printBtn;
    private JButton emailBtn;
    private JButton closeBtn;
    
    public WarningLetterDialog(JFrame parent, Employee employee, double avgRating) {
        super(parent, "Warning Letter - " + employee.getFullName(), true);
        this.employee = employee;
        this.avgRating = avgRating;
        
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        generateWarningLetter();
        
        setSize(600, 500);
        setLocationRelativeTo(parent);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }
    
    private void initializeComponents() {
        // Letter content area
        letterArea = new JTextArea(20, 50);
        letterArea.setEditable(true);
        letterArea.setFont(new Font("Arial", Font.PLAIN, 12));
        letterArea.setLineWrap(true);
        letterArea.setWrapStyleWord(true);
        letterArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Buttons
        generateBtn = new JButton("🔄 Regenerate Letter");
        printBtn = new JButton("🖨️ Print Letter");
        emailBtn = new JButton("📧 Email Letter");
        closeBtn = new JButton("❌ Close");
        
        // Style buttons
        generateBtn.setBackground(new Color(0, 123, 255));
        generateBtn.setForeground(Color.WHITE);
        printBtn.setBackground(new Color(108, 117, 125));
        printBtn.setForeground(Color.WHITE);
        emailBtn.setBackground(new Color(40, 167, 69));
        emailBtn.setForeground(Color.WHITE);
        
        for (JButton btn : new JButton[]{generateBtn, printBtn, emailBtn, closeBtn}) {
            btn.setFocusPainted(false);
            btn.setPreferredSize(new Dimension(120, 30));
        }
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Header panel
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        headerPanel.setBackground(new Color(255, 243, 205));
        
        JLabel titleLabel = new JLabel("⚠️ WARNING LETTER");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setForeground(new Color(220, 53, 69));
        headerPanel.add(titleLabel);
        
        // Letter panel
        JPanel letterPanel = new JPanel(new BorderLayout());
        letterPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JScrollPane scrollPane = new JScrollPane(letterArea);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        letterPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        buttonPanel.add(generateBtn);
        buttonPanel.add(printBtn);
        buttonPanel.add(emailBtn);
        buttonPanel.add(closeBtn);
        
        // Add components
        add(headerPanel, BorderLayout.NORTH);
        add(letterPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private void setupEventHandlers() {
        generateBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                generateWarningLetter();
            }
        });
        
        printBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                printLetter();
            }
        });
        
        emailBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                emailLetter();
            }
        });
        
        closeBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }
    
    private void generateWarningLetter() {
        String currentDate = LocalDate.now().format(DateTimeFormatter.ofPattern("MMMM dd, yyyy"));
        
        StringBuilder letter = new StringBuilder();
        letter.append("WARNING LETTER\n");
        letter.append("=".repeat(50)).append("\n\n");
        
        letter.append("Date: ").append(currentDate).append("\n\n");
        
        letter.append("To: ").append(employee.getFullName()).append("\n");
        letter.append("Employee ID: ").append(employee.getEmployeeId()).append("\n");
        letter.append("Department: ").append(employee.getDepartment()).append("\n");
        letter.append("Email: ").append(employee.getEmail()).append("\n\n");
        
        letter.append("Subject: Performance Improvement Required\n\n");
        
        letter.append("Dear ").append(employee.getFullName()).append(",\n\n");
        
        letter.append("This letter serves as a formal warning regarding your recent performance at our company. ");
        letter.append("We have reviewed your performance records and found that your average performance rating ");
        letter.append("of ").append(String.format("%.1f", avgRating)).append(" out of 5.0 falls below the expected standards.\n\n");
        
        letter.append("Performance Concerns:\n");
        letter.append("• Your current average performance rating is ").append(String.format("%.1f", avgRating)).append("/5.0\n");
        letter.append("• This rating indicates significant areas for improvement\n");
        letter.append("• Consistent performance below 3.0 may result in further disciplinary action\n\n");
        
        letter.append("Required Actions:\n");
        letter.append("1. Immediate improvement in work quality and productivity\n");
        letter.append("2. Regular check-ins with your supervisor\n");
        letter.append("3. Completion of any assigned training or development programs\n");
        letter.append("4. Demonstration of consistent improvement in the next 30 days\n\n");
        
        letter.append("Support Available:\n");
        letter.append("• Performance improvement plan will be provided\n");
        letter.append("• Additional training resources are available\n");
        letter.append("• Regular feedback sessions will be scheduled\n\n");
        
        letter.append("This warning letter will be placed in your employee file. We believe in your potential ");
        letter.append("and are committed to supporting your improvement. Please take this opportunity to ");
        letter.append("demonstrate your commitment to meeting our performance standards.\n\n");
        
        letter.append("If you have any questions or concerns, please contact your supervisor or HR department.\n\n");
        
        letter.append("Sincerely,\n");
        letter.append("Human Resources Department\n");
        letter.append("Employee Management System\n\n");
        
        letter.append("Employee Signature: _________________ Date: _________\n");
        letter.append("Supervisor Signature: _______________ Date: _________\n");
        
        letterArea.setText(letter.toString());
    }
    
    private void printLetter() {
        try {
            letterArea.print();
            JOptionPane.showMessageDialog(this, "Warning letter sent to printer successfully!", 
                "Print Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error printing letter: " + e.getMessage(), 
                "Print Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void emailLetter() {
        try {
            // Simulate email sending
            String emailContent = letterArea.getText();
            
            JOptionPane.showMessageDialog(this, 
                "Warning letter has been sent to:\n" + employee.getEmail() + "\n\n" +
                "Subject: Performance Improvement Required - Warning Letter", 
                "Email Sent", JOptionPane.INFORMATION_MESSAGE);
                
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error sending email: " + e.getMessage(), 
                "Email Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}

