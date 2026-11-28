package views.Appointment;

import controllers.AppointmentController;
import models.Appointment;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CancelAppointmentGUI extends JFrame implements ActionListener {

    private JTextField txtAppointmentID;
    private JButton btnSearch;
    private JTextField txtPatientID;
    private JTextField txtDoctorName;
    private JTextField txtDepartment;
    private JTextField txtDate;
    private JTextField txtTimeSlot;
    private JTextField txtStatus;
    private JButton btnCancel, btnClear;

    private AppointmentController appointmentController;
    private Appointment loadedAppointment = null;

    public CancelAppointmentGUI() {
        appointmentController = new AppointmentController();
        initFrame();
        initUI();
    }

    private void initFrame() {
        setTitle("Cancel Appointment");
        setSize(460, 420);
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

        JLabel lblDate = new JLabel("Date:");
        lblDate.setBounds(40, 155, 115, 25);
        panel.add(lblDate);
        txtDate = new JTextField();
        txtDate.setBounds(165, 155, 230, 25);
        txtDate.setEditable(false);
        panel.add(txtDate);

        JLabel lblTime = new JLabel("Time Slot:");
        lblTime.setBounds(40, 190, 115, 25);
        panel.add(lblTime);
        txtTimeSlot = new JTextField();
        txtTimeSlot.setBounds(165, 190, 230, 25);
        txtTimeSlot.setEditable(false);
        panel.add(txtTimeSlot);

        JLabel lblStat = new JLabel("Current Status:");
        lblStat.setBounds(40, 225, 115, 25);
        panel.add(lblStat);
        txtStatus = new JTextField();
        txtStatus.setBounds(165, 225, 230, 25);
        txtStatus.setEditable(false);
        panel.add(txtStatus);

        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel btnPanel = new JPanel();

        btnCancel = new JButton("Cancel Appointment");
        btnCancel.setEnabled(false);
        btnCancel.addActionListener(this);
        btnPanel.add(btnCancel);

        btnClear = new JButton("Clear");
        btnClear.addActionListener(this);
        btnPanel.add(btnClear);

        return btnPanel;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSearch) {
            handleSearch();
        } else if (e.getSource() == btnCancel) {
            handleCancel();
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
            txtDate.setText(apt.getDate());
            txtTimeSlot.setText(apt.getTimeSlot());
            txtStatus.setText(apt.getStatus());

            txtAppointmentID.setEditable(false);
            btnCancel.setEnabled(true);
            JOptionPane.showMessageDialog(this, "Appointment found! Review details and click Cancel.", "Loaded", JOptionPane.INFORMATION_MESSAGE);
        } else {
            resetForm();
            JOptionPane.showMessageDialog(this, "No appointment found with ID: " + aptId, "Not Found", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleCancel() {
        if (loadedAppointment == null) {
            JOptionPane.showMessageDialog(this, "Please search an appointment first.", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to cancel Appointment ID: " + loadedAppointment.getAppointmentID() + "?",
                "Confirm Cancellation",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (choice == JOptionPane.YES_OPTION) {
            boolean ok = appointmentController.cancelAppointment(loadedAppointment.getAppointmentID());
            if (ok) {
                JOptionPane.showMessageDialog(this, "Appointment cancelled successfully!", "Cancelled", JOptionPane.INFORMATION_MESSAGE);
                resetForm();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to cancel appointment.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void resetForm() {
        loadedAppointment = null;
        txtAppointmentID.setText("");
        txtAppointmentID.setEditable(true);
        txtPatientID.setText("");
        txtDoctorName.setText("");
        txtDepartment.setText("");
        txtDate.setText("");
        txtTimeSlot.setText("");
        txtStatus.setText("");
        btnCancel.setEnabled(false);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CancelAppointmentGUI().setVisible(true));
    }
}
