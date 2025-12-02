package views.Employee;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import controllers.PatientController;
import controllers.RoomController;
import controllers.DoctorController;
import controllers.NurseController;
import models.Patient;
import models.Room;
import models.Doctor;
import models.Nurse;

public class PatientManagementGUI extends JFrame implements ActionListener {
    
    private PatientController patientController;
    private RoomController roomController;
    private DoctorController doctorController;
    private NurseController nurseController;
    
    // Components
    private JTable patientTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JButton addPatientBtn, viewAllBtn, updatePatientBtn, deletePatientBtn;
    private JButton searchBtn, refreshBtn, backBtn, viewDetailsBtn, admittedPatientsBtn;
    private JLabel totalPatientsLabel, statsLabel;
    
    // Modern color scheme
    private final Color PRIMARY_COLOR = new Color(26, 188, 156);      // Teal
    private final Color SECONDARY_COLOR = new Color(52, 152, 219);    // Blue
    private final Color SUCCESS_COLOR = new Color(46, 204, 113);      // Green
    private final Color WARNING_COLOR = new Color(241, 196, 15);      // Yellow
    private final Color DANGER_COLOR = new Color(231, 76, 60);        // Red
    private final Color INFO_COLOR = new Color(155, 89, 182);         // Purple
    private final Color BACKGROUND_COLOR = new Color(236, 240, 241);  // Light gray
    private final Color CARD_COLOR = Color.WHITE;

    public PatientManagementGUI() {
        super("Patient Management System");
        patientController = new PatientController();
        roomController = new RoomController();
        doctorController = new DoctorController();
        nurseController = new NurseController();
        
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.getContentPane().setBackground(BACKGROUND_COLOR);
        
        // Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Header
        mainPanel.add(createHeaderPanel(), BorderLayout.NORTH);
        
        // Center - Split between actions and table
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setLeftComponent(createActionsPanel());
        splitPane.setRightComponent(createTablePanel());
        splitPane.setDividerLocation(350);
        splitPane.setBackground(BACKGROUND_COLOR);
        mainPanel.add(splitPane, BorderLayout.CENTER);
        
        // Bottom - Buttons
        mainPanel.add(createBottomPanel(), BorderLayout.SOUTH);
        
        this.add(mainPanel);
        this.setVisible(true);
        
        // Load all patients
        loadAllPatients();
    }
    
    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setBorder(new EmptyBorder(25, 30, 25, 30));
        
        // Left side - Title
        JPanel titlePanel = new JPanel(new GridLayout(2, 1, 0, 8));
        titlePanel.setBackground(PRIMARY_COLOR);
        
        JLabel titleLabel = new JLabel("👥 Patient Management");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(Color.WHITE);
        
        totalPatientsLabel = new JLabel("Loading patients...");
        totalPatientsLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        totalPatientsLabel.setForeground(new Color(255, 255, 255, 200));
        
        titlePanel.add(titleLabel);
        titlePanel.add(totalPatientsLabel);
        
        // Right side - Search
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        searchPanel.setBackground(PRIMARY_COLOR);
        
        JLabel searchLabel = new JLabel("🔍 Search:");
        searchLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        searchLabel.setForeground(Color.WHITE);
        
        searchField = new JTextField(20);
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        searchField.setPreferredSize(new Dimension(250, 35));
        
        searchBtn = createStyledButton("Search", SUCCESS_COLOR);
        searchBtn.setPreferredSize(new Dimension(100, 35));
        
        refreshBtn = createStyledButton("🔄", INFO_COLOR);
        refreshBtn.setPreferredSize(new Dimension(50, 35));
        refreshBtn.setToolTipText("Refresh patient list");
        
        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);
        searchPanel.add(refreshBtn);
        
        headerPanel.add(titlePanel, BorderLayout.WEST);
        headerPanel.add(searchPanel, BorderLayout.EAST);
        
        return headerPanel;
    }
    
    private JPanel createActionsPanel() {
        JPanel actionsPanel = new JPanel();
        actionsPanel.setLayout(new BoxLayout(actionsPanel, BoxLayout.Y_AXIS));
        actionsPanel.setBackground(CARD_COLOR);
        actionsPanel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(PRIMARY_COLOR, 2, true),
            new EmptyBorder(25, 25, 25, 25)
        ));
        
        // Title
        JLabel actionsTitle = new JLabel("⚡ Quick Actions");
        actionsTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        actionsTitle.setForeground(PRIMARY_COLOR);
        actionsTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        actionsPanel.add(actionsTitle);
        actionsPanel.add(Box.createVerticalStrut(25));
        
        // Add Patient Button
        addPatientBtn = createActionButton("➕ Add New Patient", SUCCESS_COLOR, 
            "Register a new patient");
        actionsPanel.add(addPatientBtn);
        actionsPanel.add(Box.createVerticalStrut(15));
        
        // View All Button
        viewAllBtn = createActionButton("📋 View All Patients", SECONDARY_COLOR,
            "Display all patient records");
        actionsPanel.add(viewAllBtn);
        actionsPanel.add(Box.createVerticalStrut(15));
        
        // Admitted Patients Button
        admittedPatientsBtn = createActionButton("🏥 Admitted Patients", INFO_COLOR,
            "View only hospitalized patients");
        actionsPanel.add(admittedPatientsBtn);
        actionsPanel.add(Box.createVerticalStrut(15));
        
        // Update Patient Button
        updatePatientBtn = createActionButton("✏️ Update Patient", WARNING_COLOR,
            "Modify patient information");
        actionsPanel.add(updatePatientBtn);
        actionsPanel.add(Box.createVerticalStrut(15));
        
        // Delete Patient Button
        deletePatientBtn = createActionButton("🗑️ Delete Patient", DANGER_COLOR,
            "Remove patient record");
        actionsPanel.add(deletePatientBtn);
        actionsPanel.add(Box.createVerticalStrut(30));
        
        // Statistics Panel
        JPanel statsPanel = new JPanel();
        statsPanel.setLayout(new BoxLayout(statsPanel, BoxLayout.Y_AXIS));
        statsPanel.setBackground(new Color(236, 240, 241));
        statsPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        statsPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel statsTitle = new JLabel("📊 Statistics");
        statsTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        statsTitle.setForeground(INFO_COLOR);
        statsTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        statsLabel = new JLabel("<html><center>Loading...</center></html>");
        statsLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        statsLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        statsPanel.add(statsTitle);
        statsPanel.add(Box.createVerticalStrut(10));
        statsPanel.add(statsLabel);
        
        actionsPanel.add(statsPanel);
        actionsPanel.add(Box.createVerticalGlue());
        
        return actionsPanel;
    }
    
    private JButton createActionButton(String text, Color bgColor, String tooltip) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 15));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(280, 50));
        button.setToolTipText(tooltip);
        button.addActionListener(this);
        
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                button.setBackground(bgColor.brighter());
            }
            public void mouseExited(MouseEvent evt) {
                button.setBackground(bgColor);
            }
        });
        
        return button;
    }
    
    private JPanel createTablePanel() {
        JPanel tablePanel = new JPanel(new BorderLayout(15, 15));
        tablePanel.setBackground(CARD_COLOR);
        tablePanel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(SECONDARY_COLOR, 2, true),
            new EmptyBorder(25, 25, 25, 25)
        ));
        
        // Table title
        JLabel tableTitle = new JLabel("📋 Patient Records");
        tableTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        tableTitle.setForeground(SECONDARY_COLOR);
        tablePanel.add(tableTitle, BorderLayout.NORTH);
        
        // Create table
        String[] columns = {
            "Patient ID", "Name", "Gender", "Blood Group", "Phone",
            "Email", "County", "Admission Date", "Room/Ward"
        };
        
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        patientTable = new JTable(tableModel);
        patientTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        patientTable.setRowHeight(35);
        patientTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        patientTable.setSelectionBackground(new Color(52, 152, 219, 100));
        patientTable.setGridColor(new Color(220, 220, 220));
        patientTable.setShowGrid(true);
        
        // Table header styling
        JTableHeader header = patientTable.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(SECONDARY_COLOR);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(0, 45));
        
        // Column widths
        patientTable.getColumnModel().getColumn(0).setPreferredWidth(100);  // ID
        patientTable.getColumnModel().getColumn(1).setPreferredWidth(150);  // Name
        patientTable.getColumnModel().getColumn(2).setPreferredWidth(80);   // Gender
        patientTable.getColumnModel().getColumn(3).setPreferredWidth(100);  // Blood
        patientTable.getColumnModel().getColumn(4).setPreferredWidth(120);  // Phone
        patientTable.getColumnModel().getColumn(5).setPreferredWidth(180);  // Email
        patientTable.getColumnModel().getColumn(6).setPreferredWidth(100);  // County
        patientTable.getColumnModel().getColumn(7).setPreferredWidth(120);  // Admission
        patientTable.getColumnModel().getColumn(8).setPreferredWidth(100);  // Room
        
        JScrollPane scrollPane = new JScrollPane(patientTable);
        scrollPane.setBorder(new LineBorder(new Color(189, 195, 199), 1));
        
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        
        return tablePanel;
    }
    
    private JPanel createBottomPanel() {
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        bottomPanel.setBackground(BACKGROUND_COLOR);
        
        viewDetailsBtn = createStyledButton("👁️ View Details", INFO_COLOR);
        viewDetailsBtn.setPreferredSize(new Dimension(180, 45));
        
        backBtn = createStyledButton("← Back to Dashboard", new Color(52, 73, 94));
        backBtn.setPreferredSize(new Dimension(220, 45));
        
        bottomPanel.add(viewDetailsBtn);
        bottomPanel.add(backBtn);
        
        return bottomPanel;
    }
    
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 15));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.addActionListener(this);
        
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                button.setBackground(bgColor.brighter());
            }
            public void mouseExited(MouseEvent evt) {
                button.setBackground(bgColor);
            }
        });
        
        return button;
    }
    
    private void loadAllPatients() {
        tableModel.setRowCount(0);
        List<Patient> patients = patientController.getAllPatients();
        
        for (Patient patient : patients) {
            Object[] row = {
                patient.getPatientId(),
                patient.getName(),
                patient.getGender(),
                patient.getBloodGroup(),
                patient.getPhoneNumber(),
                patient.getEmail(),
                patient.getCounty(),
                patient.getAdmissionDate(),
                patient.getRoomWardNumber()
            };
            tableModel.addRow(row);
        }
        
        updateLabels(patients.size());
    }
    
    private void searchPatients() {
        String searchText = searchField.getText().trim();
        
        if (searchText.isEmpty()) {
            loadAllPatients();
            return;
        }
        
        tableModel.setRowCount(0);
        List<Patient> patients = patientController.searchPatientsByName(searchText);
        
        // Also search by phone if not found by name
        if (patients.isEmpty()) {
            patients = patientController.searchPatientsByPhone(searchText);
        }
        
        for (Patient patient : patients) {
            Object[] row = {
                patient.getPatientId(),
                patient.getName(),
                patient.getGender(),
                patient.getBloodGroup(),
                patient.getPhoneNumber(),
                patient.getEmail(),
                patient.getCounty(),
                patient.getAdmissionDate(),
                patient.getRoomWardNumber()
            };
            tableModel.addRow(row);
        }
        
        updateLabels(patients.size());
        
        if (patients.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "❌ No patients found matching: " + searchText,
                "Search Results",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void loadAdmittedPatients() {
        tableModel.setRowCount(0);
        List<Patient> allPatients = patientController.getAllPatients();
        int admittedCount = 0;
        
        for (Patient patient : allPatients) {
            // Check if patient is admitted (has admission date and room assignment)
            if (patient.getAdmissionDate() != null && !patient.getAdmissionDate().isEmpty() &&
                !patient.getAdmissionDate().equals("N/A") &&
                patient.getRoomWardNumber() != null && !patient.getRoomWardNumber().isEmpty() &&
                !patient.getRoomWardNumber().equals("N/A")) {
                
                Object[] row = {
                    patient.getPatientId(),
                    patient.getName(),
                    patient.getGender(),
                    patient.getBloodGroup(),
                    patient.getPhoneNumber(),
                    patient.getEmail(),
                    patient.getCounty(),
                    patient.getAdmissionDate(),
                    patient.getRoomWardNumber()
                };
                tableModel.addRow(row);
                admittedCount++;
            }
        }
        
        updateLabels(admittedCount);
        
        if (admittedCount == 0) {
            JOptionPane.showMessageDialog(this,
                "ℹ️ No admitted patients found in the system.",
                "Admitted Patients",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void updateLabels(int count) {
        totalPatientsLabel.setText(String.format("Total: %d patient(s) | Click on a row to view details", count));
        
        // Update statistics
        String stats = patientController.getPatientStatistics();
        statsLabel.setText("<html>" + stats.replace("\n", "<br>") + "</html>");
    }
    
    private void viewSelectedPatientDetails() {
        int selectedRow = patientTable.getSelectedRow();
        
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                "⚠️ Please select a patient from the table first!",
                "No Selection",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String patientID = (String) tableModel.getValueAt(selectedRow, 0);
        Patient patient = patientController.searchPatient(patientID);
        
        if (patient != null) {
            showPatientDetailsDialog(patient);
        } else {
            JOptionPane.showMessageDialog(this,
                "❌ Error loading patient details!",
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void showPatientDetailsDialog(Patient patient) {
        JDialog detailsDialog = new JDialog(this, "Patient Details - " + patient.getName(), true);
        detailsDialog.setSize(750, 650);
        detailsDialog.setLocationRelativeTo(this);
        
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JLabel headerLabel = new JLabel("👤 " + patient.getName());
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.add(headerLabel);
        
        // Details Panel
        JPanel detailsPanel = new JPanel(new GridLayout(0, 2, 15, 12));
        detailsPanel.setBackground(CARD_COLOR);
        detailsPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        addDetailRow(detailsPanel, "Patient ID:", patient.getPatientId());
        addDetailRow(detailsPanel, "Name:", patient.getName());
        addDetailRow(detailsPanel, "Date of Birth:", patient.getDOB());
        addDetailRow(detailsPanel, "Gender:", patient.getGender());
        addDetailRow(detailsPanel, "Blood Group:", patient.getBloodGroup());
        addDetailRow(detailsPanel, "Phone Number:", patient.getPhoneNumber());
        addDetailRow(detailsPanel, "Email:", patient.getEmail());
        addDetailRow(detailsPanel, "Address:", patient.getAddress());
        addDetailRow(detailsPanel, "County:", patient.getCounty());
        addDetailRow(detailsPanel, "Emergency Contact:", patient.getEmergencyContactName());
        addDetailRow(detailsPanel, "Emergency Relation:", patient.getEmergencyContactRelation());
        addDetailRow(detailsPanel, "Emergency Phone:", patient.getEmergencyContactPhone());
        addDetailRow(detailsPanel, "Admission Date:", patient.getAdmissionDate());
        addDetailRow(detailsPanel, "Assigned Date:", patient.getAssignedDate());
        
        // Get doctor and nurse names from room assignment
        String doctorName = "Not Assigned";
        String nurseName = "Not Assigned";
        
        if (patient.getRoomWardNumber() != null && !patient.getRoomWardNumber().isEmpty()) {
            String roomNumber = patient.getRoomWardNumber();
            if (roomNumber.contains("(")) {
                roomNumber = roomNumber.substring(0, roomNumber.indexOf("(")).trim();
            }
            
            Room room = roomController.getRoomByNumber(roomNumber);
            if (room != null) {
                // Get doctor name
                if (room.getAssignedDoctorId() != null) {
                    Doctor doctor = doctorController.searchDoctor(room.getAssignedDoctorId());
                    if (doctor != null) {
                        doctorName = doctor.getName() + " (" + doctor.getuserID() + ")";
                    }
                }
                
                // Get nurse name
                if (room.getAssignedNurseId() != null) {
                    Nurse nurse = nurseController.searchNurse(room.getAssignedNurseId());
                    if (nurse != null) {
                        nurseName = nurse.getName() + " (" + nurse.getuserID() + ")";
                    }
                }
            }
        }
        
        addDetailRow(detailsPanel, "Assigned Doctor:", doctorName);
        addDetailRow(detailsPanel, "Assigned Nurse:", nurseName);
        addDetailRow(detailsPanel, "Room/Ward Number:", patient.getRoomWardNumber());
        addDetailRow(detailsPanel, "Bed Number:", patient.getBedNumber());
        addDetailRow(detailsPanel, "Insurance Provider:", patient.getInsuranceProvider());
        addDetailRow(detailsPanel, "Policy Number:", patient.getPolicyNumber());
        
        JScrollPane scrollPane = new JScrollPane(detailsPanel);
        scrollPane.setBorder(new LineBorder(PRIMARY_COLOR, 2));
        
        // Close button
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(BACKGROUND_COLOR);
        JButton closeButton = createStyledButton("Close", DANGER_COLOR);
        closeButton.setPreferredSize(new Dimension(150, 40));
        closeButton.addActionListener(e -> detailsDialog.dispose());
        buttonPanel.add(closeButton);
        
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        detailsDialog.add(mainPanel);
        detailsDialog.setVisible(true);
    }
    
    private void addDetailRow(JPanel panel, String label, String value) {
        JLabel labelComponent = new JLabel(label);
        labelComponent.setFont(new Font("Segoe UI", Font.BOLD, 14));
        labelComponent.setForeground(PRIMARY_COLOR);
        
        JLabel valueComponent = new JLabel(value != null && !value.isEmpty() ? value : "N/A");
        valueComponent.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        valueComponent.setForeground(new Color(44, 62, 80));
        
        panel.add(labelComponent);
        panel.add(valueComponent);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addPatientBtn) {
            dispose();
            new AddPatientGUI();
        } else if (e.getSource() == viewAllBtn) {
            loadAllPatients();
            JOptionPane.showMessageDialog(this,
                "✅ Showing all patients!",
                "View All",
                JOptionPane.INFORMATION_MESSAGE);
        } else if (e.getSource() == admittedPatientsBtn) {
            loadAdmittedPatients();
        } else if (e.getSource() == updatePatientBtn) {
            dispose();
            new UpdatePatientGUI();
        } else if (e.getSource() == deletePatientBtn) {
            dispose();
            new DeletePatientGUI();
        } else if (e.getSource() == searchBtn) {
            searchPatients();
        } else if (e.getSource() == refreshBtn) {
            searchField.setText("");
            loadAllPatients();
        } else if (e.getSource() == viewDetailsBtn) {
            viewSelectedPatientDetails();
        } else if (e.getSource() == backBtn) {
            dispose();
            new EmployeeGUI();
        }
    }
    
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> new PatientManagementGUI());
    }
}
