package views.Doctor;

import controllers.DoctorController;
import controllers.UserIdGenerator;
import models.Doctor;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddDoctorGUI extends JFrame implements ActionListener {

    // UI Components
    private JTextField txtDoctorID;
    private JPasswordField txtPassword;
    private JTextField txtEmail;
    private JTextField txtName;
    private JRadioButton rbMale;
    private JRadioButton rbFemale;
    private ButtonGroup genderGroup;
    private JTextField txtPhone;
    private JComboBox<String> cmbDepartment;
    private JTextField txtRoom;
    private JComboBox<String> cmbVisitingHours;
    private JTextField txtFee;
    private JButton btnSubmit, btnClear;

    // Controller
    private DoctorController doctorController;

    private static final String[] DEPARTMENTS = {
            "Cardiology", "Orthopedics", "Pediatrics", "General Medicine", "Neurology", "ENT", "Dermatology"
    };

    private static final String[] TIME_SLOTS = {
            "09:00 AM - 01:00 PM", "10:00 AM - 02:00 PM", "02:00 PM - 05:00 PM", "05:00 PM - 09:00 PM", "06:00 PM - 10:00 PM"
    };

    public AddDoctorGUI() {
        doctorController = new DoctorController();
        initFrame();
        initUI();
    }

    private void initFrame() {
        setTitle("Add Doctor");
        setSize(450, 520);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
    }

    private void initUI() {
        add(createFormPanel(), BorderLayout.CENTER);
        add(createButtonPanel(), BorderLayout.SOUTH);
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel lblID = new JLabel("Doctor ID:");
        lblID.setBounds(40, 15, 110, 25);
        panel.add(lblID);
        txtDoctorID = new JTextField(UserIdGenerator.generateArbitrary6DigitId());
        txtDoctorID.setBounds(160, 15, 230, 25);
        panel.add(txtDoctorID);

        JLabel lblPass = new JLabel("Password:");
        lblPass.setBounds(40, 50, 110, 25);
        panel.add(lblPass);
        txtPassword = new JPasswordField();
        txtPassword.setBounds(160, 50, 230, 25);
        panel.add(txtPassword);

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(40, 85, 110, 25);
        panel.add(lblEmail);
        txtEmail = new JTextField();
        txtEmail.setBounds(160, 85, 230, 25);
        panel.add(txtEmail);

        JLabel lblName = new JLabel("Doctor Name:");
        lblName.setBounds(40, 120, 110, 25);
        panel.add(lblName);
        txtName = new JTextField();
        txtName.setBounds(160, 120, 230, 25);
        panel.add(txtName);

        JLabel lblGender = new JLabel("Gender:");
        lblGender.setBounds(40, 155, 110, 25);
        panel.add(lblGender);
        panel.add(createGenderPanel(160, 155));

        JLabel lblPhone = new JLabel("Phone Number:");
        lblPhone.setBounds(40, 190, 110, 25);
        panel.add(lblPhone);
        txtPhone = new JTextField();
        txtPhone.setBounds(160, 190, 230, 25);
        panel.add(txtPhone);

        JLabel lblDept = new JLabel("Department:");
        lblDept.setBounds(40, 225, 110, 25);
        panel.add(lblDept);
        cmbDepartment = new JComboBox<>(DEPARTMENTS);
        cmbDepartment.setBounds(160, 225, 230, 25);
        panel.add(cmbDepartment);

        JLabel lblRoom = new JLabel("Room Number:");
        lblRoom.setBounds(40, 260, 110, 25);
        panel.add(lblRoom);
        txtRoom = new JTextField();
        txtRoom.setBounds(160, 260, 230, 25);
        panel.add(txtRoom);

        JLabel lblHours = new JLabel("Visiting Hours:");
        lblHours.setBounds(40, 295, 110, 25);
        panel.add(lblHours);
        cmbVisitingHours = new JComboBox<>(TIME_SLOTS);
        cmbVisitingHours.setBounds(160, 295, 230, 25);
        panel.add(cmbVisitingHours);

        JLabel lblFee = new JLabel("Consultation Fee:");
        lblFee.setBounds(40, 330, 110, 25);
        panel.add(lblFee);
        txtFee = new JTextField();
        txtFee.setBounds(160, 330, 230, 25);
        panel.add(txtFee);

        return panel;
    }

    private JPanel createGenderPanel(int x, int y) {
        rbMale = new JRadioButton("Male", true);
        rbFemale = new JRadioButton("Female");

        genderGroup = new ButtonGroup();
        genderGroup.add(rbMale);
        genderGroup.add(rbFemale);

        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        panel.setBounds(x, y, 230, 25);
        panel.add(rbMale);
        panel.add(rbFemale);
        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel btnPanel = new JPanel();

        btnSubmit = new JButton("Add Doctor");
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
            handleAddDoctor();
        } else if (e.getSource() == btnClear) {
            resetForm();
        }
    }

    private boolean validateInputs() {
        return !txtDoctorID.getText().trim().isEmpty() &&
                txtPassword.getPassword().length > 0 &&
                !txtName.getText().trim().isEmpty() &&
                !txtEmail.getText().trim().isEmpty() &&
                !txtRoom.getText().trim().isEmpty() &&
                !txtFee.getText().trim().isEmpty();
    }

    private void handleAddDoctor() {
        if (!validateInputs()) {
            JOptionPane.showMessageDialog(this,
                    "Please fill in all required fields (ID, Password, Name, Email, Room, Fee).",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        String doctorID = txtDoctorID.getText().trim();
        if (!UserIdGenerator.isValid6DigitId(doctorID)) {
            JOptionPane.showMessageDialog(this,
                    "Doctor ID must be a 6-digit number (e.g. 500123).",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (UserIdGenerator.isIdTaken(doctorID)) {
            JOptionPane.showMessageDialog(this,
                    "Doctor ID " + doctorID + " is already in use. Please generate or enter a unique ID.",
                    "Duplicate ID",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        double fee = 0;
        try {
            fee = Double.parseDouble(txtFee.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Consultation Fee must be a valid number.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        String password = new String(txtPassword.getPassword()).trim();
        String email = txtEmail.getText().trim();
        String name = txtName.getText().trim();
        String gender = rbFemale.isSelected() ? "Female" : "Male";
        String phone = txtPhone.getText().trim();
        String department = (String) cmbDepartment.getSelectedItem();
        String room = txtRoom.getText().trim();
        String hours = (String) cmbVisitingHours.getSelectedItem();

        Doctor doctor = new Doctor(doctorID, name, gender, email, phone, department, room, hours, fee);
        doctor.setPassword(password);

        if (doctorController.addDoctor(doctor)) {
            JOptionPane.showMessageDialog(this,
                    "Doctor Added Successfully!\n\n" + doctor.toStringDoctor(),
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
            resetForm();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Failed to save Doctor record. Please try again.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void resetForm() {
        txtDoctorID.setText(UserIdGenerator.generateArbitrary6DigitId());
        txtPassword.setText("");
        txtEmail.setText("");
        txtName.setText("");
        rbMale.setSelected(true);
        txtPhone.setText("");
        cmbDepartment.setSelectedIndex(0);
        txtRoom.setText("");
        cmbVisitingHours.setSelectedIndex(0);
        txtFee.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AddDoctorGUI().setVisible(true));
    }
}
