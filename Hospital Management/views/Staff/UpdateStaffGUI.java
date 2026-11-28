package views.Staff;

import controllers.StaffController;
import models.Staff;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class UpdateStaffGUI extends JFrame implements ActionListener {

    // Encapsulated UI Components (Password is not modifiable from here)
    private JTextField txtUserID;
    private JButton btnSearch;
    private JTextField txtEmail;
    private JTextField txtName;
    private JRadioButton rbMale;
    private JRadioButton rbFemale;
    private ButtonGroup genderGroup;
    private JTextField txtNID;
    private JTextArea txtAddress;
    private JTextField txtPhone;
    private JComboBox<String> cmbJoinAs;
    private JButton btnUpdate;
    private JButton btnClear;

    // Controller instance
    private StaffController staffController;

    // Constructor
    public UpdateStaffGUI() {
        staffController = new StaffController();
        initFrame();
        initUI();
    }

    // Frame setup
    private void initFrame() {
        setTitle("Update Staff");
        setSize(450, 480);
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
        panel.add(txtEmail);

        JLabel lblName = new JLabel("Full Name:");
        lblName.setBounds(40, 85, 110, 25);
        panel.add(lblName);
        txtName = new JTextField();
        txtName.setBounds(160, 85, 230, 25);
        panel.add(txtName);

        JLabel lblGender = new JLabel("Gender:");
        lblGender.setBounds(40, 120, 110, 25);
        panel.add(lblGender);
        JPanel genderPanel = createGenderPanel();
        genderPanel.setBounds(160, 120, 230, 25);
        panel.add(genderPanel);

        JLabel lblNID = new JLabel("NID:");
        lblNID.setBounds(40, 155, 110, 25);
        panel.add(lblNID);
        txtNID = new JTextField();
        txtNID.setBounds(160, 155, 230, 25);
        panel.add(txtNID);

        JLabel lblAddress = new JLabel("Address:");
        lblAddress.setBounds(40, 190, 110, 25);
        panel.add(lblAddress);
        txtAddress = new JTextArea();
        txtAddress.setLineWrap(true);
        txtAddress.setWrapStyleWord(true);
        txtAddress.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        txtAddress.setBounds(160, 190, 230, 50);
        panel.add(txtAddress);

        JLabel lblPhone = new JLabel("Phone Number:");
        lblPhone.setBounds(40, 250, 110, 25);
        panel.add(lblPhone);
        txtPhone = new JTextField();
        txtPhone.setBounds(160, 250, 230, 25);
        panel.add(txtPhone);

        JLabel lblJoinAs = new JLabel("Join As:");
        lblJoinAs.setBounds(40, 285, 110, 25);
        panel.add(lblJoinAs);
        cmbJoinAs = new JComboBox<>(new String[]{"Nurse", "Pharmacist", "Lab Technician", "Receptionist", "Ward Boy"});
        cmbJoinAs.setBounds(160, 285, 230, 25);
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

        btnUpdate = new JButton("Update Staff");
        btnUpdate.addActionListener(this);
        btnPanel.add(btnUpdate);

        btnClear = new JButton("Clear");
        btnClear.addActionListener(this);
        btnPanel.add(btnClear);

        return btnPanel;
    }

    // Polymorphic Event Handling (implements ActionListener)
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSearch) {
            handleSearchStaff();
        } else if (e.getSource() == btnUpdate) {
            handleUpdateStaff();
        } else if (e.getSource() == btnClear) {
            resetForm();
        }
    }

    // Search Staff by User ID
    private void handleSearchStaff() {
        String userID = txtUserID.getText().trim();
        if (userID.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a User ID to search.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Staff staff = staffController.getStaffById(userID);
        if (staff != null) {
            txtEmail.setText(staff.getEmail());
            txtName.setText(staff.getName());

            if ("Female".equalsIgnoreCase(staff.getGender())) {
                rbFemale.setSelected(true);
            } else {
                rbMale.setSelected(true);
            }

            txtNID.setText(staff.getNID());
            txtAddress.setText(staff.getAddress());
            txtPhone.setText(staff.getPhoneNumber());
            cmbJoinAs.setSelectedItem(staff.getJoinAs());

            // Lock User ID so key isn't mistakenly modified during update
            txtUserID.setEditable(false);
            JOptionPane.showMessageDialog(this, "Staff record found and loaded!", "Found", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "No Staff found with User ID: " + userID, "Not Found", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Business Logic: Input Validation
    private boolean validateInputs() {
        return !txtUserID.getText().trim().isEmpty() &&
                !txtName.getText().trim().isEmpty() &&
                !txtEmail.getText().trim().isEmpty();
    }

    // Data Encapsulation: Creates and returns a Staff model instance
    private Staff getStaffFromForm() {
        String userID = txtUserID.getText().trim();
        String email = txtEmail.getText().trim();
        String name = txtName.getText().trim();
        String gender = rbFemale.isSelected() ? "Female" : "Male";
        String nid = txtNID.getText().trim();
        String address = txtAddress.getText().trim().replace("\n", " ").replace("\r", " ");
        String phone = txtPhone.getText().trim();
        String joinAs = (String) cmbJoinAs.getSelectedItem();

        return new Staff(userID, name, gender, nid, address, phone, email, joinAs);
    }

    // Event Handler: Update
    private void handleUpdateStaff() {
        if (!validateInputs()) {
            JOptionPane.showMessageDialog(this, "Please fill in all required fields (User ID, Name, Email).",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Staff staff = getStaffFromForm();
        if (staffController.updateStaff(staff)) {
            JOptionPane.showMessageDialog(this, "Staff Updated Successfully!\n\n" + staff.toStringStaff(),
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            resetForm();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to update Staff. Please make sure the User ID exists.",
                    "Update Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // View Reset
    private void resetForm() {
        txtUserID.setText("");
        txtUserID.setEditable(true);
        txtEmail.setText("");
        txtName.setText("");
        rbMale.setSelected(true);
        txtNID.setText("");
        txtAddress.setText("");
        txtPhone.setText("");
        cmbJoinAs.setSelectedIndex(0);
    }

    // Main Method for standalone testing
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new UpdateStaffGUI().setVisible(true));
    }
}
