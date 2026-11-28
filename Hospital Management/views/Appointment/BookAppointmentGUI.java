package views.Appointment;

import controllers.AppointmentController;
import controllers.DoctorController;
import controllers.UserIdGenerator;
import models.Appointment;
import models.Doctor;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;

public class BookAppointmentGUI extends JFrame implements ActionListener {

    private JTextField txtAppointmentID;
    private JTextField txtPatientID;
    private JTextField txtDoctorID;
    private JButton btnLoadDoctor;
    private JTextField txtDoctorName;
    private JComboBox<String> cmbDepartment;
    private JTextField txtDate;
    private JComboBox<String> cmbTimeSlot;
    private JButton btnBook, btnClear;

    private AppointmentController appointmentController;
    private DoctorController doctorController;

    private static final String[] DEPARTMENTS = {
            "Cardiology", "Orthopedics", "Pediatrics", "General Medicine", "Neurology", "ENT", "Dermatology"
    };

    private static final String[] TIME_SLOTS = {
            "09:00 AM - 01:00 PM", "10:00 AM - 02:00 PM", "02:00 PM - 05:00 PM", "05:00 PM - 09:00 PM", "06:00 PM - 10:00 PM"
    };

    public BookAppointmentGUI() {
        this("");
    }

    public BookAppointmentGUI(String prefilledPatientId) {
        appointmentController = new AppointmentController();
        doctorController = new DoctorController();
        initFrame();
        initUI();
        if (prefilledPatientId != null && !prefilledPatientId.trim().isEmpty()) {
            txtPatientID.setText(prefilledPatientId.trim());
        }
    }

    private void initFrame() {
        setTitle("Book Doctor Appointment");
        setSize(460, 460);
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

        JLabel lblAptID = new JLabel("Appointment ID:");
        lblAptID.setBounds(40, 15, 115, 25);
        panel.add(lblAptID);
        txtAppointmentID = new JTextField(UserIdGenerator.generateArbitrary6DigitId());
        txtAppointmentID.setBounds(165, 15, 230, 25);
        panel.add(txtAppointmentID);

        JLabel lblPatID = new JLabel("Patient ID:");
        lblPatID.setBounds(40, 50, 115, 25);
        panel.add(lblPatID);
        txtPatientID = new JTextField();
        txtPatientID.setBounds(165, 50, 230, 25);
        panel.add(txtPatientID);

        JLabel lblDocID = new JLabel("Doctor ID:");
        lblDocID.setBounds(40, 85, 115, 25);
        panel.add(lblDocID);
        txtDoctorID = new JTextField();
        txtDoctorID.setBounds(165, 85, 135, 25);
        panel.add(txtDoctorID);

        btnLoadDoctor = new JButton("Load");
        btnLoadDoctor.setBounds(305, 85, 90, 25);
        btnLoadDoctor.addActionListener(this);
        panel.add(btnLoadDoctor);

        JLabel lblDocName = new JLabel("Doctor Name:");
        lblDocName.setBounds(40, 120, 115, 25);
        panel.add(lblDocName);
        txtDoctorName = new JTextField();
        txtDoctorName.setBounds(165, 120, 230, 25);
        panel.add(txtDoctorName);

        JLabel lblDept = new JLabel("Department:");
        lblDept.setBounds(40, 155, 115, 25);
        panel.add(lblDept);
        cmbDepartment = new JComboBox<>(DEPARTMENTS);
        cmbDepartment.setBounds(165, 155, 230, 25);
        panel.add(cmbDepartment);

        JLabel lblDate = new JLabel("Date (YYYY-MM-DD):");
        lblDate.setBounds(40, 190, 125, 25);
        panel.add(lblDate);
        txtDate = new JTextField(LocalDate.now().toString());
        txtDate.setBounds(165, 190, 230, 25);
        panel.add(txtDate);

        JLabel lblTime = new JLabel("Time Slot:");
        lblTime.setBounds(40, 225, 115, 25);
        panel.add(lblTime);
        cmbTimeSlot = new JComboBox<>(TIME_SLOTS);
        cmbTimeSlot.setBounds(165, 225, 230, 25);
        panel.add(cmbTimeSlot);

        JLabel lblStatus = new JLabel("Status:");
        lblStatus.setBounds(40, 260, 115, 25);
        panel.add(lblStatus);
        JLabel lblStatusVal = new JLabel("Pending");
        lblStatusVal.setBounds(165, 260, 230, 25);
        panel.add(lblStatusVal);

        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel btnPanel = new JPanel();

        btnBook = new JButton("Book Appointment");
        btnBook.addActionListener(this);
        btnPanel.add(btnBook);

        btnClear = new JButton("Clear");
        btnClear.addActionListener(this);
        btnPanel.add(btnClear);

        return btnPanel;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnLoadDoctor) {
            handleLoadDoctor();
        } else if (e.getSource() == btnBook) {
            handleBookAppointment();
        } else if (e.getSource() == btnClear) {
            resetForm();
        }
    }

    private void handleLoadDoctor() {
        String docId = txtDoctorID.getText().trim();
        if (docId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a Doctor ID to load.", "Input Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Doctor doc = doctorController.getDoctorById(docId);
        if (doc != null) {
            txtDoctorName.setText(doc.getName());
            cmbDepartment.setSelectedItem(doc.getDepartment());
            cmbTimeSlot.setSelectedItem(doc.getVisitingHours());
            JOptionPane.showMessageDialog(this, "Doctor loaded: " + doc.getName() + " (" + doc.getDepartment() + ")", "Loaded", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "No doctor found with ID: " + docId, "Not Found", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleBookAppointment() {
        String aptId = txtAppointmentID.getText().trim();
        String patientId = txtPatientID.getText().trim();
        String doctorId = txtDoctorID.getText().trim();
        String doctorName = txtDoctorName.getText().trim();
        String department = (String) cmbDepartment.getSelectedItem();
        String date = txtDate.getText().trim();
        String timeSlot = (String) cmbTimeSlot.getSelectedItem();

        if (aptId.isEmpty() || patientId.isEmpty() || doctorId.isEmpty() || doctorName.isEmpty() || date.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all required fields.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Appointment apt = new Appointment(aptId, patientId, doctorId, doctorName, department, date, timeSlot, "Pending");

        if (appointmentController.bookAppointment(apt)) {
            JOptionPane.showMessageDialog(this,
                    "Appointment Booked Successfully!\n\n" +
                            "Appointment ID: " + aptId + "\n" +
                            "Patient ID: " + patientId + "\n" +
                            "Doctor: " + doctorName + " (" + department + ")\n" +
                            "Date: " + date + " | Slot: " + timeSlot + "\n" +
                            "Status: Pending",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            resetForm();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to book appointment. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void resetForm() {
        txtAppointmentID.setText(UserIdGenerator.generateArbitrary6DigitId());
        txtPatientID.setText("");
        txtDoctorID.setText("");
        txtDoctorName.setText("");
        cmbDepartment.setSelectedIndex(0);
        txtDate.setText(LocalDate.now().toString());
        cmbTimeSlot.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BookAppointmentGUI().setVisible(true));
    }
}
