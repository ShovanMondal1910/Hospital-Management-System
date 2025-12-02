package views.Admin;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import controllers.DoctorController;
import models.Doctor;

public class ViewAllDoctorsGUI extends JFrame implements ActionListener {
    
    private DoctorController doctorController;
    
    // Components
    private JTable doctorTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JButton searchButton, refreshButton, backButton, viewDetailsButton;
    private JLabel totalDoctorsLabel;
    
    // Colorful scheme
    private final Color PRIMARY_COLOR = new Color(41, 128, 185);      // Blue
    private final Color SECONDARY_COLOR = new Color(142, 68, 173);    // Purple
    private final Color SUCCESS_COLOR = new Color(46, 204, 113);      // Green
    private final Color DANGER_COLOR = new Color(231, 76, 60);        // Red
    private final Color INFO_COLOR = new Color(26, 188, 156);         // Teal
    private final Color BACKGROUND_COLOR = new Color(236, 240, 241);  // Light gray
    private final Color CARD_COLOR = Color.WHITE;
    
    public ViewAllDoctorsGUI() {
        super("View All Doctors - Hospital Management System");
        doctorController = new DoctorController();
        
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);  // Fullscreen
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.getContentPane().setBackground(BACKGROUND_COLOR);
        
        // Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Header
        mainPanel.add(createHeaderPanel(), BorderLayout.NORTH);
        
        // Center - Table
        mainPanel.add(createTablePanel(), BorderLayout.CENTER);
        
        // Bottom - Buttons
        mainPanel.add(createButtonPanel(), BorderLayout.SOUTH);
        
        this.add(mainPanel);
        this.setVisible(true);
        
        // Load all doctors
        loadAllDoctors();
    }
    
    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setBorder(new EmptyBorder(25, 30, 25, 30));
        
        // Left side - Title
        JPanel titlePanel = new JPanel(new GridLayout(2, 1, 0, 8));
        titlePanel.setBackground(PRIMARY_COLOR);
        
        JLabel titleLabel = new JLabel("⚕️ All Doctors");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(Color.WHITE);
        
        totalDoctorsLabel = new JLabel("Loading doctors...");
        totalDoctorsLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        totalDoctorsLabel.setForeground(new Color(255, 255, 255, 200));
        
        titlePanel.add(titleLabel);
        titlePanel.add(totalDoctorsLabel);
        
        // Right side - Search
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        searchPanel.setBackground(PRIMARY_COLOR);
        
        JLabel searchLabel = new JLabel("🔍 Search:");
        searchLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        searchLabel.setForeground(Color.WHITE);
        
        searchField = new JTextField(20);
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        searchField.setPreferredSize(new Dimension(250, 35));
        
        searchButton = createStyledButton("Search", SUCCESS_COLOR);
        searchButton.setPreferredSize(new Dimension(100, 35));
        
        refreshButton = createStyledButton("🔄 Refresh", INFO_COLOR);
        refreshButton.setPreferredSize(new Dimension(120, 35));
        
        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(refreshButton);
        
        headerPanel.add(titlePanel, BorderLayout.WEST);
        headerPanel.add(searchPanel, BorderLayout.EAST);
        
        return headerPanel;
    }
    
    private JPanel createTablePanel() {
        JPanel tablePanel = new JPanel(new BorderLayout(15, 15));
        tablePanel.setBackground(CARD_COLOR);
        tablePanel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(PRIMARY_COLOR, 2, true),
            new EmptyBorder(25, 25, 25, 25)
        ));
        
        // Table title
        JPanel tableTitlePanel = new JPanel(new BorderLayout());
        tableTitlePanel.setBackground(CARD_COLOR);
        
        JLabel tableTitle = new JLabel("📋 Doctor Records");
        tableTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        tableTitle.setForeground(PRIMARY_COLOR);
        
        tableTitlePanel.add(tableTitle, BorderLayout.WEST);
        tablePanel.add(tableTitlePanel, BorderLayout.NORTH);
        
        // Create table
        String[] columns = {
            "Doctor ID", "Name", "Specialization", "Gender", "Blood Group",
            "Phone", "Email", "Education", "County", "Marital Status"
        };
        
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        doctorTable = new JTable(tableModel);
        doctorTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        doctorTable.setRowHeight(35);
        doctorTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        doctorTable.setSelectionBackground(new Color(52, 152, 219, 100));
        doctorTable.setGridColor(new Color(220, 220, 220));
        doctorTable.setShowGrid(true);
        
        // Table header styling
        JTableHeader header = doctorTable.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(SECONDARY_COLOR);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(0, 45));
        
        // Column widths
        doctorTable.getColumnModel().getColumn(0).setPreferredWidth(100);  // ID
        doctorTable.getColumnModel().getColumn(1).setPreferredWidth(150);  // Name
        doctorTable.getColumnModel().getColumn(2).setPreferredWidth(150);  // Specialization
        doctorTable.getColumnModel().getColumn(3).setPreferredWidth(80);   // Gender
        doctorTable.getColumnModel().getColumn(4).setPreferredWidth(100);  // Blood
        doctorTable.getColumnModel().getColumn(5).setPreferredWidth(120);  // Phone
        doctorTable.getColumnModel().getColumn(6).setPreferredWidth(180);  // Email
        doctorTable.getColumnModel().getColumn(7).setPreferredWidth(150);  // Education
        doctorTable.getColumnModel().getColumn(8).setPreferredWidth(100);  // County
        doctorTable.getColumnModel().getColumn(9).setPreferredWidth(120);  // Marital
        
        JScrollPane scrollPane = new JScrollPane(doctorTable);
        scrollPane.setBorder(new LineBorder(new Color(189, 195, 199), 1));
        
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        
        return tablePanel;
    }
    
    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setBackground(BACKGROUND_COLOR);
        
        viewDetailsButton = createStyledButton("👁️ View Details", INFO_COLOR);
        viewDetailsButton.setPreferredSize(new Dimension(180, 45));
        
        backButton = createStyledButton("← Back to Dashboard", new Color(52, 73, 94));
        backButton.setPreferredSize(new Dimension(220, 45));
        
        buttonPanel.add(viewDetailsButton);
        buttonPanel.add(backButton);
        
        return buttonPanel;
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
        
        // Hover effect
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
    
    private void loadAllDoctors() {
        tableModel.setRowCount(0);
        List<Doctor> doctors = doctorController.getAllDoctors();
        
        for (Doctor doctor : doctors) {
            Object[] row = {
                doctor.getuserID(),
                doctor.getName(),
                doctor.getSpecialization(),
                doctor.getGender(),
                doctor.getBloodGroup(),
                doctor.getPhoneNumber(),
                doctor.getEmail(),
                doctor.getEducation(),
                doctor.getCounty(),
                doctor.getMaritalStatus()
            };
            tableModel.addRow(row);
        }
        
        updateTotalLabel(doctors.size());
    }
    
    private void searchDoctors() {
        String searchText = searchField.getText().trim();
        
        if (searchText.isEmpty()) {
            loadAllDoctors();
            return;
        }
        
        tableModel.setRowCount(0);
        List<Doctor> doctors = doctorController.searchDoctorsByName(searchText);
        
        for (Doctor doctor : doctors) {
            Object[] row = {
                doctor.getuserID(),
                doctor.getName(),
                doctor.getSpecialization(),
                doctor.getGender(),
                doctor.getBloodGroup(),
                doctor.getPhoneNumber(),
                doctor.getEmail(),
                doctor.getEducation(),
                doctor.getCounty(),
                doctor.getMaritalStatus()
            };
            tableModel.addRow(row);
        }
        
        updateTotalLabel(doctors.size());
        
        if (doctors.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "❌ No doctors found matching: " + searchText,
                "Search Results",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void updateTotalLabel(int count) {
        totalDoctorsLabel.setText(String.format("Total: %d doctor(s) | Click on a row to view details", count));
    }
    
    private void viewSelectedDoctorDetails() {
        int selectedRow = doctorTable.getSelectedRow();
        
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                "⚠️ Please select a doctor from the table first!",
                "No Selection",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String doctorID = (String) tableModel.getValueAt(selectedRow, 0);
        Doctor doctor = doctorController.searchDoctor(doctorID);
        
        if (doctor != null) {
            showDoctorDetailsDialog(doctor);
        } else {
            JOptionPane.showMessageDialog(this,
                "❌ Error loading doctor details!",
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void showDoctorDetailsDialog(Doctor doctor) {
        JDialog detailsDialog = new JDialog(this, "Doctor Details - " + doctor.getName(), true);
        detailsDialog.setSize(700, 600);
        detailsDialog.setLocationRelativeTo(this);
        
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(SECONDARY_COLOR);
        headerPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JLabel headerLabel = new JLabel("⚕️ " + doctor.getName());
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.add(headerLabel);
        
        // Details Panel
        JPanel detailsPanel = new JPanel(new GridLayout(0, 2, 15, 12));
        detailsPanel.setBackground(CARD_COLOR);
        detailsPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        addDetailRow(detailsPanel, "Doctor ID:", doctor.getuserID());
        addDetailRow(detailsPanel, "Name:", doctor.getName());
        addDetailRow(detailsPanel, "Specialization:", doctor.getSpecialization());
        addDetailRow(detailsPanel, "Education:", doctor.getEducation());
        addDetailRow(detailsPanel, "Date of Birth:", doctor.getDateOfBirth());
        addDetailRow(detailsPanel, "Gender:", doctor.getGender());
        addDetailRow(detailsPanel, "Blood Group:", doctor.getBloodGroup());
        addDetailRow(detailsPanel, "NID:", doctor.getNID());
        addDetailRow(detailsPanel, "Phone Number:", doctor.getPhoneNumber());
        addDetailRow(detailsPanel, "Email:", doctor.getEmail());
        addDetailRow(detailsPanel, "Address:", doctor.getAddress());
        addDetailRow(detailsPanel, "County:", doctor.getCounty());
        addDetailRow(detailsPanel, "Marital Status:", doctor.getMaritalStatus());
        addDetailRow(detailsPanel, "Religion:", doctor.getReligion());
        addDetailRow(detailsPanel, "Father's Name:", doctor.getFatherName());
        addDetailRow(detailsPanel, "Father's NID:", doctor.getFatherNID());
        addDetailRow(detailsPanel, "Mother's Name:", doctor.getMotherName());
        addDetailRow(detailsPanel, "Mother's NID:", doctor.getMotherNID());
        addDetailRow(detailsPanel, "Join As:", doctor.getJoinAs());
        
        JScrollPane scrollPane = new JScrollPane(detailsPanel);
        scrollPane.setBorder(new LineBorder(SECONDARY_COLOR, 2));
        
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
        labelComponent.setForeground(SECONDARY_COLOR);
        
        JLabel valueComponent = new JLabel(value != null ? value : "N/A");
        valueComponent.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        valueComponent.setForeground(new Color(44, 62, 80));
        
        panel.add(labelComponent);
        panel.add(valueComponent);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == searchButton) {
            searchDoctors();
        } else if (e.getSource() == refreshButton) {
            searchField.setText("");
            loadAllDoctors();
            JOptionPane.showMessageDialog(this,
                "✅ Doctor list refreshed!",
                "Refreshed",
                JOptionPane.INFORMATION_MESSAGE);
        } else if (e.getSource() == viewDetailsButton) {
            viewSelectedDoctorDetails();
        } else if (e.getSource() == backButton) {
            dispose();
            new AdminGUI();
        }
    }
    
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> new ViewAllDoctorsGUI());
    }
}
