package views.Employee;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import controllers.AppointmentController;
import controllers.PatientController;
import controllers.DoctorController;
import models.Appointment;
import models.Patient;
import models.Doctor;

public class AddAppointmentGUI extends JFrame implements ActionListener {
    
    private AppointmentController appointmentController;
    private PatientController patientController;
    private DoctorController doctorController;
    
    // Form fields
    private JTextField appointmentIDField, dateField, timeField, reasonField;
    private JComboBox<String> patientCombo, doctorCombo;
    private JTextArea notesArea;
    
    // Buttons
    private JButton todayBtn, submitBtn, cancelBtn;
    
    // Colors
    private final Color PRIMARY_COLOR = new Color(155, 89, 182);
    private final Color SUCCESS_COLOR = new Color(46, 204, 113);
    private final Color DANGER_COLOR = new Color(231, 76, 60);
    private final Color BACKGROUND_COLOR = new Color(236, 240, 241);
    private final Color CARD_COLOR = Color.WHITE;

    public AddAppointmentGUI() {
        super("Add New Appointment");
        appointmentController = new AppointmentController();
        patientController = new PatientController();
        doctorController = new DoctorController();
        
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.getContentPane().setBackground(BACKGROUND_COLOR);
        
        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Header
        JPanel header = new JPanel();
        header.setBackground(PRIMARY_COLOR);
        header.setBorder(new EmptyBorder(25, 30, 25, 30));
        JLabel titleLabel = new JLabel("📅 Schedule New Appointment");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(Color.WHITE);
        header.add(titleLabel);
        
        // Form
        JPanel formPanel = createFormPanel();
        JScrollPane scrollPane = new JScrollPane(formPanel);
        scrollPane.setBorder(null);
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setBackground(BACKGROUND_COLOR);
        
        submitBtn = createButton("✅ Schedule", SUCCESS_COLOR);
        cancelBtn = createButton("❌ Cancel", DANGER_COLOR);
        
        buttonPanel.add(submitBtn);
        buttonPanel.add(cancelBtn);
        
        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        this.add(mainPanel);
        this.setVisible(true);
        
        generateAppointmentID();
    }
    
    private JPanel createFormPanel() {
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(CARD_COLOR);
        formPanel.setBorder(new EmptyBorder(30, 40, 30, 40));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);
        
        int row = 0;
        
        // Appointment ID
        addFormField(formPanel, gbc, row++, "Appointment ID:", appointmentIDField = createTextField(false));
        appointmentIDField.setEditable(false);
        appointmentIDField.setBackground(new Color(240, 240, 240));
        
        // Patient
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(createLabel("Patient:"), gbc);
        gbc.gridx = 1;
        patientCombo = new JComboBox<>();
        patientCombo.addItem("-- Select Patient --");
        List<Patient> patients = patientController.getAllPatients();
        for (Patient patient : patients) {
            patientCombo.addItem(patient.getPatientId() + " - " + patient.getName());
        }
        patientCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        patientCombo.setPreferredSize(new Dimension(0, 35));
        formPanel.add(patientCombo, gbc);
        row++;
        
        // Doctor
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(createLabel("Doctor:"), gbc);
        gbc.gridx = 1;
        doctorCombo = new JComboBox<>();
        doctorCombo.addItem("-- Select Doctor --");
        List<Doctor> doctors = doctorController.getAllDoctors();
        for (Doctor doctor : doctors) {
            doctorCombo.addItem(doctor.getuserID() + " - " + doctor.getName());
        }
        doctorCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        doctorCombo.setPreferredSize(new Dimension(0, 35));
        formPanel.add(doctorCombo, gbc);
        row++;
        
        // Date
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(createLabel("Date (YYYY-MM-DD):"), gbc);
        gbc.gridx = 1;
        JPanel datePanel = new JPanel(new BorderLayout(10, 0));
        datePanel.setBackground(CARD_COLOR);
        dateField = createTextField(true);
        todayBtn = createSmallButton("📅 Today", PRIMARY_COLOR);
        datePanel.add(dateField, BorderLayout.CENTER);
        datePanel.add(todayBtn, BorderLayout.EAST);
        formPanel.add(datePanel, gbc);
        row++;
        
        // Time
        addFormField(formPanel, gbc, row++, "Time (HH:MM):", timeField = createTextField(true));
        
        // Reason
        addFormField(formPanel, gbc, row++, "Reason:", reasonField = createTextField(true));
        
        // Notes
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(createLabel("Notes:"), gbc);
        gbc.gridx = 1;
        notesArea = new JTextArea(4, 20);
        notesArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        notesArea.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 200)),
            new EmptyBorder(5, 5, 5, 5)
        ));
        JScrollPane notesScroll = new JScrollPane(notesArea);
        formPanel.add(notesScroll, gbc);
        
        return formPanel;
    }
    
    private void addFormField(JPanel panel, GridBagConstraints gbc, int row, String labelText, JTextField field) {
        gbc.gridx = 0;
        gbc.gridy = row;
        panel.add(createLabel(labelText), gbc);
        
        gbc.gridx = 1;
        panel.add(field, gbc);
    }
    
    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        return label;
    }
    
    private JTextField createTextField(boolean required) {
        JTextField field = new JTextField(25);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(0, 35));
        return field;
    }
    
    private JButton createSmallButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(120, 35));
        button.addActionListener(this);
        return button;
    }
    
    private JButton createButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(200, 50));
        button.addActionListener(this);
        return button;
    }
    
    private void generateAppointmentID() {
        appointmentIDField.setText(appointmentController.generateAppointmentID());
    }
    
    private void fillTodayDate() {
        LocalDate today = LocalDate.now();
        dateField.setText(today.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
    }
    
    private void submitAppointment() {
        // Validation
        String patientSelection = (String) patientCombo.getSelectedItem();
        String doctorSelection = (String) doctorCombo.getSelectedItem();
        
        if (patientSelection == null || patientSelection.startsWith("--")) {
            JOptionPane.showMessageDialog(this, "Please select a patient!");
            return;
        }
        
        if (doctorSelection == null || doctorSelection.startsWith("--")) {
            JOptionPane.showMessageDialog(this, "Please select a doctor!");
            return;
        }
        
        // Create appointment
        Appointment appointment = new Appointment();
        appointment.setAppointmentId(appointmentIDField.getText());
        appointment.setPatientId(patientSelection.split(" - ")[0]);
        appointment.setPatientName(patientSelection.split(" - ")[1]);
        appointment.setDoctorId(doctorSelection.split(" - ")[0]);
        appointment.setDoctorName(doctorSelection.split(" - ")[1]);
        appointment.setAppointmentDate(dateField.getText());
        appointment.setAppointmentTime(timeField.getText());
        appointment.setReason(reasonField.getText());
        appointment.setNotes(notesArea.getText());
        appointment.setStatus("Scheduled");
        
        if (appointmentController.addAppointment(appointment)) {
            JOptionPane.showMessageDialog(this, "✅ Appointment scheduled successfully!");
            dispose();
            new AppointmentManagementGUI();
        } else {
            JOptionPane.showMessageDialog(this, "❌ Failed to schedule appointment!");
        }
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == todayBtn) {
            fillTodayDate();
        } else if (e.getSource() == submitBtn) {
            submitAppointment();
        } else if (e.getSource() == cancelBtn) {
            dispose();
            new AppointmentManagementGUI();
        }
    }
}
