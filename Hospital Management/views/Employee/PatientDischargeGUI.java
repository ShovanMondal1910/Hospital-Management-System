package views.Employee;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import controllers.*;
import models.*;

public class PatientDischargeGUI extends JFrame implements ActionListener {
    
    // Controllers
    private PatientController patientController;
    private DischargeController dischargeController;
    private RoomController roomController;
    
    // UI Components
    private JTextField patientIdField;
    private JButton searchBtn, generateBillBtn, dischargeBtn, clearBtn, backBtn;
    
    // Patient Info Display
    private JLabel patientNameLabel, genderLabel, ageLabel, bloodGroupLabel;
    private JLabel admissionDateLabel, roomNumberLabel, bedNumberLabel, doctorLabel;
    
    // Discharge Form
    private JTextArea dischargeInstructionsArea;
    private JTextField followUpDateField;
    
    // Current patient
    private Patient currentPatient;
    
    // Colors
    private final Color PRIMARY_COLOR = new Color(26, 188, 156);
    private final Color SECONDARY_COLOR = new Color(52, 152, 219);
    private final Color SUCCESS_COLOR = new Color(46, 204, 113);
    private final Color WARNING_COLOR = new Color(241, 196, 15);
    private final Color DANGER_COLOR = new Color(231, 76, 60);
    private final Color BACKGROUND_COLOR = new Color(236, 240, 241);
    private final Color CARD_COLOR = Color.WHITE;

    public PatientDischargeGUI() {
        super("Patient Discharge Management");
        
        // Initialize controllers
        patientController = new PatientController();
        dischargeController = new DischargeController();
        roomController = new RoomController();
        
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.getContentPane().setBackground(BACKGROUND_COLOR);
        
        // Main container
        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Header
        mainPanel.add(createHeaderPanel(), BorderLayout.NORTH);
        
        // Content
        JPanel contentPanel = new JPanel(new BorderLayout(20, 20));
        contentPanel.setBackground(BACKGROUND_COLOR);
        
        contentPanel.add(createSearchPanel(), BorderLayout.NORTH);
        contentPanel.add(createMainContentPanel(), BorderLayout.CENTER);
        
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        
        // Footer
        mainPanel.add(createFooterPanel(), BorderLayout.SOUTH);
        
        this.add(mainPanel);
        this.setVisible(true);
    }

    private JPanel createHeaderPanel() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(SUCCESS_COLOR);
        header.setBorder(new EmptyBorder(25, 30, 25, 30));
        
        JLabel titleLabel = new JLabel("🏥 Patient Discharge Management");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(Color.WHITE);
        
        JLabel subtitleLabel = new JLabel("Discharge patients and manage billing");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        subtitleLabel.setForeground(new Color(255, 255, 255, 200));
        
        JPanel textPanel = new JPanel(new GridLayout(2, 1, 0, 8));
        textPanel.setBackground(SUCCESS_COLOR);
        textPanel.add(titleLabel);
        textPanel.add(subtitleLabel);
        
        header.add(textPanel, BorderLayout.WEST);
        
        return header;
    }
    
    private JPanel createSearchPanel() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(CARD_COLOR);
        panel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(PRIMARY_COLOR, 2, true),
            new EmptyBorder(20, 20, 20, 20)
        ));
        
        JLabel titleLabel = new JLabel("🔍 Search Patient");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(PRIMARY_COLOR);
        
        JPanel searchForm = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        searchForm.setBackground(CARD_COLOR);
        
        JLabel idLabel = new JLabel("Patient ID:");
        idLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        patientIdField = new JTextField(15);
        patientIdField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        searchBtn = createStyledButton("🔍 Search", SECONDARY_COLOR);
        generateBillBtn = createStyledButton("💰 Generate Bill", WARNING_COLOR);
        generateBillBtn.setEnabled(false);
        
        searchForm.add(idLabel);
        searchForm.add(patientIdField);
        searchForm.add(searchBtn);
        searchForm.add(generateBillBtn);
        
        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(searchForm, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createMainContentPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 2, 20, 0));
        panel.setBackground(BACKGROUND_COLOR);
        
        panel.add(createPatientInfoPanel());
        panel.add(createDischargeFormPanel());
        
        return panel;
    }
    
    private JPanel createPatientInfoPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(CARD_COLOR);
        panel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(SECONDARY_COLOR, 2, true),
            new EmptyBorder(20, 20, 20, 20)
        ));
        
        JLabel titleLabel = new JLabel("👤 Patient Information");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(SECONDARY_COLOR);
        
        JPanel infoGrid = new JPanel(new GridLayout(8, 2, 10, 15));
        infoGrid.setBackground(CARD_COLOR);
        
        // Initialize labels
        patientNameLabel = new JLabel("-");
        genderLabel = new JLabel("-");
        ageLabel = new JLabel("-");
        bloodGroupLabel = new JLabel("-");
        admissionDateLabel = new JLabel("-");
        roomNumberLabel = new JLabel("-");
        bedNumberLabel = new JLabel("-");
        doctorLabel = new JLabel("-");
        
        Font labelFont = new Font("Segoe UI", Font.PLAIN, 14);
        Font valueFont = new Font("Segoe UI", Font.BOLD, 14);
        
        addInfoRow(infoGrid, "Name:", patientNameLabel, labelFont, valueFont);
        addInfoRow(infoGrid, "Gender:", genderLabel, labelFont, valueFont);
        addInfoRow(infoGrid, "Age/DOB:", ageLabel, labelFont, valueFont);
        addInfoRow(infoGrid, "Blood Group:", bloodGroupLabel, labelFont, valueFont);
        addInfoRow(infoGrid, "Admission Date:", admissionDateLabel, labelFont, valueFont);
        addInfoRow(infoGrid, "Room Number:", roomNumberLabel, labelFont, valueFont);
        addInfoRow(infoGrid, "Bed Number:", bedNumberLabel, labelFont, valueFont);
        addInfoRow(infoGrid, "Doctor:", doctorLabel, labelFont, valueFont);
        
        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(infoGrid, BorderLayout.CENTER);
        
        return panel;
    }

    private JPanel createDischargeFormPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(CARD_COLOR);
        panel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(SUCCESS_COLOR, 2, true),
            new EmptyBorder(20, 20, 20, 20)
        ));
        
        JLabel titleLabel = new JLabel("📋 Discharge Details");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(SUCCESS_COLOR);
        
        JPanel formPanel = new JPanel(new BorderLayout(10, 15));
        formPanel.setBackground(CARD_COLOR);
        
        // Discharge Instructions
        JPanel instructionsPanel = new JPanel(new BorderLayout(5, 5));
        instructionsPanel.setBackground(CARD_COLOR);
        
        JLabel instructionsLabel = new JLabel("Discharge Instructions:");
        instructionsLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        dischargeInstructionsArea = new JTextArea(8, 30);
        dischargeInstructionsArea.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        dischargeInstructionsArea.setLineWrap(true);
        dischargeInstructionsArea.setWrapStyleWord(true);
        dischargeInstructionsArea.setBorder(new LineBorder(Color.LIGHT_GRAY, 1));
        
        JScrollPane scrollPane = new JScrollPane(dischargeInstructionsArea);
        scrollPane.setPreferredSize(new Dimension(400, 150));
        
        instructionsPanel.add(instructionsLabel, BorderLayout.NORTH);
        instructionsPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Follow-up Date
        JPanel followUpPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        followUpPanel.setBackground(CARD_COLOR);
        
        JLabel followUpLabel = new JLabel("Follow-up Date (YYYY-MM-DD):");
        followUpLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        followUpDateField = new JTextField(15);
        followUpDateField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        followUpDateField.setText(LocalDate.now().plusDays(7).toString());
        
        followUpPanel.add(followUpLabel);
        followUpPanel.add(followUpDateField);
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setBackground(CARD_COLOR);
        
        dischargeBtn = createStyledButton("✅ Discharge Patient", SUCCESS_COLOR);
        dischargeBtn.setEnabled(false);
        dischargeBtn.setPreferredSize(new Dimension(200, 45));
        
        clearBtn = createStyledButton("🔄 Clear Form", WARNING_COLOR);
        clearBtn.setPreferredSize(new Dimension(150, 45));
        
        buttonPanel.add(dischargeBtn);
        buttonPanel.add(clearBtn);
        
        formPanel.add(instructionsPanel, BorderLayout.NORTH);
        formPanel.add(followUpPanel, BorderLayout.CENTER);
        formPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(formPanel, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createFooterPanel() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        footer.setBackground(BACKGROUND_COLOR);
        
        backBtn = createStyledButton("← Back to Dashboard", DANGER_COLOR);
        backBtn.setPreferredSize(new Dimension(200, 45));
        
        footer.add(backBtn);
        
        return footer;
    }
    
    private void addInfoRow(JPanel panel, String label, JLabel valueLabel, Font labelFont, Font valueFont) {
        JLabel lbl = new JLabel(label);
        lbl.setFont(labelFont);
        lbl.setForeground(new Color(127, 140, 141));
        
        valueLabel.setFont(valueFont);
        valueLabel.setForeground(new Color(44, 62, 80));
        
        panel.add(lbl);
        panel.add(valueLabel);
    }
    
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.addActionListener(this);
        
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                if (button.isEnabled()) {
                    button.setBackground(bgColor.brighter());
                }
            }
            public void mouseExited(MouseEvent evt) {
                button.setBackground(bgColor);
            }
        });
        
        return button;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == searchBtn) {
            searchPatient();
        } else if (e.getSource() == generateBillBtn) {
            openBillingGUI();
            dispose();
        } else if (e.getSource() == dischargeBtn) {
            dischargePatient();
        } else if (e.getSource() == clearBtn) {
            clearForm();
        } else if (e.getSource() == backBtn) {
            dispose();
            new EmployeeGUI();
        }
    }
    
    private void searchPatient() {
        String patientId = patientIdField.getText().trim();
        
        if (patientId.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Please enter a Patient ID",
                "Input Required",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        currentPatient = patientController.searchPatient(patientId);
        
        if (currentPatient == null) {
            JOptionPane.showMessageDialog(this,
                "Patient not found with ID: " + patientId,
                "Patient Not Found",
                JOptionPane.ERROR_MESSAGE);
            clearPatientInfo();
            return;
        }
        
        // Check if patient is admitted
        if (currentPatient.getAdmissionDate() == null || currentPatient.getAdmissionDate().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Patient is not currently admitted.\nCannot discharge outpatient.",
                "Not Admitted",
                JOptionPane.WARNING_MESSAGE);
            clearPatientInfo();
            return;
        }
        
        // Display patient information
        displayPatientInfo();
        
        // Enable buttons
        generateBillBtn.setEnabled(true);
        dischargeBtn.setEnabled(true);
        
        JOptionPane.showMessageDialog(this,
            "✅ Patient found and loaded successfully!",
            "Success",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void displayPatientInfo() {
        patientNameLabel.setText(currentPatient.getName());
        genderLabel.setText(currentPatient.getGender());
        ageLabel.setText(currentPatient.getDOB());
        bloodGroupLabel.setText(currentPatient.getBloodGroup());
        admissionDateLabel.setText(currentPatient.getAdmissionDate());
        roomNumberLabel.setText(currentPatient.getRoomWardNumber() != null ? 
            currentPatient.getRoomWardNumber() : "Not Assigned");
        bedNumberLabel.setText(currentPatient.getBedNumber() != null ? 
            currentPatient.getBedNumber() : "Not Assigned");
        doctorLabel.setText("Dr. [Assigned Doctor]");
    }
    
    private void clearPatientInfo() {
        patientNameLabel.setText("-");
        genderLabel.setText("-");
        ageLabel.setText("-");
        bloodGroupLabel.setText("-");
        admissionDateLabel.setText("-");
        roomNumberLabel.setText("-");
        bedNumberLabel.setText("-");
        doctorLabel.setText("-");
        
        currentPatient = null;
        generateBillBtn.setEnabled(false);
        dischargeBtn.setEnabled(false);
    }
    
    private void openBillingGUI() {
        if (currentPatient == null) {
            JOptionPane.showMessageDialog(this,
                "Please search for a patient first",
                "No Patient Selected",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Open BillingGUI in a new window with patient ID pre-loaded
        SwingUtilities.invokeLater(() -> {
            BillingGUI billingGUI = new BillingGUI(currentPatient.getPatientId());
            billingGUI.setVisible(true);
        });
    }

    private void dischargePatient() {
        if (currentPatient == null) {
            JOptionPane.showMessageDialog(this,
                "Please search for a patient first",
                "No Patient Selected",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Validate discharge instructions
        String instructions = dischargeInstructionsArea.getText().trim();
        if (instructions.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Please enter discharge instructions",
                "Input Required",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Validate follow-up date
        String followUpDate = followUpDateField.getText().trim();
        if (followUpDate.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Please enter follow-up date",
                "Input Required",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Check billing status
        if (!checkBillingStatus()) {
            return; // User cancelled or needs to handle billing
        }
        
        // Confirm discharge
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to discharge this patient?\n\n" +
            "Patient: " + currentPatient.getName() + "\n" +
            "ID: " + currentPatient.getPatientId() + "\n" +
            "Admission Date: " + currentPatient.getAdmissionDate(),
            "Confirm Discharge",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
        
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }
        
        // Process discharge
        try {
            // Generate discharge ID
            String dischargeId = dischargeController.generateDischargeID();
            
            // Get current date and time
            String dischargeDate = LocalDate.now().toString();
            String dischargeTime = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
            
            // Create discharge record
            Discharge discharge = new Discharge(
                dischargeId,
                currentPatient.getPatientId(),
                currentPatient.getName(),
                "DOC-00000", // Default doctor ID
                "Dr. [Assigned Doctor]",
                currentPatient.getAdmissionDate(),
                dischargeDate,
                dischargeTime,
                "Diagnosis information",
                "Treatment information",
                instructions,
                followUpDate,
                "Employee"
            );
            
            // Save discharge record
            if (!dischargeController.addDischarge(discharge)) {
                JOptionPane.showMessageDialog(this,
                    "Failed to save discharge record",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Free up room and bed
            if (currentPatient.getRoomWardNumber() != null && 
                !currentPatient.getRoomWardNumber().isEmpty()) {
                roomController.deallocateRoomFromPatient(
                    currentPatient.getRoomWardNumber(),
                    currentPatient.getPatientId()
                );
            }
            
            // Update patient record - clear admission data
            currentPatient.setAdmissionDate("");
            currentPatient.setAssignedDate("");
            currentPatient.setRoomWardNumber("");
            currentPatient.setBedNumber("");
            patientController.updatePatient(currentPatient);
            
            // Success message
            JOptionPane.showMessageDialog(this,
                "✅ Patient Discharged Successfully!\n\n" +
                "Discharge ID: " + dischargeId + "\n" +
                "Patient: " + currentPatient.getName() + "\n" +
                "Discharge Date: " + dischargeDate + "\n" +
                "Discharge Time: " + dischargeTime + "\n" +
                "Follow-up Date: " + followUpDate,
                "Discharge Successful",
                JOptionPane.INFORMATION_MESSAGE);
            
            // Clear form
            clearForm();
            
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this,
                "Error during discharge process:\n" + ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private boolean checkBillingStatus() {
        // Check if bill exists for this patient
        java.util.List<Bill> bills = BillingController.getBillsByPatientId(currentPatient.getPatientId());
        
        if (bills.isEmpty()) {
            // No bill exists
            int response = JOptionPane.showConfirmDialog(this,
                "⚠️ WARNING: No bill found for this patient!\n\n" +
                "Patient: " + currentPatient.getName() + "\n" +
                "ID: " + currentPatient.getPatientId() + "\n\n" +
                "It is recommended to generate a bill before discharge.\n\n" +
                "Do you want to proceed with discharge anyway?",
                "No Bill Found",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
            
            return response == JOptionPane.YES_OPTION;
        }
        
        // Check if any bill is unpaid
        Bill latestBill = bills.get(bills.size() - 1);
        
        if (!"Paid".equalsIgnoreCase(latestBill.getStatus())) {
            int response = JOptionPane.showConfirmDialog(this,
                "⚠️ WARNING: Patient has unpaid bill!\n\n" +
                "Bill ID: " + latestBill.getBillId() + "\n" +
                "Amount: $" + String.format("%.2f", latestBill.getTotalAmount()) + "\n" +
                "Status: " + latestBill.getStatus() + "\n\n" +
                "Do you want to proceed with discharge?",
                "Unpaid Bill",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
            
            return response == JOptionPane.YES_OPTION;
        }
        
        // Bill is paid
        return true;
    }
    
    private void clearForm() {
        patientIdField.setText("");
        dischargeInstructionsArea.setText("");
        followUpDateField.setText(LocalDate.now().plusDays(7).toString());
        clearPatientInfo();
    }
    
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> new PatientDischargeGUI());
    }
}
