package views.Appointment;

import controllers.AppointmentController;
import models.Appointment;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RescheduleAppointmentGUI extends JFrame implements ActionListener {

    private JTextField txtAppointmentID;
    private JButton btnSearch;
    private JTextField txtPatientID;
    private JTextField txtDoctorName;
    private JTextField txtDepartment;
    private JTextField txtCurrentDate;
    private JTextField txtCurrentTime;
    private JTextField txtNewDate;
    private JComboBox<String> cmbNewTimeSlot;
    private JButton btnReschedule, btnClear;

    private AppointmentController appointmentController;
    private Appointment loadedAppointment = null;

    private static final String[] TIME_SLOTS = {
            "09:00 AM - 01:00 PM", "10:00 AM - 02:00 PM", "02:00 PM - 05:00 PM", "05:00 PM - 09:00 PM", "06:00 PM - 10:00 PM"
    };

    public RescheduleAppointmentGUI() {
        appointmentController = new AppointmentController();
        initFrame();
        initUI();
    }

    private void initFrame() {
        setTitle("Reschedule Appointment");
        setSize(460, 450);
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

        JLabel lblID = new JLabel("Appointment ID:");
        lblID.setBounds(40, 15, 115, 25);
        panel.add(lblID);

        txtAppointmentID = new JTextField();
        txtAppointmentID.setBounds(165, 15, 135, 25);
        panel.add(txtAppointmentID);

        btnSearch = new JButton("Search");
        btnSearch.setBounds(305, 15, 90, 25);
        btnSearch.addActionListener(this);
        panel.add(btnSearch);

        JLabel lblPat = new JLabel("Patient ID:");
        lblPat.setBounds(40, 50, 115, 25);
        panel.add(lblPat);
        txtPatientID = new JTextField();
        txtPatientID.setBounds(165, 50, 230, 25);
        txtPatientID.setEditable(false);
        panel.add(txtPatientID);

        JLabel lblDoc = new JLabel("Doctor Name:");
        lblDoc.setBounds(40, 85, 115, 25);
        panel.add(lblDoc);
        txtDoctorName = new JTextField();
        txtDoctorName.setBounds(165, 85, 230, 25);
        txtDoctorName.setEditable(false);
        panel.add(txtDoctorName);

        JLabel lblDept = new JLabel("Department:");
        lblDept.setBounds(40, 120, 115, 25);
        panel.add(lblDept);
        txtDepartment = new JTextField();
        txtDepartment.setBounds(165, 120, 230, 25);
        txtDepartment.setEditable(false);
        panel.add(txtDepartment);

        JLabel lblCurDate = new JLabel("Current Date:");
        lblCurDate.setBounds(40, 155, 115, 25);
        panel.add(lblCurDate);
        txtCurrentDate = new JTextField();
        txtCurrentDate.setBounds(165, 155, 230, 25);
        txtCurrentDate.setEditable(false);
        panel.add(txtCurrentDate);

        JLabel lblCurTime = new JLabel("Current Slot:");
        lblCurTime.setBounds(40, 190, 115, 25);
        panel.add(lblCurTime);
        txtCurrentTime = new JTextField();
        txtCurrentTime.setBounds(165, 190, 230, 25);
        txtCurrentTime.setEditable(false);
        panel.add(txtCurrentTime);

        JLabel lblNewDate = new JLabel("New Date (YYYY-MM-DD):");
        lblNewDate.setBounds(40, 225, 130, 25);
        panel.add(lblNewDate);
        txtNewDate = new JTextField();
        txtNewDate.setBounds(165, 225, 230, 25);
        panel.add(txtNewDate);

        JLabel lblNewSlot = new JLabel("New Time Slot:");
        lblNewSlot.setBounds(40, 260, 115, 25);
        panel.add(lblNewSlot);
        cmbNewTimeSlot = new JComboBox<>(TIME_SLOTS);
        cmbNewTimeSlot.setBounds(165, 260, 230, 25);
        panel.add(cmbNewTimeSlot);

        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel btnPanel = new JPanel();

        btnReschedule = new JButton("Reschedule Appointment");
        btnReschedule.setEnabled(false);
        btnReschedule.addActionListener(this);
        btnPanel.add(btnReschedule);

        btnClear = new JButton("Clear");
        btnClear.addActionListener(this);
        btnPanel.add(btnClear);

        return btnPanel;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSearch) {
            handleSearch();
        } else if (e.getSource() == btnReschedule) {
            handleReschedule();
        } else if (e.getSource() == btnClear) {
            resetForm();
        }
    }

    private void handleSearch() {
        String aptId = txtAppointmentID.getText().trim();
        if (aptId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter an Appointment ID.", "Input Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Appointment apt = appointmentController.getAppointmentById(aptId);
        if (apt != null) {
            loadedAppointment = apt;
            txtPatientID.setText(apt.getPatientID());
            txtDoctorName.setText(apt.getDoctorName());
            txtDepartment.setText(apt.getDepartment());
            txtCurrentDate.setText(apt.getDate());
            txtCurrentTime.setText(apt.getTimeSlot());
            txtNewDate.setText(apt.getDate());
            cmbNewTimeSlot.setSelectedItem(apt.getTimeSlot());

            txtAppointmentID.setEditable(false);
            btnReschedule.setEnabled(true);
            JOptionPane.showMessageDialog(this, "Appointment found! Enter new date/slot and click Reschedule.", "Loaded", JOptionPane.INFORMATION_MESSAGE);
        } else {
            resetForm();
            JOptionPane.showMessageDialog(this, "No appointment found with ID: " + aptId, "Not Found", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleReschedule() {
        if (loadedAppointment == null) {
            JOptionPane.showMessageDialog(this, "Please search an appointment first.", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String newDate = txtNewDate.getText().trim();
        String newSlot = (String) cmbNewTimeSlot.getSelectedItem();

        if (newDate.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please specify the new date.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        boolean ok = appointmentController.rescheduleAppointment(loadedAppointment.getAppointmentID(), newDate, newSlot);
        if (ok) {
            JOptionPane.showMessageDialog(this, "Appointment rescheduled successfully to " + newDate + " (" + newSlot + ")!", "Success", JOptionPane.INFORMATION_MESSAGE);
            resetForm();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to reschedule appointment.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void resetForm() {
        loadedAppointment = null;
        txtAppointmentID.setText("");
        txtAppointmentID.setEditable(true);
        txtPatientID.setText("");
        txtDoctorName.setText("");
        txtDepartment.setText("");
        txtCurrentDate.setText("");
        txtCurrentTime.setText("");
        txtNewDate.setText("");
        btnReschedule.setEnabled(false);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RescheduleAppointmentGUI().setVisible(true));
    }
}
