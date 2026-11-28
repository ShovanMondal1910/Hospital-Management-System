package views.Auth;

import controllers.AuthController;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ChangePasswordGUI extends JFrame implements ActionListener {

    // UI Components
    private JLabel lblTitle;
    private JLabel lblUser;
    private JTextField txtIdentifier;
    private JLabel lblOldPass;
    private JPasswordField txtOldPassword;
    private JLabel lblNewPass;
    private JPasswordField txtNewPassword;
    private JLabel lblConfirmPass;
    private JPasswordField txtConfirmPassword;
    private JButton btnChange;
    private JButton btnClear;

    // Controller
    private AuthController authController;

    public ChangePasswordGUI() {
        this("");
    }

    public ChangePasswordGUI(String prefilledIdentifier) {
        authController = new AuthController();
        initFrame();
        initUI();
        if (prefilledIdentifier != null && !prefilledIdentifier.trim().isEmpty()) {
            txtIdentifier.setText(prefilledIdentifier.trim());
            txtIdentifier.setEditable(false);
        }
    }

    private void initFrame() {
        setTitle("Change Password");
        setSize(430, 330);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);
    }

    private void initUI() {
        // Title
        lblTitle = new JLabel("Change Password", JLabel.CENTER);
        lblTitle.setBounds(30, 15, 360, 25);
        add(lblTitle);

        // User ID or Email
        lblUser = new JLabel("User ID / Email:");
        lblUser.setBounds(35, 55, 130, 25);
        add(lblUser);

        txtIdentifier = new JTextField();
        txtIdentifier.setBounds(175, 55, 200, 25);
        add(txtIdentifier);

        // Current Password
        lblOldPass = new JLabel("Current Password:");
        lblOldPass.setBounds(35, 95, 130, 25);
        add(lblOldPass);

        txtOldPassword = new JPasswordField();
        txtOldPassword.setBounds(175, 95, 200, 25);
        add(txtOldPassword);

        // New Password
        lblNewPass = new JLabel("New Password:");
        lblNewPass.setBounds(35, 135, 130, 25);
        add(lblNewPass);

        txtNewPassword = new JPasswordField();
        txtNewPassword.setBounds(175, 135, 200, 25);
        add(txtNewPassword);

        // Confirm Password
        lblConfirmPass = new JLabel("Confirm Password:");
        lblConfirmPass.setBounds(35, 175, 130, 25);
        add(lblConfirmPass);

        txtConfirmPassword = new JPasswordField();
        txtConfirmPassword.setBounds(175, 175, 200, 25);
        add(txtConfirmPassword);

        // Buttons
        btnChange = new JButton("Change Password");
        btnChange.setBounds(95, 225, 140, 30);
        btnChange.addActionListener(this);
        add(btnChange);

        btnClear = new JButton("Clear");
        btnClear.setBounds(250, 225, 80, 30);
        btnClear.addActionListener(this);
        add(btnClear);

        getRootPane().setDefaultButton(btnChange);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnChange) {
            handleChangePassword();
        } else if (e.getSource() == btnClear) {
            resetForm();
        }
    }

    private void handleChangePassword() {
        String identifier = txtIdentifier.getText().trim();
        String oldPass = new String(txtOldPassword.getPassword()).trim();
        String newPass = new String(txtNewPassword.getPassword()).trim();
        String confirmPass = new String(txtConfirmPassword.getPassword()).trim();

        if (identifier.isEmpty() || oldPass.isEmpty() || newPass.isEmpty() || confirmPass.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please fill in all fields.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!newPass.equals(confirmPass)) {
            JOptionPane.showMessageDialog(this,
                    "New Password and Confirm Password do not match!",
                    "Mismatch Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (newPass.equals(oldPass)) {
            JOptionPane.showMessageDialog(this,
                    "New Password cannot be the same as the current password.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        boolean success = authController.changePassword(identifier, oldPass, newPass);

        if (success) {
            JOptionPane.showMessageDialog(this,
                    "Password changed successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Failed to change password.\nPlease verify that your User ID/Email and Current Password are correct.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void resetForm() {
        if (txtIdentifier.isEditable()) {
            txtIdentifier.setText("");
        }
        txtOldPassword.setText("");
        txtNewPassword.setText("");
        txtConfirmPassword.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ChangePasswordGUI().setVisible(true));
    }
}
