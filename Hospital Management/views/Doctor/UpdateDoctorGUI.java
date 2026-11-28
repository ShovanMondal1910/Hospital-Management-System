package views.Doctor;

import controllers.DoctorController;
import models.Doctor;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class UpdateDoctorGUI extends JFrame implements ActionListener {

    private JTextField txtDoctorID;
    private JButton btnSearch;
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
    private JButton btnUpdate, btnClear;

    private DoctorController doctorController;

    private static final String[] DEPARTMENTS = {
            "Cardiology", "Orthopedics", "Pediatrics", "General Medicine", "Neurology", "ENT", "Dermatology"
    };

    private static final String[] TIME_SLOTS = {
            "09:00 AM - 01:00 PM", "10:00 AM - 02:00 PM", "02:00 PM - 05:00 PM", "05:00 PM - 09:00 PM", "06:00 PM - 10:00 PM"
    };

    public UpdateDoctorGUI() {
        doctorController = new DoctorController();
        initFrame();
        initUI();
    }

    private void initFrame() {
        setTitle("Update Doctor");
        setSize(450, 480);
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

        txtDoctorID = new JTextField();
        txtDoctorID.setBounds(160, 15, 140, 25);
        panel.add(txtDoctorID);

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

        JLabel lblName = new JLabel("Doctor Name:");
        lblName.setBounds(40, 85, 110, 25);
        panel.add(lblName);
        txtName = new JTextField();
        txtName.setBounds(160, 85, 230, 25);
        panel.add(txtName);

        JLabel lblGender = new JLabel("Gender:");
        lblGender.setBounds(40, 120, 110, 25);
        panel.add(lblGender);
        panel.add(createGenderPanel(160, 120));

        JLabel lblPhone = new JLabel("Phone Number:");
        lblPhone.setBounds(40, 155, 110, 25);
        panel.add(lblPhone);
        txtPhone = new JTextField();
        txtPhone.setBounds(160, 155, 230, 25);
        panel.add(txtPhone);

        JLabel lblDept = new JLabel("Department:");
        lblDept.setBounds(40, 190, 110, 25);
        panel.add(lblDept);
        cmbDepartment = new JComboBox<>(DEPARTMENTS);
        cmbDepartment.setBounds(160, 190, 230, 25);
        panel.add(cmbDepartment);

        JLabel lblRoom = new JLabel("Room Number:");
        lblRoom.setBounds(40, 225, 110, 25);
        panel.add(lblRoom);
        txtRoom = new JTextField();
        txtRoom.setBounds(160, 225, 230, 25);
        panel.add(txtRoom);

        JLabel lblHours = new JLabel("Visiting Hours:");
        lblHours.setBounds(40, 260, 110, 25);
        panel.add(lblHours);
        cmbVisitingHours = new JComboBox<>(TIME_SLOTS);
        cmbVisitingHours.setBounds(160, 260, 230, 25);
        panel.add(cmbVisitingHours);

        JLabel lblFee = new JLabel("Consultation Fee:");
        lblFee.setBounds(40, 295, 110, 25);
        panel.add(lblFee);
        txtFee = new JTextField();
        txtFee.setBounds(160, 295, 230, 25);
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

        btnUpdate = new JButton("Update Doctor");
        btnUpdate.addActionListener(this);
        btnPanel.add(btnUpdate);

        btnClear = new JButton("Clear");
        btnClear.addActionListener(this);
        btnPanel.add(btnClear);

        return btnPanel;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSearch) {
            handleSearchDoctor();
        } else if (e.getSource() == btnUpdate) {
            handleUpdateDoctor();
        } else if (e.getSource() == btnClear) {
            resetForm();
        }
    }

    private void handleSearchDoctor() {
        String docId = txtDoctorID.getText().trim();
        if (docId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a Doctor ID to search.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Doctor doc = doctorController.getDoctorById(docId);
        if (doc != null) {
            txtEmail.setText(doc.getEmail());
            txtName.setText(doc.getName());
            if ("Female".equalsIgnoreCase(doc.getGender())) {
                rbFemale.setSelected(true);
            } else {
                rbMale.setSelected(true);
            }
            txtPhone.setText(doc.getPhoneNumber());
            cmbDepartment.setSelectedItem(doc.getDepartment());
            txtRoom.setText(doc.getRoomNumber());
            cmbVisitingHours.setSelectedItem(doc.getVisitingHours());
            txtFee.setText(String.valueOf(doc.getConsultationFee()));

            txtDoctorID.setEditable(false);
            JOptionPane.showMessageDialog(this, "Doctor record found and loaded!", "Found", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "No Doctor found with ID: " + docId, "Not Found", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleUpdateDoctor() {
        String docId = txtDoctorID.getText().trim();
        String name = txtName.getText().trim();
        String email = txtEmail.getText().trim();
        String room = txtRoom.getText().trim();
        String feeStr = txtFee.getText().trim();

        if (docId.isEmpty() || name.isEmpty() || email.isEmpty() || room.isEmpty() || feeStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all required fields.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double fee = 0;
        try {
            fee = Double.parseDouble(feeStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Fee must be a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String gender = rbFemale.isSelected() ? "Female" : "Male";
        String phone = txtPhone.getText().trim();
        String dept = (String) cmbDepartment.getSelectedItem();
        String hours = (String) cmbVisitingHours.getSelectedItem();

        Doctor doctor = new Doctor(docId, name, gender, email, phone, dept, room, hours, fee);

        if (doctorController.updateDoctor(doctor)) {
            JOptionPane.showMessageDialog(this, "Doctor Updated Successfully!\n\n" + doctor.toStringDoctor(), "Success", JOptionPane.INFORMATION_MESSAGE);
            resetForm();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to update Doctor. Please make sure the Doctor ID exists.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void resetForm() {
        txtDoctorID.setText("");
        txtDoctorID.setEditable(true);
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
        SwingUtilities.invokeLater(() -> new UpdateDoctorGUI().setVisible(true));
    }
}
