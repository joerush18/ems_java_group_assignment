package com.ems.ui;

import com.ems.model.Employee;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Dialog for issuing appreciation letters to employees
 */
public class AppreciationLetterDialog extends JDialog {
    private Employee employee;
    private double avgRating;
    private JTextArea letterArea;
    private JButton generateBtn;
    private JButton printBtn;
    private JButton emailBtn;
    private JButton closeBtn;
    
    public AppreciationLetterDialog(JFrame parent, Employee employee, double avgRating) {
        super(parent, "Appreciation Letter - " + employee.getFullName(), true);
        this.employee = employee;
        this.avgRating = avgRating;
        
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        generateAppreciationLetter();
        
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
        headerPanel.setBackground(new Color(212, 237, 218));
        
        JLabel titleLabel = new JLabel("🏆 APPRECIATION LETTER");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setForeground(new Color(40, 167, 69));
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
                generateAppreciationLetter();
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
    
    private void generateAppreciationLetter() {
        String currentDate = LocalDate.now().format(DateTimeFormatter.ofPattern("MMMM dd, yyyy"));
        
        StringBuilder letter = new StringBuilder();
        letter.append("APPRECIATION LETTER\n");
        letter.append("=".repeat(50)).append("\n\n");
        
        letter.append("Date: ").append(currentDate).append("\n\n");
        
        letter.append("To: ").append(employee.getFullName()).append("\n");
        letter.append("Employee ID: ").append(employee.getEmployeeId()).append("\n");
        letter.append("Department: ").append(employee.getDepartment()).append("\n");
        letter.append("Email: ").append(employee.getEmail()).append("\n\n");
        
        letter.append("Subject: Recognition for Outstanding Performance\n\n");
        
        letter.append("Dear ").append(employee.getFullName()).append(",\n\n");
        
        letter.append("It is with great pleasure that we write to express our sincere appreciation for your ");
        letter.append("exceptional performance and dedication to our company. Your outstanding work has not ");
        letter.append("gone unnoticed, and we are proud to have you as a valued member of our team.\n\n");
        
        letter.append("Performance Recognition:\n");
        letter.append("• Your average performance rating of ").append(String.format("%.1f", avgRating)).append("/5.0 demonstrates excellence\n");
        letter.append("• Consistent high-quality work and professional attitude\n");
        letter.append("• Positive impact on team productivity and morale\n");
        letter.append("• Exemplary commitment to company values and goals\n\n");
        
        letter.append("Specific Achievements:\n");
        letter.append("• Maintained exceptional performance standards consistently\n");
        letter.append("• Demonstrated leadership qualities and initiative\n");
        letter.append("• Contributed significantly to team success\n");
        letter.append("• Showed dedication to continuous improvement\n\n");
        
        letter.append("Impact on Organization:\n");
        letter.append("Your outstanding performance has contributed to:\n");
        letter.append("• Enhanced team productivity and efficiency\n");
        letter.append("• Positive work environment and team morale\n");
        letter.append("• Achievement of departmental and organizational goals\n");
        letter.append("• Setting a positive example for other team members\n\n");
        
        letter.append("Recognition and Rewards:\n");
        letter.append("• This appreciation letter will be placed in your employee file\n");
        letter.append("• Recognition in company communications\n");
        letter.append("• Consideration for future advancement opportunities\n");
        letter.append("• Eligibility for performance-based bonuses\n\n");
        
        letter.append("Future Expectations:\n");
        letter.append("We encourage you to continue your excellent work and consider:\n");
        letter.append("• Mentoring other team members\n");
        letter.append("• Taking on additional responsibilities\n");
        letter.append("• Participating in leadership development programs\n");
        letter.append("• Sharing best practices with the team\n\n");
        
        letter.append("Thank you for your outstanding contribution to our company. Your dedication, ");
        letter.append("professionalism, and commitment to excellence serve as an inspiration to us all. ");
        letter.append("We look forward to your continued success and growth within our organization.\n\n");
        
        letter.append("Congratulations on this well-deserved recognition!\n\n");
        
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
            JOptionPane.showMessageDialog(this, "Appreciation letter sent to printer successfully!", 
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
                "Appreciation letter has been sent to:\n" + employee.getEmail() + "\n\n" +
                "Subject: Recognition for Outstanding Performance - Appreciation Letter", 
                "Email Sent", JOptionPane.INFORMATION_MESSAGE);
                
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error sending email: " + e.getMessage(), 
                "Email Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}

