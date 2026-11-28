package views.Admin;

import controllers.AdminController;
import controllers.UserIdGenerator;
import models.Admin;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddAdminGUI extends JFrame implements ActionListener {

    // Encapsulated UI Components
    private JTextField txtUserID;
    private JPasswordField txtPassword;
    private JTextField txtEmail;
    private JTextField txtName;
    private JRadioButton rbMale;
    private JRadioButton rbFemale;
    private ButtonGroup genderGroup;
    private JTextField txtNID;
    private JTextArea txtAddress;
    private JTextField txtPhoneNumber;
    private JComboBox<String> cmbJoinAs;
    private JButton btnSubmit;
    private JButton btnClear;

    // Constructor - High-level UI Orchestration
    public AddAdminGUI() {
        initFrame();
        initUI();
    }

    // Frame setup (Encapsulation)
    private void initFrame() {
        setTitle("Add Admin");
        setSize(450, 520);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
    }

    // Label, Textbox position
    private void initUI() {
        add(createFormPanel(), BorderLayout.CENTER);
        add(createButtonPanel(), BorderLayout.SOUTH);
    }

    // Modular Form Panel Creation with manual positioning (null layout)
    private JPanel createFormPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel lblUserID = new JLabel("User ID:");
        lblUserID.setBounds(40, 15, 110, 25);
        panel.add(lblUserID);
        txtUserID = new JTextField(UserIdGenerator.generateNextUserId(1));
        txtUserID.setBounds(160, 15, 230, 25);
        panel.add(txtUserID);

        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setBounds(40, 50, 110, 25);
        panel.add(lblPassword);
        txtPassword = new JPasswordField();
        txtPassword.setBounds(160, 50, 230, 25);
        panel.add(txtPassword);

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(40, 85, 110, 25);
        panel.add(lblEmail);
        txtEmail = new JTextField();
        txtEmail.setBounds(160, 85, 230, 25);
        panel.add(txtEmail);

        JLabel lblName = new JLabel("Full Name:");
        lblName.setBounds(40, 120, 110, 25);
        panel.add(lblName);
        txtName = new JTextField();
        txtName.setBounds(160, 120, 230, 25);
        panel.add(txtName);

        JLabel lblGender = new JLabel("Gender:");
        lblGender.setBounds(40, 155, 110, 25);
        panel.add(lblGender);
        JPanel genderPanel = createGenderPanel();
        genderPanel.setBounds(160, 155, 230, 25);
        panel.add(genderPanel);

        JLabel lblNID = new JLabel("NID:");
        lblNID.setBounds(40, 190, 110, 25);
        panel.add(lblNID);
        txtNID = new JTextField();
        txtNID.setBounds(160, 190, 230, 25);
        panel.add(txtNID);

        JLabel lblAddress = new JLabel("Address:");
        lblAddress.setBounds(40, 225, 110, 25);
        panel.add(lblAddress);
        txtAddress = new JTextArea();
        txtAddress.setLineWrap(true);
        txtAddress.setWrapStyleWord(true);
        txtAddress.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        txtAddress.setBounds(160, 225, 230, 50);
        panel.add(txtAddress);

        JLabel lblPhone = new JLabel("Phone Number:");
        lblPhone.setBounds(40, 285, 110, 25);
        panel.add(lblPhone);
        txtPhoneNumber = new JTextField();
        txtPhoneNumber.setBounds(160, 285, 230, 25);
        panel.add(txtPhoneNumber);

        JLabel lblJoinAs = new JLabel("Join As:");
        lblJoinAs.setBounds(40, 320, 110, 25);
        panel.add(lblJoinAs);
        cmbJoinAs = new JComboBox<>(new String[] { "Super Admin", "Hospital Admin", "Department Head" });
        cmbJoinAs.setBounds(160, 320, 230, 25);
        panel.add(cmbJoinAs);

        return panel;
    }

    // Sub-component creation (Modular Design)
    private JPanel createGenderPanel() {
        rbMale = new JRadioButton("Male", true);
        rbFemale = new JRadioButton("Female");

        genderGroup = new ButtonGroup();
        genderGroup.add(rbMale);
        genderGroup.add(rbFemale);

        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        genderPanel.add(rbMale);
        genderPanel.add(rbFemale);
        return genderPanel;
    }

    // Button Panel Creation
    private JPanel createButtonPanel() {
        JPanel btnPanel = new JPanel();

        btnSubmit = new JButton("Add Admin");
        btnSubmit.addActionListener(this);
        btnPanel.add(btnSubmit);

        btnClear = new JButton("Clear");
        btnClear.addActionListener(this);
        btnPanel.add(btnClear);

        return btnPanel;
    }

    // Polymorphic Event Handling (implements ActionListener)
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSubmit) {
            handleAddAdmin();
        } else if (e.getSource() == btnClear) {
            resetForm();
        }
    }

    // Business Logic: Input Validation
    private boolean validateInputs() {
        return !txtUserID.getText().trim().isEmpty() && txtPassword.getPassword().length > 0
                && !txtName.getText().trim().isEmpty() && !txtEmail.getText().trim().isEmpty();
    }

    // Data Encapsulation: Creates and returns an Admin model instance
    private Admin getAdminFromForm() {
        String userID = txtUserID.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();
        String email = txtEmail.getText().trim();
        String name = txtName.getText().trim();
        String gender = rbFemale.isSelected() ? "Female" : "Male";
        String nid = txtNID.getText().trim();
        String address = txtAddress.getText().trim().replace("\n", " ").replace("\r", " ");
        String phone = txtPhoneNumber.getText().trim();
        String joinAs = (String) cmbJoinAs.getSelectedItem();

        Admin admin = new Admin(userID, name, gender, nid, address, phone, email, joinAs);
        admin.setPassword(password);
        return admin;
    }

    // Event Handler: Submit
    private void handleAddAdmin() {
        if (!validateInputs()) {
            JOptionPane.showMessageDialog(this, "Please fill in all required fields (User ID, Password, Name, Email).",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Admin admin = getAdminFromForm();

        if (!UserIdGenerator.isValid6DigitId(admin.getUserID())) {
            JOptionPane.showMessageDialog(this, "User ID must be a 6-digit number.",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (UserIdGenerator.isIdTaken(admin.getUserID())) {
            JOptionPane.showMessageDialog(this, "User ID " + admin.getUserID() + " is already in use. Please use a unique 6-digit ID.",
                    "Duplicate User ID", JOptionPane.WARNING_MESSAGE);
            return;
        }

        AdminController adminController = new AdminController();

        if (adminController.addAdmin(admin)) {
            JOptionPane.showMessageDialog(this,
                    "Admin Added Successfully!\n\n" + admin.toStringAdmin(),
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            resetForm();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Failed to save Admin data. Please try again.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // View Reset
    private void resetForm() {
        txtUserID.setText(UserIdGenerator.generateNextUserId(1));
        txtPassword.setText("");
        txtEmail.setText("");
        txtName.setText("");
        rbMale.setSelected(true);
        txtNID.setText("");
        txtAddress.setText("");
        txtPhoneNumber.setText("");
        cmbJoinAs.setSelectedIndex(0);
    }

    // Main Method
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AddAdminGUI().setVisible(true));
    }
}
