package views.Auth;

import controllers.AuthController;
import models.User;
import views.Admin.AdminDashboardGUI;
import views.Customer.CustomerDashboardGUI;
import views.Staff.StaffDashboardGUI;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginGUI extends JFrame implements ActionListener {

    // UI Components
    private JLabel lblTitle;
    private JLabel lblUser;
    private JTextField txtIdentifier;
    private JLabel lblPassword;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JButton btnClear;
    private JButton btnChangePassword;

    // Controller
    private AuthController authController;

    public LoginGUI() {
        authController = new AuthController();
        initFrame();
        initUI();
    }

    private void initFrame() {
        setTitle("Login");
        setSize(420, 290);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);
    }

    private void initUI() {
        // Title
        lblTitle = new JLabel("Hospital Management System", JLabel.CENTER);
        lblTitle.setBounds(30, 15, 340, 25);
        add(lblTitle);

        // User ID / Email
        lblUser = new JLabel("User ID / Email:");
        lblUser.setBounds(40, 60, 110, 25);
        add(lblUser);

        txtIdentifier = new JTextField();
        txtIdentifier.setBounds(160, 60, 190, 25);
        add(txtIdentifier);

        // Password
        lblPassword = new JLabel("Password:");
        lblPassword.setBounds(40, 100, 110, 25);
        add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(160, 100, 190, 25);
        add(txtPassword);

        // Buttons
        btnLogin = new JButton("Login");
        btnLogin.setBounds(160, 150, 85, 30);
        btnLogin.addActionListener(this);
        add(btnLogin);

        btnClear = new JButton("Clear");
        btnClear.setBounds(265, 150, 85, 30);
        btnClear.addActionListener(this);
        add(btnClear);

        btnChangePassword = new JButton("Change Password");
        btnChangePassword.setBounds(160, 195, 190, 28);
        btnChangePassword.addActionListener(this);
        add(btnChangePassword);

        // Enter key triggers Login
        getRootPane().setDefaultButton(btnLogin);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnLogin) {
            handleLogin();
        } else if (e.getSource() == btnClear) {
            resetForm();
        } else if (e.getSource() == btnChangePassword) {
            new ChangePasswordGUI(txtIdentifier.getText().trim()).setVisible(true);
        }
    }

    private void handleLogin() {
        String identifier = txtIdentifier.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();

        if (identifier.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter User ID and Password.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        User user = authController.login(identifier, password);

        if (user == null) {
            JOptionPane.showMessageDialog(this,
                    "Invalid User ID or Password!",
                    "Login Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Close Login Window
        dispose();

        // Route based on role
        int role = user.getRole();
        switch (role) {
            case 1:
                new AdminDashboardGUI(user).setVisible(true);
                break;
            case 2:
                new StaffDashboardGUI(user).setVisible(true);
                break;
            case 3:
                new CustomerDashboardGUI(user).setVisible(true);
                break;
            case 4:
                new views.Doctor.ViewAllDoctorGUI().setVisible(true);
                break;
            default:
                JOptionPane.showMessageDialog(null,
                        "Unknown role: " + role,
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                new LoginGUI().setVisible(true);
                break;
        }
    }

    private void resetForm() {
        txtIdentifier.setText("");
        txtPassword.setText("");
        txtIdentifier.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginGUI().setVisible(true));
    }
}
