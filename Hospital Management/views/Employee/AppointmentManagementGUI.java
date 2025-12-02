package views.Employee;

import controllers.AppointmentController;
import controllers.DoctorController;
import models.Appointment;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class AppointmentManagementGUI extends JFrame implements ActionListener {
    
    private AppointmentController appointmentController;
    private DoctorController doctorController;
    
    // UI Components
    private JTextField nameField, phoneField, emailField, diseaseField, searchField;
    private JComboBox<String> dateCombo, timeCombo, doctorCombo;
    private JTextArea notesArea;
    private JButton bookBtn, updateBtn, deleteBtn, searchBtn, viewBtn, backBtn, clearBtn;
    private JTable appointmentTable;
    private DefaultTableModel tableModel;
    private JLabel formTitleLabel;
    private String selectedAppointmentId = null;
    
    // Colors
    private final Color PRIMARY_COLOR = new Color(52, 152, 219);
    private final Color SUCCESS_COLOR = new Color(46, 204, 113);
    private final Color DANGER_COLOR = new Color(231, 76, 60);
    private final Color BACKGROUND_COLOR = new Color(236, 240, 241);
    private final Color CARD_COLOR = Color.WHITE;
    
    public AppointmentManagementGUI() {
        super("Appointment Management - Normal Patients");
        
        appointmentController = new AppointmentController();
        doctorController = new DoctorController();
        
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.getContentPane().setBackground(BACKGROUND_COLOR);
        
        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Header
        mainPanel.add(createHeaderPanel(), BorderLayout.NORTH);
        
        // Content - Split into booking form and appointments list
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setDividerLocation(500);
        splitPane.setBackground(BACKGROUND_COLOR);
        
        splitPane.setLeftComponent(createBookingPanel());
        splitPane.setRightComponent(createAppointmentsPanel());
        
        mainPanel.add(splitPane, BorderLayout.CENTER);
        
        // Footer
        mainPanel.add(createFooterPanel(), BorderLayout.SOUTH);
        
        this.add(mainPanel);
        
        // Initially disable update and delete buttons
        updateBtn.setEnabled(false);
        deleteBtn.setEnabled(false);
        
        this.setVisible(true);
        
        loadAppointments();
    }
    
    private JPanel createHeaderPanel() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(PRIMARY_COLOR);
        header.setBorder(new EmptyBorder(20, 25, 20, 25));
        
        JLabel titleLabel = new JLabel("📅 Appointment Booking");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        
        JLabel subtitleLabel = new JLabel("Book appointments for normal patients");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(255, 255, 255, 200));
        
        JPanel textPanel = new JPanel(new GridLayout(2, 1, 0, 5));
        textPanel.setBackground(PRIMARY_COLOR);
        textPanel.add(titleLabel);
        textPanel.add(subtitleLabel);
        
        header.add(textPanel, BorderLayout.WEST);
        
        return header;
    }
    
    private JPanel createBookingPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(CARD_COLOR);
        panel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(PRIMARY_COLOR, 2, true),
            new EmptyBorder(20, 20, 20, 20)
        ));
        
        formTitleLabel = new JLabel("Book New Appointment");
        formTitleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        formTitleLabel.setForeground(PRIMARY_COLOR);
        panel.add(formTitleLabel, BorderLayout.NORTH);
        
        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(CARD_COLOR);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // Name
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(createLabel("Patient Name:"), gbc);
        gbc.gridx = 1;
        nameField = createTextField();
        formPanel.add(nameField, gbc);
        
        // Phone
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(createLabel("Phone Number:"), gbc);
        gbc.gridx = 1;
        phoneField = createTextField();
        formPanel.add(phoneField, gbc);
        
        // Email
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(createLabel("Email:"), gbc);
        gbc.gridx = 1;
        emailField = createTextField();
        formPanel.add(emailField, gbc);
        
        // Date
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(createLabel("Appointment Date:"), gbc);
        gbc.gridx = 1;
        String[] dates = generateDates();
        dateCombo = new JComboBox<>(dates);
        dateCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        formPanel.add(dateCombo, gbc);
        
        // Time
        gbc.gridx = 0; gbc.gridy = 4;
        formPanel.add(createLabel("Available Time:"), gbc);
        gbc.gridx = 1;
        String[] times = {"09:00 AM", "10:00 AM", "11:00 AM", "12:00 PM", 
                         "02:00 PM", "03:00 PM", "04:00 PM", "05:00 PM"};
        timeCombo = new JComboBox<>(times);
        timeCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        formPanel.add(timeCombo, gbc);
        
        // Disease
        gbc.gridx = 0; gbc.gridy = 5;
        formPanel.add(createLabel("Disease:"), gbc);
        gbc.gridx = 1;
        diseaseField = createTextField();
        formPanel.add(diseaseField, gbc);
        
        // Assigned Doctor
        gbc.gridx = 0; gbc.gridy = 6;
        formPanel.add(createLabel("Assigned Doctor:"), gbc);
        gbc.gridx = 1;
        doctorCombo = new JComboBox<>();
        doctorCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        loadDoctors();
        formPanel.add(doctorCombo, gbc);
        
        // Notes (bigger)
        gbc.gridx = 0; gbc.gridy = 7;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        formPanel.add(createLabel("Notes:"), gbc);
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.CENTER;
        notesArea = new JTextArea(6, 20);
        notesArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        notesArea.setLineWrap(true);
        notesArea.setWrapStyleWord(true);
        notesArea.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(189, 195, 199), 1),
            new EmptyBorder(5, 10, 5, 10)
        ));
        JScrollPane notesScroll = new JScrollPane(notesArea);
        notesScroll.setPreferredSize(new Dimension(300, 140));
        formPanel.add(notesScroll, gbc);
        
        panel.add(formPanel, BorderLayout.CENTER);
        
        // Buttons
        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        buttonPanel.setBackground(CARD_COLOR);
        
        bookBtn = createButton("Book Appointment", SUCCESS_COLOR);
        updateBtn = createButton("Update Appointment", new Color(52, 152, 219));
        deleteBtn = createButton("Delete Appointment", DANGER_COLOR);
        clearBtn = createButton("Clear Form", new Color(149, 165, 166));
        
        buttonPanel.add(bookBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(clearBtn);
        
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createAppointmentsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(CARD_COLOR);
        panel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(PRIMARY_COLOR, 2, true),
            new EmptyBorder(20, 20, 20, 20)
        ));
        
        // Top panel with title and search
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setBackground(CARD_COLOR);
        
        JLabel titleLabel = new JLabel("Scheduled Appointments");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(PRIMARY_COLOR);
        topPanel.add(titleLabel, BorderLayout.WEST);
        
        // Search panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        searchPanel.setBackground(CARD_COLOR);
        
        searchField = new JTextField(20);
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        searchField.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(189, 195, 199), 1),
            new EmptyBorder(5, 10, 5, 10)
        ));
        
        searchBtn = createButton("🔍 Search", new Color(52, 152, 219));
        searchBtn.setPreferredSize(new Dimension(120, 35));
        
        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);
        
        topPanel.add(searchPanel, BorderLayout.EAST);
        panel.add(topPanel, BorderLayout.NORTH);
        
        // Table
        String[] columns = {"ID", "Name", "Phone", "Disease", "Doctor", "Date", "Time", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        appointmentTable = new JTable(tableModel);
        appointmentTable.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        appointmentTable.setRowHeight(30);
        appointmentTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 11));
        appointmentTable.getTableHeader().setBackground(PRIMARY_COLOR);
        appointmentTable.getTableHeader().setForeground(Color.WHITE);
        
        // Add row selection listener - single click to enable buttons, double click to load
        appointmentTable.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int selectedRow = appointmentTable.getSelectedRow();
                if (selectedRow != -1) {
                    // Enable update and delete buttons when a row is selected
                    updateBtn.setEnabled(true);
                    deleteBtn.setEnabled(true);
                    
                    // Double click to load appointment into form
                    if (e.getClickCount() == 2) {
                        loadSelectedAppointment();
                    }
                }
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(appointmentTable);
        scrollPane.setBorder(new LineBorder(new Color(189, 195, 199), 1));
        panel.add(scrollPane, BorderLayout.CENTER);
        
        // Refresh button
        viewBtn = createButton("Refresh List", PRIMARY_COLOR);
        panel.add(viewBtn, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createFooterPanel() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        footer.setBackground(BACKGROUND_COLOR);
        
        backBtn = createButton("← Back to Dashboard", DANGER_COLOR);
        footer.add(backBtn);
        
        return footer;
    }
    
    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        label.setForeground(new Color(52, 73, 94));
        return label;
    }
    
    private JTextField createTextField() {
        JTextField field = new JTextField(20);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(189, 195, 199), 1),
            new EmptyBorder(5, 10, 5, 10)
        ));
        return field;
    }
    
    private JButton createButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(180, 40));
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
    
    private String[] generateDates() {
        String[] dates = new String[14];
        java.time.LocalDate today = java.time.LocalDate.now();
        
        for (int i = 0; i < 14; i++) {
            java.time.LocalDate date = today.plusDays(i);
            dates[i] = date.toString();
        }
        
        return dates;
    }
    
    private void loadDoctors() {
        doctorCombo.removeAllItems();
        doctorCombo.addItem("-- Select Doctor --");
        
        List<models.Doctor> doctors = doctorController.getAllDoctors();
        for (models.Doctor doctor : doctors) {
            doctorCombo.addItem(doctor.getName() + " (" + doctor.getSpecialization() + ")");
        }
    }
    
    private void loadAppointments() {
        tableModel.setRowCount(0);
        List<Appointment> appointments = appointmentController.getAllAppointments();
        
        for (Appointment apt : appointments) {
            tableModel.addRow(new Object[]{
                apt.getAppointmentId(),
                apt.getPatientName(),
                apt.getPhoneNumber(),
                apt.getDisease() != null ? apt.getDisease() : "",
                apt.getDoctorName(),
                apt.getAppointmentDate(),
                apt.getAppointmentTime(),
                apt.getStatus()
            });
        }
    }
    
    private void loadSelectedAppointment() {
        int selectedRow = appointmentTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                "Please select an appointment from the table!",
                "No Selection",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String appointmentId = (String) tableModel.getValueAt(selectedRow, 0);
        Appointment apt = appointmentController.getAppointmentById(appointmentId);
        
        if (apt != null) {
            selectedAppointmentId = apt.getAppointmentId();
            nameField.setText(apt.getPatientName());
            phoneField.setText(apt.getPhoneNumber());
            emailField.setText(apt.getEmail());
            diseaseField.setText(apt.getDisease() != null ? apt.getDisease() : "");
            
            // Set date
            for (int i = 0; i < dateCombo.getItemCount(); i++) {
                if (dateCombo.getItemAt(i).equals(apt.getAppointmentDate())) {
                    dateCombo.setSelectedIndex(i);
                    break;
                }
            }
            
            // Set time
            for (int i = 0; i < timeCombo.getItemCount(); i++) {
                if (timeCombo.getItemAt(i).equals(apt.getAppointmentTime())) {
                    timeCombo.setSelectedIndex(i);
                    break;
                }
            }
            
            // Set doctor
            for (int i = 0; i < doctorCombo.getItemCount(); i++) {
                if (doctorCombo.getItemAt(i).contains(apt.getDoctorName())) {
                    doctorCombo.setSelectedIndex(i);
                    break;
                }
            }
            
            notesArea.setText(apt.getNotes() != null ? apt.getNotes() : "");
            
            // Update form title and button states
            formTitleLabel.setText("Edit Appointment - " + apt.getAppointmentId());
            formTitleLabel.setForeground(new Color(52, 152, 219));
            bookBtn.setEnabled(false);
            updateBtn.setEnabled(true);
            deleteBtn.setEnabled(true);
        }
    }
    
    private void bookAppointment() {
        String name = nameField.getText().trim();
        String phone = phoneField.getText().trim();
        String email = emailField.getText().trim();
        String disease = diseaseField.getText().trim();
        String date = (String) dateCombo.getSelectedItem();
        String time = (String) timeCombo.getSelectedItem();
        String doctor = (String) doctorCombo.getSelectedItem();
        String notes = notesArea.getText().trim();
        
        // Validation
        if (name.isEmpty() || phone.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Please fill in Name, Phone, and Email!",
                "Validation Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (doctor == null || doctor.equals("-- Select Doctor --")) {
            JOptionPane.showMessageDialog(this,
                "Please select a doctor!",
                "Validation Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Generate appointment ID
        String appointmentId = appointmentController.generateAppointmentID();
        
        // Create appointment
        Appointment appointment = new Appointment(appointmentId, name, phone, email, 
                                                  disease, doctor, date, time, notes);
        
        // Save appointment
        if (appointmentController.addAppointment(appointment)) {
            JOptionPane.showMessageDialog(this,
                "✅ Appointment booked successfully!\n\n" +
                "Appointment ID: " + appointmentId + "\n" +
                "Patient: " + name + "\n" +
                "Disease: " + disease + "\n" +
                "Doctor: " + doctor + "\n" +
                "Date: " + date + "\n" +
                "Time: " + time,
                "Success",
                JOptionPane.INFORMATION_MESSAGE);
            
            clearForm();
            loadAppointments();
        } else {
            JOptionPane.showMessageDialog(this,
                "Failed to book appointment. Please try again.",
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void updateAppointment() {
        // If no appointment is loaded in form, load it first
        if (selectedAppointmentId == null) {
            int selectedRow = appointmentTable.getSelectedRow();
            if (selectedRow != -1) {
                loadSelectedAppointment();
            } else {
                JOptionPane.showMessageDialog(this,
                    "Please select an appointment to update!",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
        }
        
        if (selectedAppointmentId == null) {
            return;
        }
        
        String name = nameField.getText().trim();
        String phone = phoneField.getText().trim();
        String email = emailField.getText().trim();
        String disease = diseaseField.getText().trim();
        String date = (String) dateCombo.getSelectedItem();
        String time = (String) timeCombo.getSelectedItem();
        String doctor = (String) doctorCombo.getSelectedItem();
        String notes = notesArea.getText().trim();
        
        // Validation
        if (name.isEmpty() || phone.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Please fill in Name, Phone, and Email!",
                "Validation Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (doctor == null || doctor.equals("-- Select Doctor --")) {
            JOptionPane.showMessageDialog(this,
                "Please select a doctor!",
                "Validation Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to update this appointment?",
            "Confirm Update",
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            Appointment appointment = appointmentController.getAppointmentById(selectedAppointmentId);
            if (appointment != null) {
                appointment.setPatientName(name);
                appointment.setPhoneNumber(phone);
                appointment.setEmail(email);
                appointment.setDisease(disease);
                appointment.setDoctorName(doctor);
                appointment.setAppointmentDate(date);
                appointment.setAppointmentTime(time);
                appointment.setNotes(notes);
                appointment.setUpdatedAt(java.time.LocalDateTime.now());
                
                if (appointmentController.updateAppointment(appointment)) {
                    JOptionPane.showMessageDialog(this,
                        "✅ Appointment updated successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
                    
                    clearForm();
                    loadAppointments();
                } else {
                    JOptionPane.showMessageDialog(this,
                        "Failed to update appointment. Please try again.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }
    
    private void deleteAppointment() {
        // Get appointment ID from selected row if not already loaded
        String appointmentIdToDelete = selectedAppointmentId;
        
        if (appointmentIdToDelete == null) {
            int selectedRow = appointmentTable.getSelectedRow();
            if (selectedRow != -1) {
                appointmentIdToDelete = (String) tableModel.getValueAt(selectedRow, 0);
            }
        }
        
        if (appointmentIdToDelete == null) {
            JOptionPane.showMessageDialog(this,
                "Please select an appointment to delete!",
                "No Selection",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Get appointment details for confirmation message
        Appointment apt = appointmentController.getAppointmentById(appointmentIdToDelete);
        String confirmMessage = "Are you sure you want to delete this appointment?\n\n";
        if (apt != null) {
            confirmMessage += "Patient: " + apt.getPatientName() + "\n";
            confirmMessage += "Date: " + apt.getAppointmentDate() + " " + apt.getAppointmentTime() + "\n\n";
        }
        confirmMessage += "This action cannot be undone!";
        
        int confirm = JOptionPane.showConfirmDialog(this,
            confirmMessage,
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (appointmentController.deleteAppointment(appointmentIdToDelete)) {
                JOptionPane.showMessageDialog(this,
                    "✅ Appointment deleted successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
                
                clearForm();
                loadAppointments();
            } else {
                JOptionPane.showMessageDialog(this,
                    "Failed to delete appointment. Please try again.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void searchAppointments() {
        String searchText = searchField.getText().trim();
        
        if (searchText.isEmpty()) {
            loadAppointments();
            return;
        }
        
        tableModel.setRowCount(0);
        List<Appointment> appointments = appointmentController.searchAppointments(searchText);
        
        for (Appointment apt : appointments) {
            tableModel.addRow(new Object[]{
                apt.getAppointmentId(),
                apt.getPatientName(),
                apt.getPhoneNumber(),
                apt.getDisease() != null ? apt.getDisease() : "",
                apt.getDoctorName(),
                apt.getAppointmentDate(),
                apt.getAppointmentTime(),
                apt.getStatus()
            });
        }
        
        if (appointments.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "No appointments found matching: " + searchText,
                "Search Results",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void clearForm() {
        selectedAppointmentId = null;
        nameField.setText("");
        phoneField.setText("");
        emailField.setText("");
        diseaseField.setText("");
        dateCombo.setSelectedIndex(0);
        timeCombo.setSelectedIndex(0);
        doctorCombo.setSelectedIndex(0);
        notesArea.setText("");
        
        // Reset form title and button states
        formTitleLabel.setText("Book New Appointment");
        formTitleLabel.setForeground(PRIMARY_COLOR);
        bookBtn.setEnabled(true);
        updateBtn.setEnabled(false);
        deleteBtn.setEnabled(false);
        
        // Clear table selection
        appointmentTable.clearSelection();
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == bookBtn) {
            bookAppointment();
        } else if (e.getSource() == updateBtn) {
            updateAppointment();
        } else if (e.getSource() == deleteBtn) {
            deleteAppointment();
        } else if (e.getSource() == searchBtn) {
            searchAppointments();
        } else if (e.getSource() == clearBtn) {
            clearForm();
        } else if (e.getSource() == viewBtn) {
            loadAppointments();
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
        
        SwingUtilities.invokeLater(() -> new AppointmentManagementGUI());
    }
}
