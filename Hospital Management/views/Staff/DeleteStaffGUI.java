package views.Staff;

import controllers.StaffController;
import models.Staff;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DeleteStaffGUI extends JFrame implements ActionListener {

    // UI Components
    private JTextField txtUserID;
    private JButton btnSearch;
    private JTextField txtEmail;
    private JTextField txtName;
    private JTextField txtGender;
    private JTextField txtNID;
    private JTextArea txtAddress;
    private JTextField txtPhone;
    private JTextField txtJoinAs;
    private JButton btnDelete;
    private JButton btnClear;

    // Loaded Staff tracking
    private String loadedUserID = null;

    // Controller
    private StaffController staffController;

    public DeleteStaffGUI() {
        staffController = new StaffController();
        initFrame();
        initUI();
    }

    // Frame setup
    private void initFrame() {
        setTitle("Delete Staff");
        setSize(450, 480);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
    }

    // Main UI setup
    private void initUI() {
        add(createFormPanel(), BorderLayout.CENTER);
        add(createButtonPanel(), BorderLayout.SOUTH);
    }

    // Modular Form Panel with manual positioning (null layout)
    private JPanel createFormPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel lblUserID = new JLabel("User ID:");
        lblUserID.setBounds(40, 15, 110, 25);
        panel.add(lblUserID);

        txtUserID = new JTextField();
        txtUserID.setBounds(160, 15, 140, 25);
        panel.add(txtUserID);

        btnSearch = new JButton("Search");
        btnSearch.setBounds(310, 15, 80, 25);
        btnSearch.addActionListener(this);
        panel.add(btnSearch);

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(40, 50, 110, 25);
        panel.add(lblEmail);
        txtEmail = new JTextField();
        txtEmail.setBounds(160, 50, 230, 25);
        txtEmail.setEditable(false);
        panel.add(txtEmail);

        JLabel lblName = new JLabel("Full Name:");
        lblName.setBounds(40, 85, 110, 25);
        panel.add(lblName);
        txtName = new JTextField();
        txtName.setBounds(160, 85, 230, 25);
        txtName.setEditable(false);
        panel.add(txtName);

        JLabel lblGender = new JLabel("Gender:");
        lblGender.setBounds(40, 120, 110, 25);
        panel.add(lblGender);
        txtGender = new JTextField();
        txtGender.setBounds(160, 120, 230, 25);
        txtGender.setEditable(false);
        panel.add(txtGender);

        JLabel lblNID = new JLabel("NID:");
        lblNID.setBounds(40, 155, 110, 25);
        panel.add(lblNID);
        txtNID = new JTextField();
        txtNID.setBounds(160, 155, 230, 25);
        txtNID.setEditable(false);
        panel.add(txtNID);

        JLabel lblAddress = new JLabel("Address:");
        lblAddress.setBounds(40, 190, 110, 25);
        panel.add(lblAddress);
        txtAddress = new JTextArea();
        txtAddress.setLineWrap(true);
        txtAddress.setWrapStyleWord(true);
        txtAddress.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        txtAddress.setBounds(160, 190, 230, 50);
        txtAddress.setEditable(false);
        panel.add(txtAddress);

        JLabel lblPhone = new JLabel("Phone Number:");
        lblPhone.setBounds(40, 250, 110, 25);
        panel.add(lblPhone);
        txtPhone = new JTextField();
        txtPhone.setBounds(160, 250, 230, 25);
        txtPhone.setEditable(false);
        panel.add(txtPhone);

        JLabel lblJoinAs = new JLabel("Join As:");
        lblJoinAs.setBounds(40, 285, 110, 25);
        panel.add(lblJoinAs);
        txtJoinAs = new JTextField();
        txtJoinAs.setBounds(160, 285, 230, 25);
        txtJoinAs.setEditable(false);
        panel.add(txtJoinAs);

        return panel;
    }

    // Bottom Action Buttons
    private JPanel createButtonPanel() {
        JPanel btnPanel = new JPanel();

        btnDelete = new JButton("Delete Staff");
        btnDelete.setBackground(new Color(220, 53, 69));
        btnDelete.setForeground(Color.WHITE);
        btnDelete.setFocusPainted(false);
        btnDelete.setEnabled(false); // Initially disabled until staff is found
        btnDelete.addActionListener(this);
        btnPanel.add(btnDelete);

        btnClear = new JButton("Clear");
        btnClear.addActionListener(this);
        btnPanel.add(btnClear);

        return btnPanel;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSearch) {
            handleSearchStaff();
        } else if (e.getSource() == btnDelete) {
            handleDeleteStaff();
        } else if (e.getSource() == btnClear) {
            resetForm();
        }
    }

    // Search and display Staff record
    private void handleSearchStaff() {
        String userID = txtUserID.getText().trim();
        if (userID.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a User ID to search.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Staff staff = staffController.getStaffById(userID);
        if (staff != null) {
            loadedUserID = staff.getUserID();
            txtEmail.setText(staff.getEmail());
            txtName.setText(staff.getName());
            txtGender.setText(staff.getGender());
            txtNID.setText(staff.getNID());
            txtAddress.setText(staff.getAddress());
            txtPhone.setText(staff.getPhoneNumber());
            txtJoinAs.setText(staff.getJoinAs());

            txtUserID.setEditable(false);
            btnDelete.setEnabled(true);
            JOptionPane.showMessageDialog(this, "Staff record found! Review details and click Delete to proceed.", "Record Found", JOptionPane.INFORMATION_MESSAGE);
        } else {
            resetForm();
            JOptionPane.showMessageDialog(this, "No Staff found with User ID: " + userID, "Not Found", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Confirm and Delete Staff
    private void handleDeleteStaff() {
        if (loadedUserID == null || loadedUserID.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please search and load a Staff member first.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to permanently delete Staff: " + loadedUserID + " (" + txtName.getText() + ")?\nThis action cannot be undone.",
                "Confirm Deletion",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (choice == JOptionPane.YES_OPTION) {
            boolean deleted = staffController.deleteStaff(loadedUserID);
            if (deleted) {
                JOptionPane.showMessageDialog(this, "Staff (" + loadedUserID + ") deleted successfully from the system.", "Success", JOptionPane.INFORMATION_MESSAGE);
                resetForm();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete Staff record. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // Reset Form Fields
    private void resetForm() {
        loadedUserID = null;
        txtUserID.setText("");
        txtUserID.setEditable(true);
        txtEmail.setText("");
        txtName.setText("");
        txtGender.setText("");
        txtNID.setText("");
        txtAddress.setText("");
        txtPhone.setText("");
        txtJoinAs.setText("");
        btnDelete.setEnabled(false);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DeleteStaffGUI().setVisible(true));
    }
}
