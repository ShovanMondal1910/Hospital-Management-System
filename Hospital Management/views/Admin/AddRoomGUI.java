package views.Admin;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.border.*;
import models.Room;
import controllers.RoomController;

/**
 * Modern Full-Screen Hospital Room Management GUI
 * Organized with tabbed sections for better UX
 */
public class AddRoomGUI extends JFrame implements ActionListener {
    
    // Controllers
    private RoomController roomController;
    
    // Main Components
    private JTabbedPane tabbedPane;
    private JPanel mainPanel;
    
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
    private JButton addButton, clearButton, cancelButton;
    
    // Colors
    private final Color PRIMARY_COLOR = new Color(41, 128, 185);
    private final Color SUCCESS_COLOR = new Color(46, 204, 113);
    private final Color BACKGROUND_COLOR = new Color(236, 240, 241);
    private final Color PANEL_COLOR = Color.WHITE;
    
    public AddRoomGUI() {
        super("Hospital Room Management - Add New Room");
        roomController = new RoomController();
        
        // Full screen setup
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1200, 700));
        
        initializeComponents();
        layoutComponents();
        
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
        
        // Add tabs
        tabbedPane.addTab("Basic Info", createBasicInfoPanel());
        tabbedPane.addTab("Facilities", createFacilitiesPanel());
        tabbedPane.addTab("Services", createServicesPanel());
        tabbedPane.addTab("Additional", createAdditionalPanel());
    }
    
    private JPanel createBasicInfoPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(PANEL_COLOR);
        panel.setBorder(createTitledBorder("Basic Room Information"));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 15, 10, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        int row = 0;
        
        // Room Number
        addFormField(panel, gbc, row++, "Room Number:", 
            roomNumberField = createTextField("e.g., R-101, ICU-201"));
        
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
            "4th Floor", "5th Floor", "6th Floor", "7th Floor", "8th Floor", "9th Floor", "10th Floor", "11th Floor", "12th Floor", "13th Floor"
            , "14th Floor", "15th Floor", "16th Floor", "17th Floor", "18th Floor", "19th Floor", "20th Floor"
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
        
        JLabel titleLabel = new JLabel("Add New Hospital Room");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        
        JLabel subtitleLabel = new JLabel("Complete all required fields to register a new room");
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
        
        addButton = createStyledButton("Add Room", SUCCESS_COLOR);
        clearButton = createStyledButton("Clear All", new Color(149, 165, 166));
        cancelButton = createStyledButton("Cancel", new Color(231, 76, 60));
        
        addButton.addActionListener(this);
        clearButton.addActionListener(this);
        cancelButton.addActionListener(this);
        
        panel.add(clearButton);
        panel.add(cancelButton);
        panel.add(addButton);
        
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
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addButton) {
            addRoom();
        } 
        else if (e.getSource() == clearButton) {
            clearAllFields();
        } 
        else if (e.getSource() == cancelButton) {
         new AdminGUI();
         dispose(); 
        }
    }
    
    private void addRoom() {
        try {
            // Validate required fields
            if (roomNumberField.getText().trim().isEmpty()) {
                showError("Room Number is required!");
                return;
            }
            
            if (priceField.getText().trim().isEmpty()) {
                showError("Price is required!");
                return;
            }
            
            if (bedCapacityField.getText().trim().isEmpty()) {
                showError("Bed Capacity is required!");
                return;
            }
            
            // Create Room object
            Room room = new Room();
            
            // Basic Information
            room.setRoomNumber(roomNumberField.getText().trim());
            room.setRoomType((String) roomTypeCombo.getSelectedItem());
            room.setPricePerDay(Double.parseDouble(priceField.getText().trim()));
            room.setBedCapacity(Integer.parseInt(bedCapacityField.getText().trim()));
            room.setStatus((String) statusCombo.getSelectedItem());
            
            // Room Details
            room.setFloor((String) floorCombo.getSelectedItem());
            room.setWing((String) wingCombo.getSelectedItem());
            room.setRoomSize(Double.parseDouble(roomSizeField.getText().trim()));
            room.setViewType((String) viewTypeCombo.getSelectedItem());
            
            // Basic Facilities
            room.setHasWifi(wifiCheck.isSelected());
            room.setHasAC(acCheck.isSelected());
            room.setHasTV(tvCheck.isSelected());
            room.setHasPrivateBathroom(privateBathroomCheck.isSelected());
            room.setHasRefrigerator(refrigeratorCheck.isSelected());
            room.setHasAttendantBed(attendantBedCheck.isSelected());
            
            // Medical Equipment
            room.setHasOxygenSupply(oxygenSupplyCheck.isSelected());
            room.setHasVentilator(ventilatorCheck.isSelected());
            room.setHasMonitoringEquipment(monitoringEquipmentCheck.isSelected());
            room.setHasEmergencyButton(emergencyButtonCheck.isSelected());
            
            // Services
            room.setHasMealService(mealServiceCheck.isSelected());
            room.setHasLaundryService(laundryServiceCheck.isSelected());
            room.setHasPharmacyAccess(pharmacyAccessCheck.isSelected());
            room.setSpecialEquipment(specialEquipmentField.getText().trim());
            
            // Additional Info
            room.setPriorityLevel((Integer) prioritySpinner.getValue());
            room.setNotes(notesArea.getText().trim());
            
            // Save room
            if (roomController.addRoom(room)) {
                JOptionPane.showMessageDialog(
                    this,
                    "Room added successfully!\n\n" + room.toString(),
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
                );
                clearAllFields();
            } else {
                showError("Failed to add room. Room number may already exist.");
            }
            
        } catch (NumberFormatException ex) {
            showError("Please enter valid numbers for Price, Bed Capacity, and Room Size!");
        } catch (Exception ex) {
            showError("Error adding room: " + ex.getMessage());
        }
    }
    
    private void clearAllFields() {
        // Basic Info
        roomNumberField.setText("");
        priceField.setText("");
        bedCapacityField.setText("");
        roomSizeField.setText("");
        roomTypeCombo.setSelectedIndex(0);
        statusCombo.setSelectedIndex(0);
        floorCombo.setSelectedIndex(0);
        wingCombo.setSelectedIndex(0);
        viewTypeCombo.setSelectedIndex(0);
        
        // Facilities
        wifiCheck.setSelected(false);
        acCheck.setSelected(false);
        tvCheck.setSelected(false);
        privateBathroomCheck.setSelected(false);
        refrigeratorCheck.setSelected(false);
        attendantBedCheck.setSelected(false);
        oxygenSupplyCheck.setSelected(false);
        ventilatorCheck.setSelected(false);
        monitoringEquipmentCheck.setSelected(false);
        emergencyButtonCheck.setSelected(false);
        
        // Services
        mealServiceCheck.setSelected(false);
        laundryServiceCheck.setSelected(false);
        pharmacyAccessCheck.setSelected(false);
        specialEquipmentField.setText("");
        
        // Additional
        prioritySpinner.setValue(3);
        notesArea.setText("");
    }
    
    private void showError(String message) {
        JOptionPane.showMessageDialog(
            this,
            message,
            "Input Error",
            JOptionPane.ERROR_MESSAGE
        );
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AddRoomGUI());
    }
}
