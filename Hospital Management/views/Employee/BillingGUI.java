package views.Employee;

import controllers.BillingController;
import models.Bill;
import models.Patient;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class BillingGUI extends JFrame {
    private JTextField patientIdField;
    private JTextField patientNameField;
    private JTextField admissionDateField;
    private JTextField dischargeDateField;
    private JTextField stayDaysField;
    private JTextField roomNumberField;
    private JTextField roomRentPerDayField;
    private JTextField totalRoomRentField;
    
    private JTextField doctorFeeField;
    private JTextField nurseFeeField;
    private JTextField medicationFeeField;
    private JTextField labTestFeeField;
    private JTextField surgeryFeeField;
    private JTextField utilitiesFeeField;
    private JTextField mealsFeeField;
    private JTextField laundryFeeField;
    private JTextField ambulanceFeeField;
    private JTextField miscFeeField;
    
    private JTextField subtotalField;
    private JTextField taxField;
    private JTextField discountField;
    private JTextField totalAmountField;
    
    private JComboBox<String> statusCombo;
    private JComboBox<String> paymentMethodCombo;
    
    private JTable billTable;
    private DefaultTableModel tableModel;
    
    private Bill currentBill;
    private String preloadPatientId;
    
    public BillingGUI() {
        this(null);
    }
    
    public BillingGUI(String patientId) {
        this.preloadPatientId = patientId;
        setTitle("Hospital Billing System");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        initComponents();
        loadBillsTable();
        
        // Auto-search if patient ID provided
        if (preloadPatientId != null && !preloadPatientId.trim().isEmpty()) {
            SwingUtilities.invokeLater(() -> searchPatient(preloadPatientId));
        }
    }
    
    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(0, 0));
        mainPanel.setBackground(new Color(245, 245, 245));
        
        // Top Panel - Search
        JPanel searchPanel = createSearchPanel();
        mainPanel.add(searchPanel, BorderLayout.NORTH);
        
        // Center Panel - Split between form and table
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setDividerLocation(700);
        splitPane.setResizeWeight(0.5);
        splitPane.setBorder(null);
        
        // Left side - Form
        JPanel formPanel = createFormPanel();
        JScrollPane formScroll = new JScrollPane(formPanel);
        formScroll.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 5));
        formScroll.getVerticalScrollBar().setUnitIncrement(16);
        splitPane.setLeftComponent(formScroll);
        
        // Right side - Table
        JPanel tablePanel = createTablePanel();
        tablePanel.setBorder(BorderFactory.createEmptyBorder(10, 5, 10, 10));
        splitPane.setRightComponent(tablePanel);
        
        mainPanel.add(splitPane, BorderLayout.CENTER);
        
        add(mainPanel);
    }
    
    private JPanel createSearchPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(new Color(255, 140, 0));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        // Left side - Title and Back button
        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 5));
        leftPanel.setBackground(new Color(255, 140, 0));
        
        JButton backBtn = new JButton("← Back");
        backBtn.setFont(new Font("Arial", Font.BOLD, 14));
        backBtn.setBackground(new Color(220, 20, 60));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFocusPainted(false);
        backBtn.setPreferredSize(new Dimension(100, 35));
        backBtn.addActionListener(e -> {
            new EmployeeGUI();
            dispose();
        });
        leftPanel.add(backBtn);
        
        JLabel titleLabel = new JLabel("💰 Billing Management");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        leftPanel.add(titleLabel);
        
        // Center - Search controls
        JPanel centerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        centerPanel.setBackground(new Color(255, 140, 0));
        
        JLabel searchLabel = new JLabel("Patient ID:");
        searchLabel.setForeground(Color.WHITE);
        searchLabel.setFont(new Font("Arial", Font.BOLD, 14));
        centerPanel.add(searchLabel);
        
        JTextField searchField = new JTextField(20);
        searchField.setFont(new Font("Arial", Font.PLAIN, 14));
        searchField.setPreferredSize(new Dimension(200, 30));
        centerPanel.add(searchField);
        
        JButton searchBtn = new JButton("🔍 Search Patient");
        searchBtn.setFont(new Font("Arial", Font.BOLD, 14));
        searchBtn.setBackground(new Color(70, 130, 180));
        searchBtn.setForeground(Color.WHITE);
        searchBtn.setFocusPainted(false);
        searchBtn.setPreferredSize(new Dimension(160, 35));
        searchBtn.addActionListener(e -> searchPatient(searchField.getText()));
        centerPanel.add(searchBtn);
        
        JButton newBillBtn = new JButton("+ New Bill");
        newBillBtn.setFont(new Font("Arial", Font.BOLD, 14));
        newBillBtn.setBackground(new Color(34, 139, 34));
        newBillBtn.setForeground(Color.WHITE);
        newBillBtn.setFocusPainted(false);
        newBillBtn.setPreferredSize(new Dimension(130, 35));
        newBillBtn.addActionListener(e -> clearForm());
        centerPanel.add(newBillBtn);
        
        panel.add(leftPanel, BorderLayout.WEST);
        panel.add(centerPanel, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(255, 140, 0), 3),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 15, 8, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        
        int row = 0;
        
        // Patient Information Section
        addSectionHeader(panel, gbc, row++, "Patient Information");
        
        patientIdField = addFormField(panel, gbc, row++, "Patient ID:", true);
        patientNameField = addFormField(panel, gbc, row++, "Patient Name:", true);
        admissionDateField = addFormField(panel, gbc, row++, "Admission Date:", true);
        dischargeDateField = addFormField(panel, gbc, row++, "Discharge Date:", false);
        
        JButton calcDaysBtn = new JButton("Calculate Days");
        calcDaysBtn.addActionListener(e -> calculateStayDays());
        gbc.gridx = 2; gbc.gridy = row - 1;
        panel.add(calcDaysBtn, gbc);
        
        stayDaysField = addFormField(panel, gbc, row++, "Total Stay Days:", true);
        
        // Room Information Section
        addSectionHeader(panel, gbc, row++, "Room Charges");
        
        roomNumberField = addFormField(panel, gbc, row++, "Room Number:", true);
        
        // Add Load Room Rent button
        gbc.gridx = 0; gbc.gridy = row++;
        gbc.gridwidth = 2;
        JButton loadRoomRentBtn = new JButton("🔄 Load Room Rent from Room Number");
        loadRoomRentBtn.setFont(new Font("Arial", Font.BOLD, 12));
        loadRoomRentBtn.setBackground(new Color(52, 152, 219));
        loadRoomRentBtn.setForeground(Color.WHITE);
        loadRoomRentBtn.setFocusPainted(false);
        loadRoomRentBtn.addActionListener(e -> loadRoomRentByRoomNumber());
        panel.add(loadRoomRentBtn, gbc);
        gbc.gridwidth = 1;
        
        roomRentPerDayField = addFormField(panel, gbc, row++, "Room Rent/Day ($):", false);
        totalRoomRentField = addFormField(panel, gbc, row++, "Total Room Rent ($):", true);
        
        // Medical Charges Section
        addSectionHeader(panel, gbc, row++, "Medical Charges");
        
        doctorFeeField = addFormField(panel, gbc, row++, "Doctor Fee ($):", false);
        nurseFeeField = addFormField(panel, gbc, row++, "Nurse Fee ($):", false);
        medicationFeeField = addFormField(panel, gbc, row++, "Medication Fee ($):", false);
        labTestFeeField = addFormField(panel, gbc, row++, "Lab Test Fee ($):", false);
        surgeryFeeField = addFormField(panel, gbc, row++, "Surgery Fee ($):", false);
        
        // Additional Charges Section
        addSectionHeader(panel, gbc, row++, "Additional Charges");
        
        utilitiesFeeField = addFormField(panel, gbc, row++, "Utilities Fee ($):", false);
        mealsFeeField = addFormField(panel, gbc, row++, "Meals Fee ($):", false);
        laundryFeeField = addFormField(panel, gbc, row++, "Laundry Fee ($):", false);
        ambulanceFeeField = addFormField(panel, gbc, row++, "Ambulance Fee ($):", false);
        miscFeeField = addFormField(panel, gbc, row++, "Miscellaneous Fee ($):", false);
        
        // Total Section
        addSectionHeader(panel, gbc, row++, "Bill Summary");
        
        subtotalField = addFormField(panel, gbc, row++, "Subtotal ($):", true);
        taxField = addFormField(panel, gbc, row++, "Tax ($):", false);
        discountField = addFormField(panel, gbc, row++, "Discount ($):", false);
        totalAmountField = addFormField(panel, gbc, row++, "Total Amount ($):", true);
        
        // Payment Information
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("Status:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 2;
        statusCombo = new JComboBox<>(new String[]{"Unpaid", "Paid", "Partially Paid", "Cancelled"});
        panel.add(statusCombo, gbc);
        row++;
        
        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel("Payment Method:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 2;
        paymentMethodCombo = new JComboBox<>(new String[]{"Cash", "Credit Card", "Debit Card", "Insurance", "Bank Transfer"});
        panel.add(paymentMethodCombo, gbc);
        row++;
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        buttonPanel.setBackground(Color.WHITE);
        
        JButton calculateBtn = new JButton("🧮 Calculate Total");
        calculateBtn.setFont(new Font("Arial", Font.BOLD, 14));
        calculateBtn.setBackground(new Color(70, 130, 180));
        calculateBtn.setForeground(Color.WHITE);
        calculateBtn.setFocusPainted(false);
        calculateBtn.setPreferredSize(new Dimension(160, 40));
        calculateBtn.addActionListener(e -> calculateTotal());
        buttonPanel.add(calculateBtn);
        
        JButton saveBtn = new JButton("💾 Save Bill");
        saveBtn.setFont(new Font("Arial", Font.BOLD, 14));
        saveBtn.setBackground(new Color(34, 139, 34));
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFocusPainted(false);
        saveBtn.setPreferredSize(new Dimension(140, 40));
        saveBtn.addActionListener(e -> saveBill());
        buttonPanel.add(saveBtn);
        
        JButton updateBtn = new JButton("✏️ Update Bill");
        updateBtn.setFont(new Font("Arial", Font.BOLD, 14));
        updateBtn.setBackground(new Color(255, 165, 0));
        updateBtn.setForeground(Color.WHITE);
        updateBtn.setFocusPainted(false);
        updateBtn.setPreferredSize(new Dimension(150, 40));
        updateBtn.addActionListener(e -> updateBill());
        buttonPanel.add(updateBtn);
        
        JButton clearBtn = new JButton("🗑️ Clear");
        clearBtn.setFont(new Font("Arial", Font.BOLD, 14));
        clearBtn.setBackground(new Color(220, 20, 60));
        clearBtn.setForeground(Color.WHITE);
        clearBtn.setFocusPainted(false);
        clearBtn.setPreferredSize(new Dimension(120, 40));
        clearBtn.addActionListener(e -> clearForm());
        buttonPanel.add(clearBtn);
        
        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 3;
        panel.add(buttonPanel, gbc);
        
        return panel;
    }
    
    private void addSectionHeader(JPanel panel, GridBagConstraints gbc, int row, String title) {
        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 3;
        JLabel header = new JLabel(title);
        header.setFont(new Font("Arial", Font.BOLD, 16));
        header.setForeground(new Color(255, 140, 0));
        header.setBorder(BorderFactory.createEmptyBorder(10, 0, 5, 0));
        panel.add(header, gbc);
        gbc.gridwidth = 1;
    }
    
    private JTextField addFormField(JPanel panel, GridBagConstraints gbc, int row, String label, boolean readOnly) {
        gbc.gridx = 0; gbc.gridy = row;
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(lbl, gbc);
        
        gbc.gridx = 1; gbc.gridwidth = 2;
        JTextField field = new JTextField(25);
        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(250, 30));
        field.setEditable(!readOnly);
        if (readOnly) {
            field.setBackground(new Color(240, 240, 240));
        }
        panel.add(field, gbc);
        gbc.gridwidth = 1;
        
        return field;
    }
    
    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(255, 140, 0), 3),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        // Title label
        JLabel titleLabel = new JLabel("📋 All Bills");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(new Color(255, 140, 0));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        panel.add(titleLabel, BorderLayout.NORTH);
        
        String[] columns = {"Bill ID", "Patient ID", "Patient Name", "Admission", "Discharge", 
                           "Days", "Room", "Total Amount", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        billTable = new JTable(tableModel);
        billTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        billTable.setRowHeight(30);
        billTable.setFont(new Font("Arial", Font.PLAIN, 13));
        billTable.getTableHeader().setBackground(new Color(255, 140, 0));
        billTable.getTableHeader().setForeground(Color.WHITE);
        billTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        billTable.getTableHeader().setPreferredSize(new Dimension(0, 35));
        
        billTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    int row = billTable.getSelectedRow();
                    if (row >= 0) {
                        String billId = (String) tableModel.getValueAt(row, 0);
                        loadBillDetails(billId);
                    }
                }
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(billTable);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        buttonPanel.setBackground(Color.WHITE);
        
        JButton refreshBtn = new JButton("🔄 Refresh");
        refreshBtn.setFont(new Font("Arial", Font.BOLD, 13));
        refreshBtn.setBackground(new Color(70, 130, 180));
        refreshBtn.setForeground(Color.WHITE);
        refreshBtn.setFocusPainted(false);
        refreshBtn.setPreferredSize(new Dimension(130, 35));
        refreshBtn.addActionListener(e -> loadBillsTable());
        buttonPanel.add(refreshBtn);
        
        JButton deleteBtn = new JButton("🗑️ Delete Selected");
        deleteBtn.setFont(new Font("Arial", Font.BOLD, 13));
        deleteBtn.setBackground(new Color(220, 20, 60));
        deleteBtn.setForeground(Color.WHITE);
        deleteBtn.setFocusPainted(false);
        deleteBtn.setPreferredSize(new Dimension(160, 35));
        deleteBtn.addActionListener(e -> deleteSelectedBill());
        buttonPanel.add(deleteBtn);
        
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private void searchPatient(String patientId) {
        if (patientId.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a Patient ID", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        controllers.PatientController patientController = new controllers.PatientController();
        Patient patient = patientController.searchPatient(patientId.trim());
        if (patient == null) {
            JOptionPane.showMessageDialog(this, "Patient not found!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Fill patient information
        patientIdField.setText(patient.getPatientId());
        patientNameField.setText(patient.getName());
        admissionDateField.setText(patient.getAdmissionDate());
        roomNumberField.setText(patient.getRoomWardNumber());
        
        // Set discharge date to today
        dischargeDateField.setText(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
        
        // Calculate stay days
        calculateStayDays();
        
        // Try to get room rent
        try {
            String roomNumberText = patient.getRoomWardNumber();
            if (roomNumberText != null && !roomNumberText.trim().isEmpty()) {
                // Extract just the room number (e.g., "101" from "101 (Single - 1 beds available)")
                String roomNumber = roomNumberText.split("\\s+")[0].trim();
                
                controllers.RoomController roomController = new controllers.RoomController();
                models.Room room = roomController.getRoomByNumber(roomNumber);
                if (room != null) {
                    double pricePerDay = room.getPricePerDay();
                    roomRentPerDayField.setText(String.format("%.2f", pricePerDay));
                    calculateRoomRent();
                } else {
                    // Room not found, set default
                    roomRentPerDayField.setText("100.00");
                    calculateRoomRent();
                }
            } else {
                // No room assigned
                roomRentPerDayField.setText("0.00");
            }
        } catch (Exception e) {
            e.printStackTrace();
            roomRentPerDayField.setText("100.00");
            calculateRoomRent();
        }
        
        JOptionPane.showMessageDialog(this, "Patient loaded successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void loadRoomRentByRoomNumber() {
        String roomNumberText = roomNumberField.getText().trim();
        
        if (roomNumberText.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please enter a room number first", 
                "No Room Number", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Extract just the room number (e.g., "101" from "101 (Single - 1 beds available)")
        String roomNumber = roomNumberText.split("\\s+")[0].trim();
        
        try {
            controllers.RoomController roomController = new controllers.RoomController();
            models.Room room = roomController.getRoomByNumber(roomNumber);
            
            if (room != null) {
                double pricePerDay = room.getPricePerDay();
                roomRentPerDayField.setText(String.format("%.2f", pricePerDay));
                calculateRoomRent();
                JOptionPane.showMessageDialog(this, 
                    "Room rent loaded successfully!\n\n" +
                    "Room: " + roomNumber + "\n" +
                    "Type: " + room.getRoomType() + "\n" +
                    "Price per day: $" + String.format("%.2f", pricePerDay), 
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Room not found: " + roomNumber + "\n\n" +
                    "Please check the room number and try again.", 
                    "Room Not Found", 
                    JOptionPane.ERROR_MESSAGE);
                roomRentPerDayField.setText("100.00");
                calculateRoomRent();
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, 
                "Error loading room rent: " + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            roomRentPerDayField.setText("100.00");
            calculateRoomRent();
        }
    }
    
    private void calculateStayDays() {
        try {
            String admission = admissionDateField.getText();
            String discharge = dischargeDateField.getText();
            
            if (admission.isEmpty() || discharge.isEmpty()) {
                return;
            }
            
            LocalDate admissionDate = LocalDate.parse(admission);
            LocalDate dischargeDate = LocalDate.parse(discharge);
            
            long days = java.time.temporal.ChronoUnit.DAYS.between(admissionDate, dischargeDate);
            if (days < 1) days = 1;
            
            stayDaysField.setText(String.valueOf(days));
            calculateRoomRent();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid date format. Use yyyy-MM-dd", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void calculateRoomRent() {
        try {
            int days = Integer.parseInt(stayDaysField.getText());
            double rentPerDay = Double.parseDouble(roomRentPerDayField.getText());
            double totalRent = days * rentPerDay;
            totalRoomRentField.setText(String.format("%.2f", totalRent));
        } catch (Exception e) {
            // Ignore calculation errors
        }
    }
    
    private void calculateTotal() {
        try {
            double totalRoomRent = parseDouble(totalRoomRentField.getText());
            double doctorFee = parseDouble(doctorFeeField.getText());
            double nurseFee = parseDouble(nurseFeeField.getText());
            double medicationFee = parseDouble(medicationFeeField.getText());
            double labTestFee = parseDouble(labTestFeeField.getText());
            double surgeryFee = parseDouble(surgeryFeeField.getText());
            double utilitiesFee = parseDouble(utilitiesFeeField.getText());
            double mealsFee = parseDouble(mealsFeeField.getText());
            double laundryFee = parseDouble(laundryFeeField.getText());
            double ambulanceFee = parseDouble(ambulanceFeeField.getText());
            double miscFee = parseDouble(miscFeeField.getText());
            
            double subtotal = totalRoomRent + doctorFee + nurseFee + medicationFee + 
                            labTestFee + surgeryFee + utilitiesFee + mealsFee + 
                            laundryFee + ambulanceFee + miscFee;
            
            double tax = parseDouble(taxField.getText());
            double discount = parseDouble(discountField.getText());
            
            double total = subtotal + tax - discount;
            
            subtotalField.setText(String.format("%.2f", subtotal));
            totalAmountField.setText(String.format("%.2f", total));
            
            JOptionPane.showMessageDialog(this, "Total calculated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error calculating total: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private double parseDouble(String text) {
        if (text == null || text.trim().isEmpty()) {
            return 0.0;
        }
        try {
            return Double.parseDouble(text.trim());
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
    
    private void saveBill() {
        try {
            if (patientIdField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please search for a patient first!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Bill bill = new Bill();
            bill.setBillId(BillingController.generateBillId());
            bill.setPatientId(patientIdField.getText());
            bill.setPatientName(patientNameField.getText());
            bill.setAdmissionDate(admissionDateField.getText());
            bill.setDischargeDate(dischargeDateField.getText());
            bill.setTotalStayDays(Integer.parseInt(stayDaysField.getText()));
            bill.setRoomNumber(roomNumberField.getText());
            bill.setRoomRentPerDay(parseDouble(roomRentPerDayField.getText()));
            bill.setTotalRoomRent(parseDouble(totalRoomRentField.getText()));
            
            bill.setDoctorFee(parseDouble(doctorFeeField.getText()));
            bill.setNurseFee(parseDouble(nurseFeeField.getText()));
            bill.setMedicationFee(parseDouble(medicationFeeField.getText()));
            bill.setLabTestFee(parseDouble(labTestFeeField.getText()));
            bill.setSurgeryFee(parseDouble(surgeryFeeField.getText()));
            bill.setUtilitiesFee(parseDouble(utilitiesFeeField.getText()));
            bill.setMealsFee(parseDouble(mealsFeeField.getText()));
            bill.setLaundryFee(parseDouble(laundryFeeField.getText()));
            bill.setAmbulanceFee(parseDouble(ambulanceFeeField.getText()));
            bill.setMiscellaneousFee(parseDouble(miscFeeField.getText()));
            
            bill.setSubtotal(parseDouble(subtotalField.getText()));
            bill.setTax(parseDouble(taxField.getText()));
            bill.setDiscount(parseDouble(discountField.getText()));
            bill.setTotalAmount(parseDouble(totalAmountField.getText()));
            
            bill.setStatus((String) statusCombo.getSelectedItem());
            bill.setPaymentMethod((String) paymentMethodCombo.getSelectedItem());
            
            bill.calculateTotal();
            
            if (BillingController.saveBill(bill)) {
                JOptionPane.showMessageDialog(this, "Bill saved successfully!\nBill ID: " + bill.getBillId(), 
                    "Success", JOptionPane.INFORMATION_MESSAGE);
                loadBillsTable();
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to save bill!", "Error", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error saving bill: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void updateBill() {
        try {
            if (currentBill == null) {
                JOptionPane.showMessageDialog(this, "Please select a bill to update!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            currentBill.setDischargeDate(dischargeDateField.getText());
            currentBill.setTotalStayDays(Integer.parseInt(stayDaysField.getText()));
            currentBill.setRoomRentPerDay(parseDouble(roomRentPerDayField.getText()));
            currentBill.setTotalRoomRent(parseDouble(totalRoomRentField.getText()));
            
            currentBill.setDoctorFee(parseDouble(doctorFeeField.getText()));
            currentBill.setNurseFee(parseDouble(nurseFeeField.getText()));
            currentBill.setMedicationFee(parseDouble(medicationFeeField.getText()));
            currentBill.setLabTestFee(parseDouble(labTestFeeField.getText()));
            currentBill.setSurgeryFee(parseDouble(surgeryFeeField.getText()));
            currentBill.setUtilitiesFee(parseDouble(utilitiesFeeField.getText()));
            currentBill.setMealsFee(parseDouble(mealsFeeField.getText()));
            currentBill.setLaundryFee(parseDouble(laundryFeeField.getText()));
            currentBill.setAmbulanceFee(parseDouble(ambulanceFeeField.getText()));
            currentBill.setMiscellaneousFee(parseDouble(miscFeeField.getText()));
            
            currentBill.setTax(parseDouble(taxField.getText()));
            currentBill.setDiscount(parseDouble(discountField.getText()));
            currentBill.setStatus((String) statusCombo.getSelectedItem());
            currentBill.setPaymentMethod((String) paymentMethodCombo.getSelectedItem());
            
            currentBill.calculateTotal();
            
            if (BillingController.updateBill(currentBill)) {
                JOptionPane.showMessageDialog(this, "Bill updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                loadBillsTable();
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update bill!", "Error", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error updating bill: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void loadBillDetails(String billId) {
        Bill bill = BillingController.getBillById(billId);
        if (bill == null) {
            JOptionPane.showMessageDialog(this, "Bill not found!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        currentBill = bill;
        
        patientIdField.setText(bill.getPatientId());
        patientNameField.setText(bill.getPatientName());
        admissionDateField.setText(bill.getAdmissionDate());
        dischargeDateField.setText(bill.getDischargeDate());
        stayDaysField.setText(String.valueOf(bill.getTotalStayDays()));
        roomNumberField.setText(bill.getRoomNumber());
        roomRentPerDayField.setText(String.format("%.2f", bill.getRoomRentPerDay()));
        totalRoomRentField.setText(String.format("%.2f", bill.getTotalRoomRent()));
        
        doctorFeeField.setText(String.format("%.2f", bill.getDoctorFee()));
        nurseFeeField.setText(String.format("%.2f", bill.getNurseFee()));
        medicationFeeField.setText(String.format("%.2f", bill.getMedicationFee()));
        labTestFeeField.setText(String.format("%.2f", bill.getLabTestFee()));
        surgeryFeeField.setText(String.format("%.2f", bill.getSurgeryFee()));
        utilitiesFeeField.setText(String.format("%.2f", bill.getUtilitiesFee()));
        mealsFeeField.setText(String.format("%.2f", bill.getMealsFee()));
        laundryFeeField.setText(String.format("%.2f", bill.getLaundryFee()));
        ambulanceFeeField.setText(String.format("%.2f", bill.getAmbulanceFee()));
        miscFeeField.setText(String.format("%.2f", bill.getMiscellaneousFee()));
        
        subtotalField.setText(String.format("%.2f", bill.getSubtotal()));
        taxField.setText(String.format("%.2f", bill.getTax()));
        discountField.setText(String.format("%.2f", bill.getDiscount()));
        totalAmountField.setText(String.format("%.2f", bill.getTotalAmount()));
        
        statusCombo.setSelectedItem(bill.getStatus());
        if (bill.getPaymentMethod() != null) {
            paymentMethodCombo.setSelectedItem(bill.getPaymentMethod());
        }
    }
    
    private void loadBillsTable() {
        tableModel.setRowCount(0);
        
        java.util.List<Bill> bills = BillingController.getAllBills();
        for (Bill bill : bills) {
            Object[] row = {
                bill.getBillId(),
                bill.getPatientId(),
                bill.getPatientName(),
                bill.getAdmissionDate(),
                bill.getDischargeDate(),
                bill.getTotalStayDays(),
                bill.getRoomNumber(),
                String.format("$%.2f", bill.getTotalAmount()),
                bill.getStatus()
            };
            tableModel.addRow(row);
        }
    }
    
    private void deleteSelectedBill() {
        int selectedRow = billTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Please select a bill to delete!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String billId = (String) tableModel.getValueAt(selectedRow, 0);
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete bill " + billId + "?", 
            "Confirm Delete", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (BillingController.deleteBill(billId)) {
                JOptionPane.showMessageDialog(this, "Bill deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                loadBillsTable();
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete bill!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void clearForm() {
        currentBill = null;
        
        patientIdField.setText("");
        patientNameField.setText("");
        admissionDateField.setText("");
        dischargeDateField.setText("");
        stayDaysField.setText("");
        roomNumberField.setText("");
        roomRentPerDayField.setText("");
        totalRoomRentField.setText("");
        
        doctorFeeField.setText("0.00");
        nurseFeeField.setText("0.00");
        medicationFeeField.setText("0.00");
        labTestFeeField.setText("0.00");
        surgeryFeeField.setText("0.00");
        utilitiesFeeField.setText("0.00");
        mealsFeeField.setText("0.00");
        laundryFeeField.setText("0.00");
        ambulanceFeeField.setText("0.00");
        miscFeeField.setText("0.00");
        
        subtotalField.setText("0.00");
        taxField.setText("0.00");
        discountField.setText("0.00");
        totalAmountField.setText("0.00");
        
        statusCombo.setSelectedIndex(0);
        paymentMethodCombo.setSelectedIndex(0);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            BillingGUI gui = new BillingGUI();
            gui.setVisible(true);
        });
    }
}
