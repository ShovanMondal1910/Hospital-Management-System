package views.Employee;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import controllers.PatientController;
import controllers.RoomController;
import models.Patient;

public class DeletePatientGUI extends JFrame implements ActionListener {
    
    private PatientController patientController;
    private RoomController roomController;
    
    // Search components
    private JTextField searchField;
    private JButton searchBtn, refreshBtn;
    private JTable patientTable;
    private DefaultTableModel tableModel;
    
    // Buttons
    private JButton deleteBtn, viewDetailsBtn, cancelBtn;
    
    // Modern color scheme
    //private final Color PRIMARY_COLOR = new Color(26, 188, 156);
    private final Color SECONDARY_COLOR = new Color(52, 152, 219);
    private final Color SUCCESS_COLOR = new Color(46, 204, 113);
    private final Color DANGER_COLOR = new Color(231, 76, 60);
    private final Color INFO_COLOR = new Color(155, 89, 182);
    private final Color BACKGROUND_COLOR = new Color(236, 240, 241);
    private final Color CARD_COLOR = Color.WHITE;

    public DeletePatientGUI() {
        super("Delete Patient - Hospital Management System");
        patientController = new PatientController();
        roomController = new RoomController();
        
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
        
        // Center - Patient list
        mainPanel.add(createPatientListPanel(), BorderLayout.CENTER);
        
        // Button Panel
        mainPanel.add(createButtonPanel(), BorderLayout.SOUTH);
        
        this.add(mainPanel);
        this.setVisible(true);
        
        // Load all patients
        loadAllPatients();
    }
    
    private JPanel createHeaderPanel() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(DANGER_COLOR);
        header.setBorder(new EmptyBorder(25, 30, 25, 30));
        
        JLabel titleLabel = new JLabel("🗑️ Delete Patient Record");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(Color.WHITE);
        
        JLabel subtitleLabel = new JLabel("⚠️ Warning: This action cannot be undone. Select a patient to delete.");
        subtitleLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        subtitleLabel.setForeground(new Color(255, 255, 255, 220));
        
        JPanel textPanel = new JPanel(new GridLayout(2, 1, 0, 8));
        textPanel.setBackground(DANGER_COLOR);
        textPanel.add(titleLabel);
        textPanel.add(subtitleLabel);
        
        header.add(textPanel, BorderLayout.WEST);
        
        return header;
    }
    
    private JPanel createPatientListPanel() {
        JPanel listPanel = new JPanel(new BorderLayout(15, 15));
        listPanel.setBackground(CARD_COLOR);
        listPanel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(DANGER_COLOR, 2, true),
            new EmptyBorder(25, 25, 25, 25)
        ));
        
        // Search panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        searchPanel.setBackground(CARD_COLOR);
        
        JLabel searchLabel = new JLabel("🔍 Search Patient:");
        searchLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        
        searchField = new JTextField(25);
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        searchField.setPreferredSize(new Dimension(0, 35));
        
        searchBtn = createSmallButton("Search", SUCCESS_COLOR);
        refreshBtn = createSmallButton("🔄 Refresh", SECONDARY_COLOR);
        
        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);
        searchPanel.add(refreshBtn);
        
        // Table
        String[] columns = {
            "Patient ID", "Name", "Gender", "Blood Group", "Phone", 
            "Email", "County", "Admission Date"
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
        patientTable.setSelectionBackground(new Color(231, 76, 60, 100));
        patientTable.setGridColor(new Color(220, 220, 220));
        patientTable.setShowGrid(true);
        
        patientTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        patientTable.getTableHeader().setBackground(DANGER_COLOR);
        patientTable.getTableHeader().setForeground(Color.WHITE);
        patientTable.getTableHeader().setPreferredSize(new Dimension(0, 40));
        
        JScrollPane scrollPane = new JScrollPane(patientTable);
        scrollPane.setBorder(new LineBorder(new Color(189, 195, 199), 1));
        
        JPanel contentPanel = new JPanel(new BorderLayout(10, 10));
        contentPanel.setBackground(CARD_COLOR);
        contentPanel.add(searchPanel, BorderLayout.NORTH);
        contentPanel.add(scrollPane, BorderLayout.CENTER);
        
        listPanel.add(contentPanel, BorderLayout.CENTER);
        
        return listPanel;
    }
    
    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setBackground(BACKGROUND_COLOR);
        
        viewDetailsBtn = createButton("👁️ View Details", INFO_COLOR);
        deleteBtn = createButton("🗑️ Delete Patient", DANGER_COLOR);
        cancelBtn = createButton("← Back", new Color(52, 73, 94));
        
        buttonPanel.add(viewDetailsBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(cancelBtn);
        
        return buttonPanel;
    }
    
    private JButton createSmallButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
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
                patient.getGender(),
                patient.getBloodGroup(),
                patient.getPhoneNumber(),
                patient.getEmail(),
                patient.getCounty(),
                patient.getAdmissionDate()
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
                patient.getGender(),
                patient.getBloodGroup(),
                patient.getPhoneNumber(),
                patient.getEmail(),
                patient.getCounty(),
                patient.getAdmissionDate()
            };
            tableModel.addRow(row);
        }
        
        if (patients.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "❌ No patients found matching: " + searchText,
                "Search Results",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void viewPatientDetails() {
        int selectedRow = patientTable.getSelectedRow();
        
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                "⚠️ Please select a patient from the table!",
                "No Selection",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String patientID = (String) tableModel.getValueAt(selectedRow, 0);
        Patient patient = patientController.searchPatient(patientID);
        
        if (patient != null) {
            showPatientDetailsDialog(patient);
        }
    }
    
    private void showPatientDetailsDialog(Patient patient) {
        JDialog detailsDialog = new JDialog(this, "Patient Details", true);
        detailsDialog.setSize(700, 600);
        detailsDialog.setLocationRelativeTo(this);
        
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(DANGER_COLOR);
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
        addDetailRow(detailsPanel, "Phone:", patient.getPhoneNumber());
        addDetailRow(detailsPanel, "Email:", patient.getEmail());
        addDetailRow(detailsPanel, "County:", patient.getCounty());
        addDetailRow(detailsPanel, "Emergency Contact:", patient.getEmergencyContactName());
        addDetailRow(detailsPanel, "Emergency Phone:", patient.getEmergencyContactPhone());
        addDetailRow(detailsPanel, "Admission Date:", patient.getAdmissionDate());
        addDetailRow(detailsPanel, "Room/Ward:", patient.getRoomWardNumber());
        
        JScrollPane scrollPane = new JScrollPane(detailsPanel);
        scrollPane.setBorder(new LineBorder(DANGER_COLOR, 2));
        
        // Close button
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(BACKGROUND_COLOR);
        JButton closeButton = createButton("Close", new Color(52, 73, 94));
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
        labelComponent.setForeground(DANGER_COLOR);
        
        JLabel valueComponent = new JLabel(value != null && !value.isEmpty() ? value : "N/A");
        valueComponent.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        valueComponent.setForeground(new Color(44, 62, 80));
        
        panel.add(labelComponent);
        panel.add(valueComponent);
    }
    
    private void deletePatient() {
        int selectedRow = patientTable.getSelectedRow();
        
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                "⚠️ Please select a patient to delete!",
                "No Selection",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String patientID = (String) tableModel.getValueAt(selectedRow, 0);
        String patientName = (String) tableModel.getValueAt(selectedRow, 1);
        
        // Confirmation dialog
        int confirm = JOptionPane.showConfirmDialog(this,
            "⚠️ Are you sure you want to delete this patient?\n\n" +
            "Patient ID: " + patientID + "\n" +
            "Name: " + patientName + "\n\n" +
            "This action CANNOT be undone!",
            "Confirm Deletion",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            // Double confirmation
            int doubleConfirm = JOptionPane.showConfirmDialog(this,
                "🚨 FINAL CONFIRMATION\n\n" +
                "Are you ABSOLUTELY SURE you want to delete patient " + patientName + "?",
                "Final Confirmation",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.ERROR_MESSAGE);
            
            if (doubleConfirm == JOptionPane.YES_OPTION) {
                // Get patient details before deletion to deallocate room
                Patient patient = patientController.searchPatient(patientID);
                String roomNumber = null;
                
                if (patient != null && patient.getRoomWardNumber() != null && !patient.getRoomWardNumber().isEmpty()) {
                    String roomText = patient.getRoomWardNumber();
                    // Extract room number
                    if (roomText.contains("(")) {
                        roomNumber = roomText.substring(0, roomText.indexOf("(")).trim();
                    } else {
                        roomNumber = roomText;
                    }
                    
                    // Deallocate room
                    roomController.deallocateRoomFromPatient(roomNumber, patientID);
                }
                
                boolean success = patientController.deletePatient(patientID);
                
                if (success) {
                    String message = "✅ Patient deleted successfully!\n\nPatient ID: " + patientID;
                    if (roomNumber != null) {
                        message += "\n🏥 Room " + roomNumber + " has been freed";
                    }
                    
                    JOptionPane.showMessageDialog(this,
                        message,
                        "Deleted",
                        JOptionPane.INFORMATION_MESSAGE);
                    loadAllPatients();
                } else {
                    JOptionPane.showMessageDialog(this,
                        "❌ Failed to delete patient!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == searchBtn) {
            searchPatients();
        } else if (e.getSource() == refreshBtn) {
            searchField.setText("");
            loadAllPatients();
        } else if (e.getSource() == viewDetailsBtn) {
            viewPatientDetails();
        } else if (e.getSource() == deleteBtn) {
            deletePatient();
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
        
        SwingUtilities.invokeLater(() -> new DeletePatientGUI());
    }
}
