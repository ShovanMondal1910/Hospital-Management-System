package views.Employee;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import controllers.PatientController;
import controllers.RoomController;
import controllers.DoctorController;
import controllers.NurseController;
import models.Patient;
import models.Room;
import models.Doctor;
import models.Nurse;

public class AddPatientGUI extends JFrame implements ActionListener {
    
    private PatientController patientController;
    private RoomController roomController;
    private DoctorController doctorController;
    private NurseController nurseController;
    
    // Form fields
    private JTextField patientIDField, nameField, dobField, phoneField, emailField;
    private JTextField countyField, emergencyNameField, emergencyRelationField, emergencyPhoneField;
    private JTextField admissionDateField, assignedDateField, roomField, bedField;
    private JTextField insuranceProviderField, policyNumberField;
    private JTextArea addressArea;
    private JComboBox<String> genderCombo, bloodGroupCombo;
    private JComboBox<String> assignedDoctorCombo, assignedNurseCombo;
    
    // Buttons
    private JButton generateIDBtn, submitBtn, cancelBtn, clearBtn, autoFillDateBtn, selectRoomBtn;
    
    // Modern color scheme
    private final Color PRIMARY_COLOR = new Color(26, 188, 156);
    private final Color SECONDARY_COLOR = new Color(52, 152, 219);
    private final Color SUCCESS_COLOR = new Color(46, 204, 113);
    private final Color DANGER_COLOR = new Color(231, 76, 60);
    private final Color WARNING_COLOR = new Color(241, 196, 15);
    private final Color BACKGROUND_COLOR = new Color(236, 240, 241);
    private final Color CARD_COLOR = Color.WHITE;

    public AddPatientGUI() {
        super("Add New Patient - Hospital Management System");
        patientController = new PatientController();
        roomController = new RoomController();
        doctorController = new DoctorController();
        nurseController = new NurseController();
        
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.getContentPane().setBackground(BACKGROUND_COLOR);
        
        // Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Header
        mainPanel.add(createHeaderPanel(), BorderLayout.NORTH);
        
        // Form Panel (Scrollable)
        JScrollPane scrollPane = new JScrollPane(createFormPanel());
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Button Panel
        mainPanel.add(createButtonPanel(), BorderLayout.SOUTH);
        
        this.add(mainPanel);
        this.setVisible(true);
        
        // Auto-generate patient ID
        generatePatientID();
    }
    
    private JPanel createHeaderPanel() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(PRIMARY_COLOR);
        header.setBorder(new EmptyBorder(25, 30, 25, 30));
        
        JLabel titleLabel = new JLabel("➕ Add New Patient");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(Color.WHITE);
        
        JLabel subtitleLabel = new JLabel("Fill in patient information below");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        subtitleLabel.setForeground(new Color(255, 255, 255, 200));
        
        JPanel textPanel = new JPanel(new GridLayout(2, 1, 0, 8));
        textPanel.setBackground(PRIMARY_COLOR);
        textPanel.add(titleLabel);
        textPanel.add(subtitleLabel);
        
        header.add(textPanel, BorderLayout.WEST);
        
        return header;
    }

    
    private JPanel createFormPanel() {
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(CARD_COLOR);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(PRIMARY_COLOR, 2, true),
            new EmptyBorder(30, 40, 30, 40)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 10, 8, 10);
        
        int row = 0;
        
        // Section 1: Basic Information
        addSectionTitle(formPanel, gbc, row++, "📋 Basic Information");
        
        // Patient ID (Auto-generated)
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(createLabel("Patient ID:"), gbc);
        gbc.gridx = 1;
        JPanel idPanel = new JPanel(new BorderLayout(10, 0));
        idPanel.setBackground(CARD_COLOR);
        patientIDField = createTextField(false);
        patientIDField.setBackground(new Color(240, 240, 240));
        generateIDBtn = createSmallButton("🔄 Generate", SECONDARY_COLOR);
        idPanel.add(patientIDField, BorderLayout.CENTER);
        idPanel.add(generateIDBtn, BorderLayout.EAST);
        formPanel.add(idPanel, gbc);
        row++;
        
        // Name
        addFormField(formPanel, gbc, row++, "Full Name:", nameField = createTextField(true));
        
        // Date of Birth
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(createLabel("Date of Birth:"), gbc);
        gbc.gridx = 1;
        JPanel dobPanel = new JPanel(new BorderLayout(10, 0));
        dobPanel.setBackground(CARD_COLOR);
        dobField = createTextField(true);
        dobField.setToolTipText("Format: YYYY-MM-DD");
        JLabel dobHint = new JLabel("(YYYY-MM-DD)");
        dobHint.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        dobHint.setForeground(Color.GRAY);
        dobPanel.add(dobField, BorderLayout.CENTER);
        dobPanel.add(dobHint, BorderLayout.EAST);
        formPanel.add(dobPanel, gbc);
        row++;
        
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
        
        // Section 2: Contact Information
        addSectionTitle(formPanel, gbc, row++, "📞 Contact Information");
        
        // Phone
        addFormField(formPanel, gbc, row++, "Phone Number:", phoneField = createTextField(true));
        
        // Email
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
        
        // County
        addFormField(formPanel, gbc, row++, "County:", countyField = createTextField(true));
        
        // Section 3: Emergency Contact
        addSectionTitle(formPanel, gbc, row++, "🚨 Emergency Contact");
        
        addFormField(formPanel, gbc, row++, "Contact Name:", emergencyNameField = createTextField(true));
        addFormField(formPanel, gbc, row++, "Relationship:", emergencyRelationField = createTextField(true));
        addFormField(formPanel, gbc, row++, "Contact Phone:", emergencyPhoneField = createTextField(true));
        
        // Section 4: Admission Details
        addSectionTitle(formPanel, gbc, row++, "🏥 Admission Details");
        
        // Admission Date
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(createLabel("Admission Date:"), gbc);
        gbc.gridx = 1;
        JPanel admissionPanel = new JPanel(new BorderLayout(10, 0));
        admissionPanel.setBackground(CARD_COLOR);
        admissionDateField = createTextField(true);
        admissionDateField.setToolTipText("Format: YYYY-MM-DD");
        autoFillDateBtn = createSmallButton("📅 Today", SUCCESS_COLOR);
        admissionPanel.add(admissionDateField, BorderLayout.CENTER);
        admissionPanel.add(autoFillDateBtn, BorderLayout.EAST);
        formPanel.add(admissionPanel, gbc);
        row++;
        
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
        
        // Room/Ward Number with selector
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(createLabel("Room/Ward Number:"), gbc);
        gbc.gridx = 1;
        JPanel roomPanel = new JPanel(new BorderLayout(10, 0));
        roomPanel.setBackground(CARD_COLOR);
        roomField = createTextField(false);
        roomField.setEditable(false);
        roomField.setBackground(new Color(240, 240, 240));
        selectRoomBtn = createSmallButton("🏥 Select Room", SECONDARY_COLOR);
        roomPanel.add(roomField, BorderLayout.CENTER);
        roomPanel.add(selectRoomBtn, BorderLayout.EAST);
        formPanel.add(roomPanel, gbc);
        row++;
        
        addFormField(formPanel, gbc, row++, "Bed Number:", bedField = createTextField(false));
        
        // Section 5: Insurance Information
        addSectionTitle(formPanel, gbc, row++, "💳 Insurance Information");
        
        addFormField(formPanel, gbc, row++, "Insurance Provider:", insuranceProviderField = createTextField(false));
        addFormField(formPanel, gbc, row++, "Policy Number:", policyNumberField = createTextField(false));
        
        return formPanel;
    }
    
    private void addSectionTitle(JPanel panel, GridBagConstraints gbc, int row, String title) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 10, 10, 10);
        
        JLabel sectionLabel = new JLabel(title);
        sectionLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        sectionLabel.setForeground(PRIMARY_COLOR);
        panel.add(sectionLabel, gbc);
        
        gbc.gridwidth = 1;
        gbc.insets = new Insets(8, 10, 8, 10);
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
        
        if (required) {
            field.setToolTipText("Required field");
        }
        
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
        button.setPreferredSize(new Dimension(120, 35));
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
        
        submitBtn = createButton("✅ Submit", SUCCESS_COLOR);
        clearBtn = createButton("🔄 Clear Form", WARNING_COLOR);
        cancelBtn = createButton("❌ Cancel", DANGER_COLOR);
        
        buttonPanel.add(submitBtn);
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
        button.setPreferredSize(new Dimension(180, 50));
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
    
    private void generatePatientID() {
        String newID = patientController.generatePatientID();
        patientIDField.setText(newID);
    }
    
    private void fillTodayDate() {
        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        admissionDateField.setText(today.format(formatter));
    }
    
    private void clearForm() {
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
        roomField.setText("");
        bedField.setText("");
        insuranceProviderField.setText("");
        policyNumberField.setText("");
        genderCombo.setSelectedIndex(0);
        bloodGroupCombo.setSelectedIndex(0);
        assignedDoctorCombo.setSelectedIndex(0);
        assignedNurseCombo.setSelectedIndex(0);
        generatePatientID();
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
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JLabel headerLabel = new JLabel("🏥 Select Available Room");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.add(headerLabel, BorderLayout.WEST);
        
        // Filter Panel
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        filterPanel.setBackground(CARD_COLOR);
        filterPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        
        JLabel filterLabel = new JLabel("Filter by:");
        filterLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        JComboBox<String> roomTypeFilter = new JComboBox<>(new String[]{
            "All Types", "Single", "Double", "Suite", "ICU", "Emergency", "Operating", "Maternity"
        });
        roomTypeFilter.setPreferredSize(new Dimension(150, 30));
        
        JComboBox<String> floorFilter = new JComboBox<>(new String[]{
            "All Floors", "Ground", "1st", "2nd", "3rd", "4th", "5th"
        });
        floorFilter.setPreferredSize(new Dimension(120, 30));
        
        JComboBox<String> acFilter = new JComboBox<>(new String[]{"All", "With AC", "Without AC"});
        acFilter.setPreferredSize(new Dimension(120, 30));
        
        JButton applyFilterBtn = new JButton("🔍 Apply Filter");
        applyFilterBtn.setBackground(SECONDARY_COLOR);
        applyFilterBtn.setForeground(Color.WHITE);
        applyFilterBtn.setFocusPainted(false);
        
        JButton resetFilterBtn = new JButton("🔄 Reset");
        resetFilterBtn.setBackground(WARNING_COLOR);
        resetFilterBtn.setForeground(Color.WHITE);
        resetFilterBtn.setFocusPainted(false);
        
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
        DefaultTableModel tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        JTable roomTable = new JTable(tableModel);
        roomTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        roomTable.setRowHeight(35);
        roomTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        roomTable.setSelectionBackground(new Color(52, 152, 219, 100));
        
        roomTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        roomTable.getTableHeader().setBackground(SECONDARY_COLOR);
        roomTable.getTableHeader().setForeground(Color.WHITE);
        roomTable.getTableHeader().setPreferredSize(new Dimension(0, 40));
        
        JScrollPane scrollPane = new JScrollPane(roomTable);
        scrollPane.setBorder(new LineBorder(new Color(189, 195, 199), 1));
        
        // Load available rooms
        Runnable loadRooms = () -> {
            tableModel.setRowCount(0);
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
                    tableModel.addRow(row);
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
        
        JButton refreshRoomsBtn = new JButton("🔄 Refresh");
        refreshRoomsBtn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        refreshRoomsBtn.setBackground(SECONDARY_COLOR);
        refreshRoomsBtn.setForeground(Color.WHITE);
        refreshRoomsBtn.setFocusPainted(false);
        refreshRoomsBtn.setPreferredSize(new Dimension(150, 45));
        
        JButton selectBtn = new JButton("✅ Select Room");
        selectBtn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        selectBtn.setBackground(SUCCESS_COLOR);
        selectBtn.setForeground(Color.WHITE);
        selectBtn.setFocusPainted(false);
        selectBtn.setPreferredSize(new Dimension(180, 45));
        
        JButton cancelBtn = new JButton("❌ Cancel");
        cancelBtn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        cancelBtn.setBackground(DANGER_COLOR);
        cancelBtn.setForeground(Color.WHITE);
        cancelBtn.setFocusPainted(false);
        cancelBtn.setPreferredSize(new Dimension(150, 45));
        
        refreshRoomsBtn.addActionListener(e -> {
            roomController.loadRooms(); // Reload from file
            loadRooms.run();
            JOptionPane.showMessageDialog(roomDialog,
                "✅ Room list refreshed!",
                "Refreshed",
                JOptionPane.INFORMATION_MESSAGE);
        });
        
        selectBtn.addActionListener(e -> {
            int selectedRow = roomTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(roomDialog,
                    "⚠️ Please select a room from the table!",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String roomNumber = (String) tableModel.getValueAt(selectedRow, 0);
            String roomType = (String) tableModel.getValueAt(selectedRow, 1);
            String availableBeds = tableModel.getValueAt(selectedRow, 4).toString();
            
            roomField.setText(roomNumber + " (" + roomType + " - " + availableBeds + " beds available)");
            roomDialog.dispose();
        });
        
        cancelBtn.addActionListener(e -> roomDialog.dispose());
        
        buttonPanel.add(refreshRoomsBtn);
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
        // Required fields validation
        if (patientIDField.getText().trim().isEmpty()) {
            showError("Patient ID is required!");
            return false;
        }
        
        if (nameField.getText().trim().isEmpty()) {
            showError("Patient name is required!");
            nameField.requestFocus();
            return false;
        }
        
        if (dobField.getText().trim().isEmpty()) {
            showError("Date of birth is required!");
            dobField.requestFocus();
            return false;
        }
        
        if (phoneField.getText().trim().isEmpty()) {
            showError("Phone number is required!");
            phoneField.requestFocus();
            return false;
        }
        
        if (emailField.getText().trim().isEmpty()) {
            showError("Email is required!");
            emailField.requestFocus();
            return false;
        }
        
        if (addressArea.getText().trim().isEmpty()) {
            showError("Address is required!");
            addressArea.requestFocus();
            return false;
        }
        
        if (countyField.getText().trim().isEmpty()) {
            showError("County is required!");
            countyField.requestFocus();
            return false;
        }
        
        if (emergencyNameField.getText().trim().isEmpty()) {
            showError("Emergency contact name is required!");
            emergencyNameField.requestFocus();
            return false;
        }
        
        if (emergencyPhoneField.getText().trim().isEmpty()) {
            showError("Emergency contact phone is required!");
            emergencyPhoneField.requestFocus();
            return false;
        }
        
        if (admissionDateField.getText().trim().isEmpty()) {
            showError("Admission date is required!");
            admissionDateField.requestFocus();
            return false;
        }
        
        // Email validation
        String email = emailField.getText().trim();
        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            showError("Invalid email format!");
            emailField.requestFocus();
            return false;
        }
        
        // Phone validation (basic)
        String phone = phoneField.getText().trim();
        if (!phone.matches("^[0-9+\\-\\s()]+$")) {
            showError("Invalid phone number format!");
            phoneField.requestFocus();
            return false;
        }
        
        return true;
    }
    
    private void submitForm() {
        if (!validateForm()) {
            return;
        }
        
        // Create patient object
        Patient patient = new Patient();
        patient.setPatientId(patientIDField.getText().trim());
        patient.setName(nameField.getText().trim());
        patient.setDOB(dobField.getText().trim());
        patient.setGender((String) genderCombo.getSelectedItem());
        patient.setBloodGroup((String) bloodGroupCombo.getSelectedItem());
        patient.setAddress(addressArea.getText().trim());
        patient.setCounty(countyField.getText().trim());
        patient.setPhoneNumber(phoneField.getText().trim());
        patient.setEmail(emailField.getText().trim());
        patient.setEmergencyContactName(emergencyNameField.getText().trim());
        patient.setEmergencyContactRelation(emergencyRelationField.getText().trim());
        patient.setEmergencyContactPhone(emergencyPhoneField.getText().trim());
        patient.setAdmissionDate(admissionDateField.getText().trim());
        patient.setAssignedDate(assignedDateField.getText().trim());
        patient.setRoomWardNumber(roomField.getText().trim());
        patient.setBedNumber(bedField.getText().trim());
        patient.setInsuranceProvider(insuranceProviderField.getText().trim());
        patient.setPolicyNumber(policyNumberField.getText().trim());
        
        // Get assigned doctor and nurse IDs
        String assignedDoctorId = null;
        String assignedNurseId = null;
        
        String doctorSelection = (String) assignedDoctorCombo.getSelectedItem();
        if (doctorSelection != null && !doctorSelection.startsWith("--")) {
            assignedDoctorId = doctorSelection.split(" - ")[0];
        }
        
        String nurseSelection = (String) assignedNurseCombo.getSelectedItem();
        if (nurseSelection != null && !nurseSelection.startsWith("--")) {
            assignedNurseId = nurseSelection.split(" - ")[0];
        }
        
        // Allocate room if selected
        String roomText = roomField.getText().trim();
        String roomNumber = null;
        if (!roomText.isEmpty()) {
            // Extract room number from format "Room-101 (Single - 2 beds available)"
            if (roomText.contains("(")) {
                roomNumber = roomText.substring(0, roomText.indexOf("(")).trim();
            } else {
                roomNumber = roomText;
            }
            
            // Allocate room to patient with doctor and nurse assignment
            boolean roomAllocated = roomController.allocateRoomToPatient(roomNumber, patient.getPatientId());
            if (!roomAllocated) {
                showError("Failed to allocate room. The room may no longer be available.");
                return;
            }
            
            // Update room with doctor and nurse assignments and check-in time
            Room room = roomController.getRoomByNumber(roomNumber);
            if (room != null) {
                if (assignedDoctorId != null) {
                    room.setAssignedDoctorId(assignedDoctorId);
                }
                if (assignedNurseId != null) {
                    room.setAssignedNurseId(assignedNurseId);
                }
                // Set check-in time to now
                room.setCheckInTime(LocalDateTime.now());
                roomController.updateRoom(room);
            }
        }
        
        // Save patient
        boolean success = patientController.insertPatient(patient);
        
        if (success) {
            String message = "✅ Patient registered successfully!\n\nPatient ID: " + patient.getPatientId();
            if (roomNumber != null) {
                message += "\n🏥 Room allocated: " + roomNumber;
            }
            
            JOptionPane.showMessageDialog(this,
                message,
                "Success",
                JOptionPane.INFORMATION_MESSAGE);
            
            int choice = JOptionPane.showConfirmDialog(this,
                "Do you want to add another patient?",
                "Add Another?",
                JOptionPane.YES_NO_OPTION);
            
            if (choice == JOptionPane.YES_OPTION) {
                clearForm();
            } else {
                dispose();
                new PatientManagementGUI();
            }
        } else {
            showError("Failed to register patient. Patient ID may already exist.");
        }
    }
    
    private void showError(String message) {
        JOptionPane.showMessageDialog(this,
            "⚠️ " + message,
            "Validation Error",
            JOptionPane.WARNING_MESSAGE);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == generateIDBtn) {
            generatePatientID();
        } else if (e.getSource() == autoFillDateBtn) {
            fillTodayDate();
        } else if (e.getSource() == selectRoomBtn) {
            showRoomSelector();
        } else if (e.getSource() == submitBtn) {
            submitForm();
        } else if (e.getSource() == clearBtn) {
            int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to clear all fields?",
                "Clear Form",
                JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                clearForm();
            }
        } else if (e.getSource() == cancelBtn) {
            int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to cancel? All data will be lost.",
                "Cancel",
                JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                dispose();
                new PatientManagementGUI();
            }
        }
    }
    
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> new AddPatientGUI());
    }
}
