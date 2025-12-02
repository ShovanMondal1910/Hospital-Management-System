package views.Employee;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDateTime;
import java.util.List;
import controllers.PatientController;
import controllers.RoomController;
import controllers.DoctorController;
import controllers.NurseController;
import models.Patient;
import models.Room;
import models.Doctor;
import models.Nurse;

public class UpdatePatientGUI extends JFrame implements ActionListener {
    
    private PatientController patientController;
    private RoomController roomController;
    private DoctorController doctorController;
    private NurseController nurseController;
    private Patient selectedPatient;
    private String originalRoomNumber;
    private String originalDoctorId;
    private String originalNurseId;
    
    // Search components
    private JTextField searchField;
    private JButton searchBtn, refreshBtn;
    private JTable patientTable;
    private DefaultTableModel tableModel;
    
    // Form fields
    private JTextField patientIDField, nameField, dobField, phoneField, emailField;
    private JTextField countyField, emergencyNameField, emergencyRelationField, emergencyPhoneField;
    private JTextField admissionDateField, assignedDateField, roomField, bedField;
    private JTextField insuranceProviderField, policyNumberField;
    private JTextArea addressArea;
    private JComboBox<String> genderCombo, bloodGroupCombo;
    private JComboBox<String> assignedDoctorCombo, assignedNurseCombo;
    
    // Buttons
    private JButton selectRoomBtn, updateBtn, cancelBtn, clearBtn;
    
    // Modern color scheme
    private final Color PRIMARY_COLOR = new Color(26, 188, 156);
    private final Color SECONDARY_COLOR = new Color(52, 152, 219);
    private final Color SUCCESS_COLOR = new Color(46, 204, 113);
    private final Color DANGER_COLOR = new Color(231, 76, 60);
    private final Color WARNING_COLOR = new Color(241, 196, 15);
    private final Color BACKGROUND_COLOR = new Color(236, 240, 241);
    private final Color CARD_COLOR = Color.WHITE;

    public UpdatePatientGUI() {
        super("Update Patient - Hospital Management System");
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
        
        // Split pane: Patient list (left) and Form (right)
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setLeftComponent(createPatientListPanel());
        splitPane.setRightComponent(createFormPanel());
        splitPane.setDividerLocation(450);
        splitPane.setBackground(BACKGROUND_COLOR);
        mainPanel.add(splitPane, BorderLayout.CENTER);
        
        // Button Panel
        mainPanel.add(createButtonPanel(), BorderLayout.SOUTH);
        
        this.add(mainPanel);
        this.setVisible(true);
        
        // Load all patients
        loadAllPatients();
        
        // Disable form initially
        setFormEnabled(false);
    }
    
    private JPanel createHeaderPanel() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(WARNING_COLOR);
        header.setBorder(new EmptyBorder(25, 30, 25, 30));
        
        JLabel titleLabel = new JLabel("✏️ Update Patient Information");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(Color.WHITE);
        
        JLabel subtitleLabel = new JLabel("Select a patient from the list and update their information");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        subtitleLabel.setForeground(new Color(255, 255, 255, 200));
        
        JPanel textPanel = new JPanel(new GridLayout(2, 1, 0, 8));
        textPanel.setBackground(WARNING_COLOR);
        textPanel.add(titleLabel);
        textPanel.add(subtitleLabel);
        
        header.add(textPanel, BorderLayout.WEST);
        
        return header;
    }
    
    private JPanel createPatientListPanel() {
        JPanel listPanel = new JPanel(new BorderLayout(10, 10));
        listPanel.setBackground(CARD_COLOR);
        listPanel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(PRIMARY_COLOR, 2, true),
            new EmptyBorder(20, 20, 20, 20)
        ));
        
        // Search panel
        JPanel searchPanel = new JPanel(new BorderLayout(10, 0));
        searchPanel.setBackground(CARD_COLOR);
        
        JLabel searchLabel = new JLabel("🔍 Search Patient:");
        searchLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        searchField = new JTextField();
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        searchField.setPreferredSize(new Dimension(0, 35));
        
        JPanel searchBtnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        searchBtnPanel.setBackground(CARD_COLOR);
        
        searchBtn = createSmallButton("Search", SUCCESS_COLOR);
        refreshBtn = createSmallButton("🔄", SECONDARY_COLOR);
        
        searchBtnPanel.add(searchBtn);
        searchBtnPanel.add(refreshBtn);
        
        JPanel searchTopPanel = new JPanel(new BorderLayout(10, 10));
        searchTopPanel.setBackground(CARD_COLOR);
        searchTopPanel.add(searchLabel, BorderLayout.NORTH);
        searchTopPanel.add(searchField, BorderLayout.CENTER);
        searchTopPanel.add(searchBtnPanel, BorderLayout.SOUTH);
        
        searchPanel.add(searchTopPanel, BorderLayout.NORTH);
        
        // Table
        String[] columns = {"Patient ID", "Name", "Phone", "Blood Group"};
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
        
        patientTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        patientTable.getTableHeader().setBackground(PRIMARY_COLOR);
        patientTable.getTableHeader().setForeground(Color.WHITE);
        
        // Add selection listener
        patientTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedPatient();
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(patientTable);
        scrollPane.setBorder(new LineBorder(new Color(189, 195, 199), 1));
        
        listPanel.add(searchPanel, BorderLayout.NORTH);
        listPanel.add(scrollPane, BorderLayout.CENTER);
        
        return listPanel;
    }

    
    private JScrollPane createFormPanel() {
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(CARD_COLOR);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(WARNING_COLOR, 2, true),
            new EmptyBorder(30, 30, 30, 30)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 10, 8, 10);
        
        int row = 0;
        
        // Instruction label
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 10, 15, 10);
        JLabel instructionLabel = new JLabel("<html><b>ℹ️ Instructions:</b> Select a patient from the left table to edit their information</html>");
        instructionLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        instructionLabel.setForeground(new Color(52, 152, 219));
        formPanel.add(instructionLabel, gbc);
        row++;
        
        gbc.gridwidth = 1;
        gbc.insets = new Insets(8, 10, 8, 10);
        
        // Patient ID (Read-only)
        addFormField(formPanel, gbc, row++, "Patient ID:", patientIDField = createTextField(false));
        patientIDField.setEditable(false);
        patientIDField.setBackground(new Color(240, 240, 240));
        
        addFormField(formPanel, gbc, row++, "Full Name:", nameField = createTextField(true));
        addFormField(formPanel, gbc, row++, "Date of Birth:", dobField = createTextField(true));
        
        // Gender
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(createLabel("Gender:"), gbc);
        gbc.gridx = 1;
        genderCombo = new JComboBox<>(new String[]{"Male", "Female", "Other"});
        genderCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        genderCombo.setPreferredSize(new Dimension(0, 35));
        formPanel.add(genderCombo, gbc);
        row++;
        
        // Blood Group
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(createLabel("Blood Group:"), gbc);
        gbc.gridx = 1;
        bloodGroupCombo = new JComboBox<>(new String[]{"A+", "A-", "B+", "B-", "O+", "O-", "AB+", "AB-"});
        bloodGroupCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        bloodGroupCombo.setPreferredSize(new Dimension(0, 35));
        formPanel.add(bloodGroupCombo, gbc);
        row++;
        
        addFormField(formPanel, gbc, row++, "Phone Number:", phoneField = createTextField(true));
        addFormField(formPanel, gbc, row++, "Email:", emailField = createTextField(true));
        
        // Address
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(createLabel("Address:"), gbc);
        gbc.gridx = 1;
        addressArea = new JTextArea(3, 20);
        addressArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        addressArea.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 200)),
            new EmptyBorder(5, 5, 5, 5)
        ));
        JScrollPane addressScroll = new JScrollPane(addressArea);
        formPanel.add(addressScroll, gbc);
        row++;
        
        addFormField(formPanel, gbc, row++, "County:", countyField = createTextField(true));
        addFormField(formPanel, gbc, row++, "Emergency Contact:", emergencyNameField = createTextField(true));
        addFormField(formPanel, gbc, row++, "Relationship:", emergencyRelationField = createTextField(true));
        addFormField(formPanel, gbc, row++, "Emergency Phone:", emergencyPhoneField = createTextField(true));
        addFormField(formPanel, gbc, row++, "Admission Date:", admissionDateField = createTextField(true));
        addFormField(formPanel, gbc, row++, "Assigned Date:", assignedDateField = createTextField(false));
        
        // Assigned Doctor
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(createLabel("Assigned Doctor:"), gbc);
        gbc.gridx = 1;
        assignedDoctorCombo = new JComboBox<>();
        assignedDoctorCombo.addItem("-- Select Doctor --");
        List<Doctor> doctors = doctorController.getAllDoctors();
        for (Doctor doctor : doctors) {
            assignedDoctorCombo.addItem(doctor.getuserID() + " - " + doctor.getName());
        }
        assignedDoctorCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        assignedDoctorCombo.setPreferredSize(new Dimension(0, 35));
        formPanel.add(assignedDoctorCombo, gbc);
        row++;
        
        // Assigned Nurse
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(createLabel("Assigned Nurse:"), gbc);
        gbc.gridx = 1;
        assignedNurseCombo = new JComboBox<>();
        assignedNurseCombo.addItem("-- Select Nurse --");
        List<Nurse> nurses = nurseController.getAllNurses();
        for (Nurse nurse : nurses) {
            assignedNurseCombo.addItem(nurse.getuserID() + " - " + nurse.getName());
        }
        assignedNurseCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        assignedNurseCombo.setPreferredSize(new Dimension(0, 35));
        formPanel.add(assignedNurseCombo, gbc);
        row++;
        
        // Room with selector
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(createLabel("Room/Ward:"), gbc);
        gbc.gridx = 1;
        JPanel roomPanel = new JPanel(new BorderLayout(10, 0));
        roomPanel.setBackground(CARD_COLOR);
        roomField = createTextField(false);
        roomField.setToolTipText("Select a patient first, then click Select button to choose a room");
        selectRoomBtn = createSmallButton("🏥 Select", SECONDARY_COLOR);
        selectRoomBtn.setToolTipText("Click to select an available room");
        roomPanel.add(roomField, BorderLayout.CENTER);
        roomPanel.add(selectRoomBtn, BorderLayout.EAST);
        formPanel.add(roomPanel, gbc);
        row++;
        
        addFormField(formPanel, gbc, row++, "Bed Number:", bedField = createTextField(false));
        addFormField(formPanel, gbc, row++, "Insurance Provider:", insuranceProviderField = createTextField(false));
        addFormField(formPanel, gbc, row++, "Policy Number:", policyNumberField = createTextField(false));
        
        JScrollPane scrollPane = new JScrollPane(formPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        
        return scrollPane;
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
        label.setForeground(new Color(44, 62, 80));
        return label;
    }
    
    private JTextField createTextField(boolean required) {
        JTextField field = new JTextField(25);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(0, 35));
        field.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 200)),
            new EmptyBorder(5, 10, 5, 10)
        ));
        return field;
    }
    
    private JButton createSmallButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(100, 35));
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
    
    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setBackground(BACKGROUND_COLOR);
        
        updateBtn = createButton("✅ Update Patient", SUCCESS_COLOR);
        clearBtn = createButton("🔄 Clear Selection", WARNING_COLOR);
        cancelBtn = createButton("❌ Cancel", DANGER_COLOR);
        
        buttonPanel.add(updateBtn);
        buttonPanel.add(clearBtn);
        buttonPanel.add(cancelBtn);
        
        return buttonPanel;
    }
    
    private JButton createButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(200, 50));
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
                patient.getPhoneNumber(),
                patient.getBloodGroup()
            };
            tableModel.addRow(row);
        }
    }
    
    private void searchPatients() {
        String searchText = searchField.getText().trim();
        
        if (searchText.isEmpty()) {
            loadAllPatients();
            return;
        }
        
        tableModel.setRowCount(0);
        List<Patient> patients = patientController.searchPatientsByName(searchText);
        
        if (patients.isEmpty()) {
            patients = patientController.searchPatientsByPhone(searchText);
        }
        
        for (Patient patient : patients) {
            Object[] row = {
                patient.getPatientId(),
                patient.getName(),
                patient.getPhoneNumber(),
                patient.getBloodGroup()
            };
            tableModel.addRow(row);
        }
    }
    
    private void loadSelectedPatient() {
        int selectedRow = patientTable.getSelectedRow();
        
        if (selectedRow == -1) {
            return;
        }
        
        String patientID = (String) tableModel.getValueAt(selectedRow, 0);
        selectedPatient = patientController.searchPatient(patientID);
        
        if (selectedPatient != null) {
            populateForm(selectedPatient);
            setFormEnabled(true);
        }
    }
    
    private void populateForm(Patient patient) {
        patientIDField.setText(patient.getPatientId());
        nameField.setText(patient.getName());
        dobField.setText(patient.getDOB());
        genderCombo.setSelectedItem(patient.getGender());
        bloodGroupCombo.setSelectedItem(patient.getBloodGroup());
        phoneField.setText(patient.getPhoneNumber());
        emailField.setText(patient.getEmail());
        addressArea.setText(patient.getAddress());
        countyField.setText(patient.getCounty());
        emergencyNameField.setText(patient.getEmergencyContactName());
        emergencyRelationField.setText(patient.getEmergencyContactRelation());
        emergencyPhoneField.setText(patient.getEmergencyContactPhone());
        admissionDateField.setText(patient.getAdmissionDate());
        assignedDateField.setText(patient.getAssignedDate());
        roomField.setText(patient.getRoomWardNumber());
        bedField.setText(patient.getBedNumber());
        insuranceProviderField.setText(patient.getInsuranceProvider());
        policyNumberField.setText(patient.getPolicyNumber());
        
        // Store original room number for comparison
        originalRoomNumber = patient.getRoomWardNumber();
        
        // Load doctor and nurse assignments from room if patient has a room
        if (originalRoomNumber != null && !originalRoomNumber.isEmpty()) {
            String roomNum = originalRoomNumber;
            if (roomNum.contains("(")) {
                roomNum = roomNum.substring(0, roomNum.indexOf("(")).trim();
            }
            
            Room room = roomController.getRoomByNumber(roomNum);
            if (room != null) {
                originalDoctorId = room.getAssignedDoctorId();
                originalNurseId = room.getAssignedNurseId();
                
                // Set doctor combo
                if (originalDoctorId != null) {
                    for (int i = 0; i < assignedDoctorCombo.getItemCount(); i++) {
                        String item = assignedDoctorCombo.getItemAt(i);
                        if (item.startsWith(originalDoctorId + " -")) {
                            assignedDoctorCombo.setSelectedIndex(i);
                            break;
                        }
                    }
                }
                
                // Set nurse combo
                if (originalNurseId != null) {
                    for (int i = 0; i < assignedNurseCombo.getItemCount(); i++) {
                        String item = assignedNurseCombo.getItemAt(i);
                        if (item.startsWith(originalNurseId + " -")) {
                            assignedNurseCombo.setSelectedIndex(i);
                            break;
                        }
                    }
                }
            }
        }
    }
    
    private void setFormEnabled(boolean enabled) {
        nameField.setEnabled(enabled);
        dobField.setEnabled(enabled);
        genderCombo.setEnabled(enabled);
        bloodGroupCombo.setEnabled(enabled);
        phoneField.setEnabled(enabled);
        emailField.setEnabled(enabled);
        addressArea.setEnabled(enabled);
        countyField.setEnabled(enabled);
        emergencyNameField.setEnabled(enabled);
        emergencyRelationField.setEnabled(enabled);
        emergencyPhoneField.setEnabled(enabled);
        admissionDateField.setEnabled(enabled);
        assignedDateField.setEnabled(enabled);
        assignedDoctorCombo.setEnabled(enabled);
        assignedNurseCombo.setEnabled(enabled);
        roomField.setEnabled(enabled);
        bedField.setEnabled(enabled);
        insuranceProviderField.setEnabled(enabled);
        policyNumberField.setEnabled(enabled);
        selectRoomBtn.setEnabled(enabled);
        updateBtn.setEnabled(enabled);
        
        // Visual feedback for disabled state
        if (!enabled) {
            selectRoomBtn.setBackground(new Color(189, 195, 199));
            selectRoomBtn.setToolTipText("Select a patient first to enable room selection");
        } else {
            selectRoomBtn.setBackground(SECONDARY_COLOR);
            selectRoomBtn.setToolTipText("Click to select an available room");
        }
    }

    
    private void showRoomSelector() {
        JDialog roomDialog = new JDialog(this, "Select Available Room", true);
        roomDialog.setSize(1000, 700);
        roomDialog.setLocationRelativeTo(this);
        
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(WARNING_COLOR);
        headerPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JLabel headerLabel = new JLabel("🏥 Select Available Room");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.add(headerLabel, BorderLayout.WEST);
        
        // Filter Panel
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        filterPanel.setBackground(CARD_COLOR);
        filterPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        
        JLabel filterLabel = new JLabel("🔍 Filter by:");
        filterLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        JComboBox<String> roomTypeFilter = new JComboBox<>(new String[]{
            "All Types", "Single", "Double", "Suite", "ICU", "Emergency", "Operating", "Maternity"
        });
        roomTypeFilter.setPreferredSize(new Dimension(150, 30));
        roomTypeFilter.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        
        JComboBox<String> floorFilter = new JComboBox<>(new String[]{
            "All Floors", "Ground", "1st", "2nd", "3rd", "4th", "5th"
        });
        floorFilter.setPreferredSize(new Dimension(120, 30));
        floorFilter.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        
        JComboBox<String> acFilter = new JComboBox<>(new String[]{"All", "With AC", "Without AC"});
        acFilter.setPreferredSize(new Dimension(120, 30));
        acFilter.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        
        JButton applyFilterBtn = new JButton("🔍 Apply Filter");
        applyFilterBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        applyFilterBtn.setBackground(SECONDARY_COLOR);
        applyFilterBtn.setForeground(Color.WHITE);
        applyFilterBtn.setFocusPainted(false);
        applyFilterBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        JButton resetFilterBtn = new JButton("🔄 Reset");
        resetFilterBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        resetFilterBtn.setBackground(new Color(149, 165, 166));
        resetFilterBtn.setForeground(Color.WHITE);
        resetFilterBtn.setFocusPainted(false);
        resetFilterBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        filterPanel.add(filterLabel);
        filterPanel.add(new JLabel("Type:"));
        filterPanel.add(roomTypeFilter);
        filterPanel.add(new JLabel("Floor:"));
        filterPanel.add(floorFilter);
        filterPanel.add(new JLabel("AC:"));
        filterPanel.add(acFilter);
        filterPanel.add(applyFilterBtn);
        filterPanel.add(resetFilterBtn);
        
        // Table
        String[] columns = {"Room No.", "Type", "Floor", "Beds", "Available", "Price/Day", "AC", "WiFi", "Status"};
        DefaultTableModel roomTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        JTable roomTable = new JTable(roomTableModel);
        roomTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        roomTable.setRowHeight(35);
        roomTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        roomTable.setSelectionBackground(new Color(52, 152, 219, 100));
        
        roomTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        roomTable.getTableHeader().setBackground(WARNING_COLOR);
        roomTable.getTableHeader().setForeground(Color.WHITE);
        roomTable.getTableHeader().setPreferredSize(new Dimension(0, 40));
        
        JScrollPane scrollPane = new JScrollPane(roomTable);
        scrollPane.setBorder(new LineBorder(new Color(189, 195, 199), 1));
        
        // Load available rooms
        Runnable loadRooms = () -> {
            roomTableModel.setRowCount(0);
            List<Room> rooms = roomController.getAvailableRooms();
            
            // Apply filters
            String selectedType = (String) roomTypeFilter.getSelectedItem();
            String selectedFloor = (String) floorFilter.getSelectedItem();
            String selectedAC = (String) acFilter.getSelectedItem();
            
            for (Room room : rooms) {
                boolean matches = true;
                
                // Type filter
                if (!selectedType.equals("All Types") && !room.getRoomType().equals(selectedType)) {
                    matches = false;
                }
                
                // Floor filter
                if (!selectedFloor.equals("All Floors") && room.getFloor() != null && 
                    !room.getFloor().equals(selectedFloor)) {
                    matches = false;
                }
                
                // AC filter
                if (selectedAC.equals("With AC") && !room.hasAC()) {
                    matches = false;
                } else if (selectedAC.equals("Without AC") && room.hasAC()) {
                    matches = false;
                }
                
                if (matches) {
                    Object[] row = {
                        room.getRoomNumber(),
                        room.getRoomType(),
                        room.getFloor() != null ? room.getFloor() : "N/A",
                        room.getBedCapacity(),
                        room.getAvailableBeds(),
                        String.format("$%.2f", room.getPricePerDay()),
                        room.hasAC() ? "✓" : "✗",
                        room.hasWifi() ? "✓" : "✗",
                        room.getStatus()
                    };
                    roomTableModel.addRow(row);
                }
            }
        };
        
        loadRooms.run();
        
        // Filter button actions
        applyFilterBtn.addActionListener(e -> loadRooms.run());
        resetFilterBtn.addActionListener(e -> {
            roomTypeFilter.setSelectedIndex(0);
            floorFilter.setSelectedIndex(0);
            acFilter.setSelectedIndex(0);
            loadRooms.run();
        });
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setBackground(BACKGROUND_COLOR);
        
        JButton selectBtn = new JButton("✅ Select Room");
        selectBtn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        selectBtn.setBackground(SUCCESS_COLOR);
        selectBtn.setForeground(Color.WHITE);
        selectBtn.setFocusPainted(false);
        selectBtn.setBorderPainted(false);
        selectBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        selectBtn.setPreferredSize(new Dimension(180, 45));
        
        JButton cancelBtn = new JButton("❌ Cancel");
        cancelBtn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        cancelBtn.setBackground(DANGER_COLOR);
        cancelBtn.setForeground(Color.WHITE);
        cancelBtn.setFocusPainted(false);
        cancelBtn.setBorderPainted(false);
        cancelBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        cancelBtn.setPreferredSize(new Dimension(150, 45));
        
        selectBtn.addActionListener(e -> {
            int selectedRow = roomTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(roomDialog,
                    "⚠️ Please select a room from the table!",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String roomNumber = (String) roomTableModel.getValueAt(selectedRow, 0);
            String roomType = (String) roomTableModel.getValueAt(selectedRow, 1);
            String availableBeds = roomTableModel.getValueAt(selectedRow, 4).toString();
            
            roomField.setText(roomNumber + " (" + roomType + " - " + availableBeds + " beds available)");
            roomDialog.dispose();
        });
        
        cancelBtn.addActionListener(e -> roomDialog.dispose());
        
        // Hover effects
        selectBtn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                selectBtn.setBackground(SUCCESS_COLOR.brighter());
            }
            public void mouseExited(MouseEvent evt) {
                selectBtn.setBackground(SUCCESS_COLOR);
            }
        });
        
        cancelBtn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                cancelBtn.setBackground(DANGER_COLOR.brighter());
            }
            public void mouseExited(MouseEvent evt) {
                cancelBtn.setBackground(DANGER_COLOR);
            }
        });
        
        buttonPanel.add(selectBtn);
        buttonPanel.add(cancelBtn);
        
        // Assemble dialog
        JPanel contentPanel = new JPanel(new BorderLayout(10, 10));
        contentPanel.setBackground(CARD_COLOR);
        contentPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        contentPanel.add(filterPanel, BorderLayout.NORTH);
        contentPanel.add(scrollPane, BorderLayout.CENTER);
        
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        roomDialog.add(mainPanel);
        roomDialog.setVisible(true);
    }
    
    private boolean validateForm() {
        if (nameField.getText().trim().isEmpty()) {
            showError("Patient name is required!");
            return false;
        }
        
        if (phoneField.getText().trim().isEmpty()) {
            showError("Phone number is required!");
            return false;
        }
        
        if (emailField.getText().trim().isEmpty()) {
            showError("Email is required!");
            return false;
        }
        
        return true;
    }
    
    private void updatePatient() {
        if (selectedPatient == null) {
            showError("Please select a patient first!");
            return;
        }
        
        if (!validateForm()) {
            return;
        }
        
        // Get old and new room numbers
        String oldRoomText = selectedPatient.getRoomWardNumber();
        String newRoomText = roomField.getText().trim();
        
        String oldRoomNumber = null;
        String newRoomNumber = null;
        
        // Extract old room number
        if (oldRoomText != null && !oldRoomText.isEmpty()) {
            if (oldRoomText.contains("(")) {
                oldRoomNumber = oldRoomText.substring(0, oldRoomText.indexOf("(")).trim();
            } else {
                oldRoomNumber = oldRoomText;
            }
        }
        
        // Extract new room number
        if (!newRoomText.isEmpty()) {
            if (newRoomText.contains("(")) {
                newRoomNumber = newRoomText.substring(0, newRoomText.indexOf("(")).trim();
            } else {
                newRoomNumber = newRoomText;
            }
        }
        
        // Get assigned doctor and nurse IDs
        String newDoctorId = null;
        String newNurseId = null;
        
        String doctorSelection = (String) assignedDoctorCombo.getSelectedItem();
        if (doctorSelection != null && !doctorSelection.startsWith("--")) {
            newDoctorId = doctorSelection.split(" - ")[0];
        }
        
        String nurseSelection = (String) assignedNurseCombo.getSelectedItem();
        if (nurseSelection != null && !nurseSelection.startsWith("--")) {
            newNurseId = nurseSelection.split(" - ")[0];
        }
        
        // Handle room changes
        if (oldRoomNumber != null && !oldRoomNumber.equals(newRoomNumber)) {
            // Deallocate old room
            roomController.deallocateRoomFromPatient(oldRoomNumber, selectedPatient.getPatientId());
        }
        
        if (newRoomNumber != null && !newRoomNumber.equals(oldRoomNumber)) {
            // Allocate new room
            boolean roomAllocated = roomController.allocateRoomToPatient(newRoomNumber, selectedPatient.getPatientId());
            if (!roomAllocated) {
                showError("Failed to allocate new room. The room may no longer be available.");
                return;
            }
        }
        
        // Update room with doctor and nurse assignments
        if (newRoomNumber != null) {
            Room room = roomController.getRoomByNumber(newRoomNumber);
            if (room != null) {
                room.setAssignedDoctorId(newDoctorId);
                room.setAssignedNurseId(newNurseId);
                
                // Set check-in time if this is a new room assignment
                if (oldRoomNumber == null || !oldRoomNumber.equals(newRoomNumber)) {
                    room.setCheckInTime(LocalDateTime.now());
                }
                
                roomController.updateRoom(room);
            }
        }
        
        // Update patient object
        selectedPatient.setName(nameField.getText().trim());
        selectedPatient.setDOB(dobField.getText().trim());
        selectedPatient.setGender((String) genderCombo.getSelectedItem());
        selectedPatient.setBloodGroup((String) bloodGroupCombo.getSelectedItem());
        selectedPatient.setPhoneNumber(phoneField.getText().trim());
        selectedPatient.setEmail(emailField.getText().trim());
        selectedPatient.setAddress(addressArea.getText().trim());
        selectedPatient.setCounty(countyField.getText().trim());
        selectedPatient.setEmergencyContactName(emergencyNameField.getText().trim());
        selectedPatient.setEmergencyContactRelation(emergencyRelationField.getText().trim());
        selectedPatient.setEmergencyContactPhone(emergencyPhoneField.getText().trim());
        selectedPatient.setAdmissionDate(admissionDateField.getText().trim());
        selectedPatient.setAssignedDate(assignedDateField.getText().trim());
        selectedPatient.setRoomWardNumber(newRoomText);
        selectedPatient.setBedNumber(bedField.getText().trim());
        selectedPatient.setInsuranceProvider(insuranceProviderField.getText().trim());
        selectedPatient.setPolicyNumber(policyNumberField.getText().trim());
        
        boolean success = patientController.updatePatient(selectedPatient);
        
        if (success) {
            String message = "✅ Patient updated successfully!";
            if (oldRoomNumber != null && !oldRoomNumber.equals(newRoomNumber)) {
                message += "\n🏥 Room changed from " + oldRoomNumber + " to " + (newRoomNumber != null ? newRoomNumber : "None");
            } else if (newRoomNumber != null && oldRoomNumber == null) {
                message += "\n🏥 Room allocated: " + newRoomNumber;
            }
            
            JOptionPane.showMessageDialog(this,
                message,
                "Success",
                JOptionPane.INFORMATION_MESSAGE);
            loadAllPatients();
        } else {
            showError("Failed to update patient!");
        }
    }
    
    private void clearSelection() {
        patientTable.clearSelection();
        selectedPatient = null;
        
        patientIDField.setText("");
        nameField.setText("");
        dobField.setText("");
        phoneField.setText("");
        emailField.setText("");
        addressArea.setText("");
        countyField.setText("");
        emergencyNameField.setText("");
        emergencyRelationField.setText("");
        emergencyPhoneField.setText("");
        admissionDateField.setText("");
        assignedDateField.setText("");
        assignedDoctorCombo.setSelectedIndex(0);
        assignedNurseCombo.setSelectedIndex(0);
        roomField.setText("");
        bedField.setText("");
        insuranceProviderField.setText("");
        policyNumberField.setText("");
        
        setFormEnabled(false);
    }
    
    private void showError(String message) {
        JOptionPane.showMessageDialog(this,
            "⚠️ " + message,
            "Error",
            JOptionPane.WARNING_MESSAGE);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == searchBtn) {
            searchPatients();
        } else if (e.getSource() == refreshBtn) {
            searchField.setText("");
            loadAllPatients();
        } else if (e.getSource() == selectRoomBtn) {
            showRoomSelector();
        } else if (e.getSource() == updateBtn) {
            updatePatient();
        } else if (e.getSource() == clearBtn) {
            clearSelection();
        } else if (e.getSource() == cancelBtn) {
            dispose();
            new PatientManagementGUI();
        }
    }
    
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> new UpdatePatientGUI());
    }
}
