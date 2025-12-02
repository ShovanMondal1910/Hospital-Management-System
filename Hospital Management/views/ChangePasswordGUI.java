package views;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import controllers.PasswordController;

public class ChangePasswordGUI extends JDialog {
    
    private JPasswordField currentPasswordField;
    private JPasswordField newPasswordField;
    private JPasswordField confirmPasswordField;
    private JButton changePasswordBtn;
    private JButton cancelBtn;
    
    private String userId;
    private String userType;
    
    private final Color PRIMARY_COLOR = new Color(41, 128, 185);
    private final Color SUCCESS_COLOR = new Color(46, 204, 113);
    private final Color BACKGROUND_COLOR = new Color(236, 240, 241);
    
    public ChangePasswordGUI(JFrame parent, String userId, String phoneNumber, String userType) {
        super(parent, "Change Password", true);
        this.userId = userId;
        this.userType = userType;
        
        setSize(500, 450);
        setLocationRelativeTo(parent);
        setResizable(false);
        getContentPane().setBackground(BACKGROUND_COLOR);
        
        initComponents();
        setVisible(true);
    }
    
    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(0, 20));
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(new EmptyBorder(25, 30, 25, 30));
        
        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("🔒 Change Password");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        
        JLabel subtitleLabel = new JLabel("Update your account password");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitleLabel.setForeground(new Color(255, 255, 255, 200));
        
        JPanel textPanel = new JPanel(new GridLayout(2, 1, 0, 5));
        textPanel.setBackground(PRIMARY_COLOR);
        textPanel.add(titleLabel);
        textPanel.add(subtitleLabel);
        
        headerPanel.add(textPanel, BorderLayout.CENTER);
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Form Panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(220, 220, 220), 1),
            new EmptyBorder(25, 25, 25, 25)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 0, 8, 0);
        gbc.gridx = 0;
        gbc.weightx = 1.0;
        
        // User Info
        gbc.gridy = 0;
        JLabel userInfoLabel = new JLabel("User ID: " + userId + " (" + userType + ")");
        userInfoLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        userInfoLabel.setForeground(new Color(52, 73, 94));
        formPanel.add(userInfoLabel, gbc);
        
        gbc.gridy++;
        formPanel.add(Box.createVerticalStrut(10), gbc);
        
        // Current Password
        gbc.gridy++;
        JLabel currentPasswordLabel = new JLabel("Current Password:");
        currentPasswordLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        formPanel.add(currentPasswordLabel, gbc);
        
        gbc.gridy++;
        currentPasswordField = new JPasswordField();
        currentPasswordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        currentPasswordField.setPreferredSize(new Dimension(0, 35));
        formPanel.add(currentPasswordField, gbc);
        
        // New Password
        gbc.gridy++;
        JLabel newPasswordLabel = new JLabel("New Password:");
        newPasswordLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        formPanel.add(newPasswordLabel, gbc);
        
        gbc.gridy++;
        newPasswordField = new JPasswordField();
        newPasswordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        newPasswordField.setPreferredSize(new Dimension(0, 35));
        formPanel.add(newPasswordField, gbc);
        
        // Confirm Password
        gbc.gridy++;
        JLabel confirmPasswordLabel = new JLabel("Confirm New Password:");
        confirmPasswordLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        formPanel.add(confirmPasswordLabel, gbc);
        
        gbc.gridy++;
        confirmPasswordField = new JPasswordField();
        confirmPasswordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        confirmPasswordField.setPreferredSize(new Dimension(0, 35));
        formPanel.add(confirmPasswordField, gbc);
        
        mainPanel.add(formPanel, BorderLayout.CENTER);
        
        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonPanel.setBackground(BACKGROUND_COLOR);
        
        cancelBtn = new JButton("Cancel");
        cancelBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        cancelBtn.setBackground(new Color(149, 165, 166));
        cancelBtn.setForeground(Color.WHITE);
        cancelBtn.setFocusPainted(false);
        cancelBtn.setBorderPainted(false);
        cancelBtn.setPreferredSize(new Dimension(120, 40));
        cancelBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        cancelBtn.addActionListener(e -> dispose());
        
        changePasswordBtn = new JButton("Change Password");
        changePasswordBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        changePasswordBtn.setBackground(SUCCESS_COLOR);
        changePasswordBtn.setForeground(Color.WHITE);
        changePasswordBtn.setFocusPainted(false);
        changePasswordBtn.setBorderPainted(false);
        changePasswordBtn.setPreferredSize(new Dimension(180, 40));
        changePasswordBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        changePasswordBtn.addActionListener(e -> handlePasswordChange());
        
        // Hover effects
        cancelBtn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                cancelBtn.setBackground(new Color(149, 165, 166).brighter());
            }
            public void mouseExited(MouseEvent evt) {
                cancelBtn.setBackground(new Color(149, 165, 166));
            }
        });
        
        changePasswordBtn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                changePasswordBtn.setBackground(SUCCESS_COLOR.brighter());
            }
            public void mouseExited(MouseEvent evt) {
                changePasswordBtn.setBackground(SUCCESS_COLOR);
            }
        });
        
        buttonPanel.add(cancelBtn);
        buttonPanel.add(changePasswordBtn);
        
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private void handlePasswordChange() {
        String currentPassword = new String(currentPasswordField.getPassword());
        String newPassword = new String(newPasswordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());
        
        // Validation
        if (currentPassword.isEmpty() || newPassword.isEmpty() || confirmPassword.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "All fields are required!",
                "Validation Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (newPassword.length() < 6) {
            JOptionPane.showMessageDialog(this,
                "New password must be at least 6 characters long!",
                "Validation Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (!newPassword.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this,
                "New password and confirm password do not match!",
                "Validation Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (currentPassword.equals(newPassword)) {
            JOptionPane.showMessageDialog(this,
                "New password must be different from current password!",
                "Validation Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Verify current password
        PasswordController passwordController = new PasswordController();
        if (!passwordController.verifyPassword(userId, currentPassword)) {
            JOptionPane.showMessageDialog(this,
                "Current password is incorrect!",
                "Authentication Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Change password
        if (passwordController.changePassword(userId, newPassword)) {
            JOptionPane.showMessageDialog(this,
                "✅ Password changed successfully!",
                "Success",
                JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this,
                "Failed to change password. Please try again.",
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
}
