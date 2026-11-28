package views.Customer;

import controllers.CustomerController;
import controllers.UserIdGenerator;
import models.Customer;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddCustomerGUI extends JFrame implements ActionListener {

    // UI Components
    private JTextField txtUserID;
    private JPasswordField txtPassword;
    private JTextField txtEmail;
    private JTextField txtName;
    private JRadioButton rbMale;
    private JRadioButton rbFemale;
    private ButtonGroup genderGroup;
    private JTextField txtNID;
    private JTextArea txtAddress;
    private JTextField txtPhone;
    private JComboBox<String> cmbCustomerType;
    private JButton btnSubmit, btnClear;

    // Controller
    private CustomerController customerController;

    public AddCustomerGUI() {
        customerController = new CustomerController();
        initFrame();
        initUI();
    }

    // Frame setup
    private void initFrame() {
        setTitle("Add Customer / Patient");
        setSize(450, 520);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
    }

    // Label, Textbox position
    public void initUI() {
        add(createFormJPanel(), BorderLayout.CENTER);
        add(createButtonPanel(), BorderLayout.SOUTH);
    }

    // Modular Form Panel Creation with manual positioning (null layout)
    private JPanel createFormJPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel lblUserID = new JLabel("User ID:");
        lblUserID.setBounds(40, 15, 110, 25);
        panel.add(lblUserID);
        txtUserID = new JTextField(UserIdGenerator.generateNextUserId(3));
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
        txtPhone = new JTextField();
        txtPhone.setBounds(160, 285, 230, 25);
        panel.add(txtPhone);

        JLabel lblCustomerType = new JLabel("Customer Type:");
        lblCustomerType.setBounds(40, 320, 110, 25);
        panel.add(lblCustomerType);
        cmbCustomerType = new JComboBox<>(new String[]{"Regular", "Outpatient", "Inpatient", "Emergency"});
        cmbCustomerType.setBounds(160, 320, 230, 25);
        panel.add(cmbCustomerType);

        return panel;
    }

    // Gender Radio Button Panel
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

        btnSubmit = new JButton("Add Customer");
        btnSubmit.addActionListener(this);
        btnPanel.add(btnSubmit);

        btnClear = new JButton("Clear");
        btnClear.addActionListener(this);
        btnPanel.add(btnClear);

        return btnPanel;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSubmit) {
            handleAddCustomer();
        } else if (e.getSource() == btnClear) {
            resetForm();
        }
    }

    // Input Validation
    private boolean validateInputs() {
        return !txtUserID.getText().trim().isEmpty() &&
                txtPassword.getPassword().length > 0 &&
                !txtName.getText().trim().isEmpty() &&
                !txtEmail.getText().trim().isEmpty();
    }

    // Data Encapsulation: Creates and returns a Customer model instance
    private Customer getCustomerFromForm() {
        String userID = txtUserID.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();
        String email = txtEmail.getText().trim();
        String name = txtName.getText().trim();
        String gender = rbFemale.isSelected() ? "Female" : "Male";
        String nid = txtNID.getText().trim();
        String address = txtAddress.getText().trim().replace("\n", " ").replace("\r", " ");
        String phone = txtPhone.getText().trim();
        String customerType = (String) cmbCustomerType.getSelectedItem();

        Customer customer = new Customer(userID, name, gender, nid, address, phone, email, customerType);
        customer.setPassword(password);
        return customer;
    }

    // Event Handler: Submit
    private void handleAddCustomer() {
        if (!validateInputs()) {
            JOptionPane.showMessageDialog(this,
                    "Please fill in all required fields (User ID, Password, Name, Email).",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        Customer customer = getCustomerFromForm();

        if (!UserIdGenerator.isValid6DigitId(customer.getUserID())) {
            JOptionPane.showMessageDialog(this,
                    "User ID must be a 6-digit number.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (UserIdGenerator.isIdTaken(customer.getUserID())) {
            JOptionPane.showMessageDialog(this,
                    "User ID " + customer.getUserID() + " is already in use. Please use a unique 6-digit ID.",
                    "Duplicate User ID",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (customerController.addCustomer(customer)) {
            JOptionPane.showMessageDialog(this,
                    "Customer Added Successfully!\n\n" + customer.toStringCustomer(),
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
            resetForm();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Failed to save Customer data. Please try again.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // Reset Form Fields
    private void resetForm() {
        txtUserID.setText(UserIdGenerator.generateNextUserId(3));
        txtPassword.setText("");
        txtEmail.setText("");
        txtName.setText("");
        rbMale.setSelected(true);
        txtNID.setText("");
        txtAddress.setText("");
        txtPhone.setText("");
        cmbCustomerType.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AddCustomerGUI().setVisible(true));
    }
}
