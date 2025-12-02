package views.Admin;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.border.*;
import models.Room;
import controllers.RoomController;
import java.util.List;

/**
 * Modern Full-Screen Hospital Room Edit GUI
 * Allows editing and deleting existing rooms
 */
public class EditRoomGUI extends JFrame implements ActionListener {
    
    // Controllers
    private RoomController roomController;
    
    // Main Components
    private JTabbedPane tabbedPane;
    private JPanel mainPanel;
    
    // Room Selection Panel
    private JComboBox<String> roomSelectionCombo;
    private JButton loadButton, refreshButton;
    private JTextArea roomInfoArea;
    private Room currentRoom;
    
    // Basic Information Panel
    private JTextField roomNumberField, priceField, bedCapacityField, roomSizeField;
    private JComboBox<String> roomTypeCombo, statusCombo, floorCombo, wingCombo, viewTypeCombo;
    
    // Facilities Panel - Basic
    private JCheckBox wifiCheck, acCheck, tvCheck, privateBathroomCheck;
    private JCheckBox refrigeratorCheck, attendantBedCheck;
    
    // Facilities Panel - Medical
    private JCheckBox oxygenSupplyCheck, ventilatorCheck, monitoringEquipmentCheck;
    private JCheckBox emergencyButtonCheck;
    
    // Services Panel
    private JCheckBox mealServiceCheck, laundryServiceCheck, pharmacyAccessCheck;
    private JTextField specialEquipmentField;
    
    // Additional Info Panel
    private JSpinner prioritySpinner;
    private JTextArea notesArea;
    
    // Buttons
    private JButton updateButton, cancelButton;
    
    // Colors - Orange theme for Edit
    private final Color PRIMARY_COLOR = new Color(230, 126, 34);  // Orange
    private final Color SUCCESS_COLOR = new Color(46, 204, 113);
    private final Color BACKGROUND_COLOR = new Color(236, 240, 241);
    private final Color PANEL_COLOR = Color.WHITE;
    
    public EditRoomGUI() {
        super("Hospital Room Management - Edit Room");
        roomController = new RoomController();
        
        // Full screen setup
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1200, 700));
        
        initializeComponents();
        layoutComponents();
        disableEditingTabs();  // Disable until room is loaded
        
        setVisible(true);
    }
    
    private void initializeComponents() {
        // Main panel with modern background
        mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(20, 20));
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Create tabbed pane
        tabbedPane = new JTabbedPane(JTabbedPane.LEFT);
        tabbedPane.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tabbedPane.setBackground(PANEL_COLOR);
        
        // Add tabs - Selection tab first
        tabbedPane.addTab("Select Room", createRoomSelectionPanel());
        tabbedPane.addTab("Basic Info", createBasicInfoPanel());
        tabbedPane.addTab("Facilities", createFacilitiesPanel());
        tabbedPane.addTab("Services", createServicesPanel());
        tabbedPane.addTab("Additional", createAdditionalPanel());
        
        // Now populate room list after buttons are created
        populateRoomList();
    }
    
    private JPanel createRoomSelectionPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(PANEL_COLOR);
        panel.setBorder(createTitledBorder("Select Room to Edit"));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 20, 15, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Room Selection Label
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        JLabel selectLabel = new JLabel("Choose a room from the list:");
        selectLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        panel.add(selectLabel, gbc);
        
        // Room Selection Combo
        gbc.gridy = 1;
        roomSelectionCombo = new JComboBox<>();
        roomSelectionCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        roomSelectionCombo.setPreferredSize(new Dimension(400, 35));
        panel.add(roomSelectionCombo, gbc);
        
        // Buttons Panel
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        buttonPanel.setBackground(PANEL_COLOR);
        
        loadButton = createStyledButton("Load Room", PRIMARY_COLOR);
        refreshButton = createStyledButton("Refresh List", new Color(52, 152, 219));
        
        loadButton.addActionListener(this);
        refreshButton.addActionListener(this);
        
        buttonPanel.add(loadButton);
        buttonPanel.add(refreshButton);
        panel.add(buttonPanel, gbc);
        
        // Room Info Display
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        
        JLabel infoLabel = new JLabel("Room Information:");
        infoLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(infoLabel, gbc);
        
        gbc.gridy = 4;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        roomInfoArea = new JTextArea(15, 50);
        roomInfoArea.setFont(new Font("Consolas", Font.PLAIN, 13));
        roomInfoArea.setEditable(false);
        roomInfoArea.setBackground(new Color(250, 250, 250));
        roomInfoArea.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        roomInfoArea.setText("No room selected. Please select a room and click 'Load Room'.");
        JScrollPane infoScroll = new JScrollPane(roomInfoArea);
        panel.add(infoScroll, gbc);
        
        return panel;
    }
    
    private JPanel createBasicInfoPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(PANEL_COLOR);
        panel.setBorder(createTitledBorder("Basic Room Information"));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 15, 10, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        int row = 0;
        
        // Room Number - READ ONLY
        roomNumberField = createTextField("e.g., R-101, ICU-201");
        roomNumberField.setEditable(false);
        roomNumberField.setBackground(new Color(220, 220, 220));
        addFormField(panel, gbc, row++, "Room Number:", roomNumberField);
        
        // Room Type
        roomTypeCombo = new JComboBox<>(new String[]{
            "Single", "Double", "Suite", "ICU", "Emergency", "Operating", "Maternity"
        });
        styleComboBox(roomTypeCombo);
        addFormField(panel, gbc, row++, "Room Type:", roomTypeCombo);
        
        // Price Per Day
        addFormField(panel, gbc, row++, "Price Per Day ($):", 
            priceField = createTextField("0.00"));
        
        // Bed Capacity
        addFormField(panel, gbc, row++, "Bed Capacity:", 
            bedCapacityField = createTextField("1"));
        
        // Floor
        floorCombo = new JComboBox<>(new String[]{
            "Ground Floor", "1st Floor", "2nd Floor", "3rd Floor", 
            "4th Floor", "5th Floor", "6th Floor", "7th Floor"
        });
        styleComboBox(floorCombo);
        addFormField(panel, gbc, row++, "Floor:", floorCombo);
        
        // Wing
        wingCombo = new JComboBox<>(new String[]{"North", "South", "East", "West"});
        styleComboBox(wingCombo);
        addFormField(panel, gbc, row++, "Wing:", wingCombo);
        
        // Room Size
        addFormField(panel, gbc, row++, "Room Size (sq m):", 
            roomSizeField = createTextField("25.0"));
        
        // View Type
        viewTypeCombo = new JComboBox<>(new String[]{"Garden", "City", "Courtyard", "None"});
        styleComboBox(viewTypeCombo);
        addFormField(panel, gbc, row++, "View Type:", viewTypeCombo);
        
        // Status
        statusCombo = new JComboBox<>(new String[]{
            "Available", "Occupied", "Maintenance", "Reserved", "Cleaning"
        });
        styleComboBox(statusCombo);
        addFormField(panel, gbc, row++, "Status:", statusCombo);
        
        return panel;
    }
    
    private JPanel createFacilitiesPanel() {
        JPanel mainPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        mainPanel.setBackground(PANEL_COLOR);
        
        // Basic Facilities
        JPanel basicPanel = new JPanel(new GridLayout(0, 1, 5, 10));
        basicPanel.setBackground(PANEL_COLOR);
        basicPanel.setBorder(createTitledBorder("Basic Facilities"));
        
        wifiCheck = createStyledCheckBox("WiFi Available");
        acCheck = createStyledCheckBox("Air Conditioning");
        tvCheck = createStyledCheckBox("Television");
        privateBathroomCheck = createStyledCheckBox("Private Bathroom");
        refrigeratorCheck = createStyledCheckBox("Refrigerator");
        attendantBedCheck = createStyledCheckBox("Attendant Bed");
        
        basicPanel.add(wifiCheck);
        basicPanel.add(acCheck);
        basicPanel.add(tvCheck);
        basicPanel.add(privateBathroomCheck);
        basicPanel.add(refrigeratorCheck);
        basicPanel.add(attendantBedCheck);
        
        // Medical Equipment
        JPanel medicalPanel = new JPanel(new GridLayout(0, 1, 5, 10));
        medicalPanel.setBackground(PANEL_COLOR);
        medicalPanel.setBorder(createTitledBorder("Medical Equipment"));
        
        oxygenSupplyCheck = createStyledCheckBox("Oxygen Supply");
        ventilatorCheck = createStyledCheckBox("Ventilator");
        monitoringEquipmentCheck = createStyledCheckBox("Monitoring Equipment");
        emergencyButtonCheck = createStyledCheckBox("Emergency Button");
        
        medicalPanel.add(oxygenSupplyCheck);
        medicalPanel.add(ventilatorCheck);
        medicalPanel.add(monitoringEquipmentCheck);
        medicalPanel.add(emergencyButtonCheck);
        
        mainPanel.add(basicPanel);
        mainPanel.add(medicalPanel);
        
        return mainPanel;
    }
    
    private JPanel createServicesPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(PANEL_COLOR);
        panel.setBorder(createTitledBorder("Additional Services"));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 15, 10, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        
        mealServiceCheck = createStyledCheckBox("Meal Service");
        panel.add(mealServiceCheck, gbc);
        
        gbc.gridy++;
        laundryServiceCheck = createStyledCheckBox("Laundry Service");
        panel.add(laundryServiceCheck, gbc);
        
        gbc.gridy++;
        pharmacyAccessCheck = createStyledCheckBox("Pharmacy Access");
        panel.add(pharmacyAccessCheck, gbc);
        
        gbc.gridy++;
        gbc.gridwidth = 1;
        JLabel specialEquipLabel = new JLabel("Special Equipment:");
        specialEquipLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        panel.add(specialEquipLabel, gbc);
        
        gbc.gridx = 1;
        specialEquipmentField = createTextField("e.g., Dialysis, X-Ray");
        panel.add(specialEquipmentField, gbc);
        
        return panel;
    }
    
    private JPanel createAdditionalPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(PANEL_COLOR);
        panel.setBorder(createTitledBorder("Additional Information"));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 15, 10, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Priority Level
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel priorityLabel = new JLabel("Priority Level (1-5):");
        priorityLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        panel.add(priorityLabel, gbc);
        
        gbc.gridx = 1;
        prioritySpinner = new JSpinner(new SpinnerNumberModel(3, 1, 5, 1));
        prioritySpinner.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        ((JSpinner.DefaultEditor) prioritySpinner.getEditor()).getTextField().setColumns(10);
        panel.add(prioritySpinner, gbc);
        
        // Notes
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        JLabel notesLabel = new JLabel("Notes:");
        notesLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        panel.add(notesLabel, gbc);
        
        gbc.gridy = 2;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        notesArea = new JTextArea(10, 40);
        notesArea.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        notesArea.setLineWrap(true);
        notesArea.setWrapStyleWord(true);
        notesArea.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        JScrollPane notesScroll = new JScrollPane(notesArea);
        panel.add(notesScroll, gbc);
        
        return panel;
    }
    
    private void layoutComponents() {
        // Header Panel
        JPanel headerPanel = createHeaderPanel();
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Center - Tabbed Pane
        mainPanel.add(tabbedPane, BorderLayout.CENTER);
        
        // Bottom - Buttons
        JPanel buttonPanel = createButtonPanel();
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(PRIMARY_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        
        JLabel titleLabel = new JLabel("Edit Hospital Room");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        
        JLabel subtitleLabel = new JLabel("Select a room, modify details, and save changes");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(236, 240, 241));
        
        JPanel textPanel = new JPanel(new GridLayout(2, 1, 0, 5));
        textPanel.setBackground(PRIMARY_COLOR);
        textPanel.add(titleLabel);
        textPanel.add(subtitleLabel);
        
        panel.add(textPanel, BorderLayout.WEST);
        
        return panel;
    }
    
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 15));
        panel.setBackground(BACKGROUND_COLOR);
        
        cancelButton = createStyledButton("Cancel", new Color(149, 165, 166));
        updateButton = createStyledButton("Update Room", SUCCESS_COLOR);
        
        cancelButton.addActionListener(this);
        updateButton.addActionListener(this);
        
        panel.add(cancelButton);
        panel.add(updateButton);
        
        return panel;
    }
    
    // Helper Methods for Styling
    private JTextField createTextField(String placeholder) {
        JTextField field = new JTextField(20);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        return field;
    }
    
    private void styleComboBox(JComboBox<String> combo) {
        combo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        combo.setBackground(Color.WHITE);
    }
    
    private JCheckBox createStyledCheckBox(String text) {
        JCheckBox check = new JCheckBox(text);
        check.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        check.setBackground(PANEL_COLOR);
        check.setFocusPainted(false);
        return check;
    }
    
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(140, 40));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor);
            }
        });
        
        return button;
    }
    
    private TitledBorder createTitledBorder(String title) {
        TitledBorder border = BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
            title,
            TitledBorder.LEFT,
            TitledBorder.TOP,
            new Font("Segoe UI", Font.BOLD, 16),
            PRIMARY_COLOR
        );
        return border;
    }
    
    private void addFormField(JPanel panel, GridBagConstraints gbc, int row, 
                             String labelText, Component field) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0.3;
        
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        panel.add(label, gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        panel.add(field, gbc);
    }
    
    // Room Management Methods
    private void populateRoomList() {
        roomSelectionCombo.removeAllItems();
        List<Room> rooms = roomController.getAllRooms();
        
        if (rooms.isEmpty()) {
            roomSelectionCombo.addItem("No rooms available");
            loadButton.setEnabled(false);
        } else {
            for (Room room : rooms) {
                String displayText = String.format("%s - %s", 
                    room.getRoomNumber(), room.getRoomType());
                roomSelectionCombo.addItem(displayText);
            }
            loadButton.setEnabled(true);
        }
    }
    
    private void loadSelectedRoom() {
        String selected = (String) roomSelectionCombo.getSelectedItem();
        if (selected == null || selected.equals("No rooms available")) {
            showError("Please select a valid room!");
            return;
        }
        
        // Extract room number from selection
        String roomNumber = selected.split(" - ")[0];
        currentRoom = roomController.getRoomByNumber(roomNumber);
        
        if (currentRoom == null) {
            showError("Room not found!");
            return;
        }
        
        // Populate all fields with room data
        populateFields(currentRoom);
        
        // Enable editing tabs
        enableEditingTabs();
        
        // Switch to Basic Info tab
        tabbedPane.setSelectedIndex(1);
        
        // Update info area
        updateRoomInfoDisplay();
        
        JOptionPane.showMessageDialog(
            this,
            "Room loaded successfully!\nYou can now edit the room details.",
            "Room Loaded",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
    
    private void populateFields(Room room) {
        // Basic Information
        roomNumberField.setText(room.getRoomNumber());
        roomTypeCombo.setSelectedItem(room.getRoomType());
        priceField.setText(String.valueOf(room.getPricePerDay()));
        bedCapacityField.setText(String.valueOf(room.getBedCapacity()));
        statusCombo.setSelectedItem(room.getStatus());
        
        // Room Details
        floorCombo.setSelectedItem(room.getFloor());
        wingCombo.setSelectedItem(room.getWing());
        roomSizeField.setText(String.valueOf(room.getRoomSize()));
        viewTypeCombo.setSelectedItem(room.getViewType());
        
        // Basic Facilities
        wifiCheck.setSelected(room.hasWifi());
        acCheck.setSelected(room.hasAC());
        tvCheck.setSelected(room.hasTV());
        privateBathroomCheck.setSelected(room.hasPrivateBathroom());
        refrigeratorCheck.setSelected(room.hasRefrigerator());
        attendantBedCheck.setSelected(room.hasAttendantBed());
        
        // Medical Equipment
        oxygenSupplyCheck.setSelected(room.hasOxygenSupply());
        ventilatorCheck.setSelected(room.hasVentilator());
        monitoringEquipmentCheck.setSelected(room.hasMonitoringEquipment());
        emergencyButtonCheck.setSelected(room.hasEmergencyButton());
        
        // Services
        mealServiceCheck.setSelected(room.hasMealService());
        laundryServiceCheck.setSelected(room.hasLaundryService());
        pharmacyAccessCheck.setSelected(room.hasPharmacyAccess());
        specialEquipmentField.setText(room.getSpecialEquipment() != null ? room.getSpecialEquipment() : "");
        
        // Additional Info
        prioritySpinner.setValue(room.getPriorityLevel());
        notesArea.setText(room.getNotes() != null ? room.getNotes() : "");
    }
    
    private void updateRoomInfoDisplay() {
        if (currentRoom == null) {
            roomInfoArea.setText("No room selected.");
            return;
        }
        
        StringBuilder info = new StringBuilder();
        info.append("╔════════════════════════════════════════════════════════════╗\n");
        info.append("                    CURRENT ROOM DETAILS                     \n");
        info.append("╚════════════════════════════════════════════════════════════╝\n\n");
        info.append(String.format("Room Number:      %s\n", currentRoom.getRoomNumber()));
        info.append(String.format("Room Type:        %s\n", currentRoom.getRoomType()));
        info.append(String.format("Status:           %s\n", currentRoom.getStatus()));
        info.append(String.format("Price/Day:        $%.2f\n", currentRoom.getPricePerDay()));
        info.append(String.format("Bed Capacity:     %d\n", currentRoom.getBedCapacity()));
        info.append(String.format("Occupied Beds:    %d\n", currentRoom.getOccupiedBeds()));
        info.append(String.format("Available Beds:   %d\n", currentRoom.getAvailableBeds()));
        info.append(String.format("Floor:            %s\n", currentRoom.getFloor()));
        info.append(String.format("Wing:             %s\n", currentRoom.getWing()));
        info.append(String.format("Room Size:        %.1f sq m\n", currentRoom.getRoomSize()));
        info.append(String.format("View Type:        %s\n", currentRoom.getViewType()));
        info.append(String.format("Priority Level:   %d\n", currentRoom.getPriorityLevel()));
        info.append("\n");
        info.append("Facilities:\n");
        info.append(String.format("  WiFi: %s  |  AC: %s  |  TV: %s\n", 
            currentRoom.hasWifi() ? "✓" : "✗",
            currentRoom.hasAC() ? "✓" : "✗",
            currentRoom.hasTV() ? "✓" : "✗"));
        info.append(String.format("  Oxygen: %s  |  Ventilator: %s  |  Monitoring: %s\n",
            currentRoom.hasOxygenSupply() ? "✓" : "✗",
            currentRoom.hasVentilator() ? "✓" : "✗",
            currentRoom.hasMonitoringEquipment() ? "✓" : "✗"));
        
        roomInfoArea.setText(info.toString());
    }
    
    private void disableEditingTabs() {
        tabbedPane.setEnabledAt(1, false);  // Basic Info
        tabbedPane.setEnabledAt(2, false);  // Facilities
        tabbedPane.setEnabledAt(3, false);  // Services
        tabbedPane.setEnabledAt(4, false);  // Additional
        updateButton.setEnabled(false);
    }
    
    private void enableEditingTabs() {
        tabbedPane.setEnabledAt(1, true);
        tabbedPane.setEnabledAt(2, true);
        tabbedPane.setEnabledAt(3, true);
        tabbedPane.setEnabledAt(4, true);
        updateButton.setEnabled(true);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loadButton) {
            loadSelectedRoom();
        } else if (e.getSource() == refreshButton) {
            populateRoomList();
            JOptionPane.showMessageDialog(
                this,
                "Room list refreshed successfully!",
                "Refreshed",
                JOptionPane.INFORMATION_MESSAGE
            );
        } else if (e.getSource() == updateButton) {
            updateRoom();
        } else if (e.getSource() == cancelButton) {
            new AdminGUI();
            dispose(); 
        }
    }
    
    private void updateRoom() {
        if (currentRoom == null) {
            showError("No room loaded! Please select and load a room first.");
            return;
        }
        
        try {
            // Validate required fields
            if (priceField.getText().trim().isEmpty()) {
                showError("Price is required!");
                return;
            }
            
            if (bedCapacityField.getText().trim().isEmpty()) {
                showError("Bed Capacity is required!");
                return;
            }
            
            // Update Room object with new data
            // Basic Information (room number stays the same)
            currentRoom.setRoomType((String) roomTypeCombo.getSelectedItem());
            currentRoom.setPricePerDay(Double.parseDouble(priceField.getText().trim()));
            currentRoom.setBedCapacity(Integer.parseInt(bedCapacityField.getText().trim()));
            currentRoom.setStatus((String) statusCombo.getSelectedItem());
            
            // Room Details
            currentRoom.setFloor((String) floorCombo.getSelectedItem());
            currentRoom.setWing((String) wingCombo.getSelectedItem());
            currentRoom.setRoomSize(Double.parseDouble(roomSizeField.getText().trim()));
            currentRoom.setViewType((String) viewTypeCombo.getSelectedItem());
            
            // Basic Facilities
            currentRoom.setHasWifi(wifiCheck.isSelected());
            currentRoom.setHasAC(acCheck.isSelected());
            currentRoom.setHasTV(tvCheck.isSelected());
            currentRoom.setHasPrivateBathroom(privateBathroomCheck.isSelected());
            currentRoom.setHasRefrigerator(refrigeratorCheck.isSelected());
            currentRoom.setHasAttendantBed(attendantBedCheck.isSelected());
            
            // Medical Equipment
            currentRoom.setHasOxygenSupply(oxygenSupplyCheck.isSelected());
            currentRoom.setHasVentilator(ventilatorCheck.isSelected());
            currentRoom.setHasMonitoringEquipment(monitoringEquipmentCheck.isSelected());
            currentRoom.setHasEmergencyButton(emergencyButtonCheck.isSelected());
            
            // Services
            currentRoom.setHasMealService(mealServiceCheck.isSelected());
            currentRoom.setHasLaundryService(laundryServiceCheck.isSelected());
            currentRoom.setHasPharmacyAccess(pharmacyAccessCheck.isSelected());
            currentRoom.setSpecialEquipment(specialEquipmentField.getText().trim());
            
            // Additional Info
            currentRoom.setPriorityLevel((Integer) prioritySpinner.getValue());
            currentRoom.setNotes(notesArea.getText().trim());
            
            // Save room
            if (roomController.updateRoom(currentRoom)) {
                JOptionPane.showMessageDialog(
                    this,
                    "Room updated successfully!\n\n" + currentRoom.toString(),
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
                );
                
                // Refresh room list and info display
                populateRoomList();
                updateRoomInfoDisplay();
            } else {
                showError("Failed to update room. Please try again.");
            }
            
        } catch (NumberFormatException ex) {
            showError("Please enter valid numbers for Price, Bed Capacity, and Room Size!");
        } catch (Exception ex) {
            showError("Error updating room: " + ex.getMessage());
        }
    }
    
    
    private void showError(String message) {
        JOptionPane.showMessageDialog(
            this,
            message,
            "Error",
            JOptionPane.ERROR_MESSAGE
        );
    }
    
    public static void main(String[] args) {
        new EditRoomGUI();
    }
}
