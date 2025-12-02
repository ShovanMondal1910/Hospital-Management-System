package views.Employee;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class EmployeeGUI extends JFrame implements ActionListener {
    
    private JButton patientManagementBtn, appointmentBtn, inpatientOutpatientBtn;
    private JButton labManagementBtn, pharmacyBtn, roomAvailabilityBtn, settingsBtn, logoutBtn;
    private String loggedInUserId = "E-10000"; // Default, should be passed from login
    
    // Modern color scheme
    private final Color PRIMARY_COLOR = new Color(26, 188, 156);      // Teal
    private final Color SECONDARY_COLOR = new Color(52, 152, 219);    // Blue
    private final Color SUCCESS_COLOR = new Color(46, 204, 113);      // Green
    private final Color WARNING_COLOR = new Color(241, 196, 15);      // Yellow
    private final Color DANGER_COLOR = new Color(231, 76, 60);        // Red
    private final Color INFO_COLOR = new Color(155, 89, 182);         // Purple
    private final Color BACKGROUND_COLOR = new Color(236, 240, 241);  // Light gray
    private final Color CARD_COLOR = Color.WHITE;

    public EmployeeGUI() {
        this("E-10000"); // Default user ID
    }
    
    public EmployeeGUI(String userId) {
        super("Hospital Management System - Employee Dashboard");
        this.loggedInUserId = userId;
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.getContentPane().setBackground(BACKGROUND_COLOR);
        
        // Main container with padding
        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Header
        JPanel headerPanel = createHeaderPanel();
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Content area with cards
        JPanel contentPanel = new JPanel(new GridLayout(2, 3, 20, 20));
        contentPanel.setBackground(BACKGROUND_COLOR);
        
        contentPanel.add(createPatientCard());
        contentPanel.add(createAppointmentCard());
        contentPanel.add(createInpatientCard());
        contentPanel.add(createLabCard());
        contentPanel.add(createPharmacyCard());
        contentPanel.add(createRoomAvailabilityCard());
        
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        
        // Footer with logout
        JPanel footerPanel = createFooterPanel();
        mainPanel.add(footerPanel, BorderLayout.SOUTH);
        
        this.add(mainPanel);
        this.setVisible(true);
    }
    
    private JPanel createHeaderPanel() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(PRIMARY_COLOR);
        header.setBorder(new EmptyBorder(25, 30, 25, 30));
        
        JLabel titleLabel = new JLabel("👨‍💼 Employee Dashboard");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(Color.WHITE);
        
        JLabel subtitleLabel = new JLabel("Manage patients, appointments, and hospital operations");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        subtitleLabel.setForeground(new Color(255, 255, 255, 200));
        
        JPanel textPanel = new JPanel(new GridLayout(2, 1, 0, 8));
        textPanel.setBackground(PRIMARY_COLOR);
        textPanel.add(titleLabel);
        textPanel.add(subtitleLabel);
        
        header.add(textPanel, BorderLayout.WEST);
        
        return header;
    }
    
    private JPanel createPatientCard() {
        JPanel card = createCard("Patient Management", "👥", PRIMARY_COLOR);
        
        patientManagementBtn = createCardButton("Manage Patients", PRIMARY_COLOR);
        
        JPanel buttonPanel = new JPanel(new GridLayout(1, 1, 10, 10));
        buttonPanel.setBackground(CARD_COLOR);
        buttonPanel.add(patientManagementBtn);
        
        card.add(buttonPanel, BorderLayout.CENTER);
        
        JLabel descLabel = new JLabel("<html><center>Add, search, update<br>patient records</center></html>");
        descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        descLabel.setForeground(new Color(127, 140, 141));
        descLabel.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(descLabel, BorderLayout.SOUTH);
        
        return card;
    }
    
    private JPanel createAppointmentCard() {
        JPanel card = createCard("Appointments", "📅", SECONDARY_COLOR);
        
        appointmentBtn = createCardButton("Manage Appointments", SECONDARY_COLOR);
        
        JPanel buttonPanel = new JPanel(new GridLayout(1, 1, 10, 10));
        buttonPanel.setBackground(CARD_COLOR);
        buttonPanel.add(appointmentBtn);
        
        card.add(buttonPanel, BorderLayout.CENTER);
        
        JLabel descLabel = new JLabel("<html><center>Schedule and manage<br>patient appointments</center></html>");
        descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        descLabel.setForeground(new Color(127, 140, 141));
        descLabel.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(descLabel, BorderLayout.SOUTH);
        
        return card;
    }
    
    private JPanel createInpatientCard() {
        JPanel card = createCard("Discharge", "🏥", SUCCESS_COLOR);
        
        inpatientOutpatientBtn = createCardButton("Discharge Patients", SUCCESS_COLOR);
        
        JPanel buttonPanel = new JPanel(new GridLayout(1, 1, 10, 10));
        buttonPanel.setBackground(CARD_COLOR);
        buttonPanel.add(inpatientOutpatientBtn);
        
        card.add(buttonPanel, BorderLayout.CENTER);
        
        JLabel descLabel = new JLabel("<html><center>Discharge hospitalized<br>patients with doctor approval</center></html>");
        descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        descLabel.setForeground(new Color(127, 140, 141));
        descLabel.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(descLabel, BorderLayout.SOUTH);
        
        return card;
    }
    
    private JPanel createLabCard() {
        JPanel card = createCard("Laboratory", "🔬", WARNING_COLOR);
        
        labManagementBtn = createCardButton("Lab Management", WARNING_COLOR);
        
        JPanel buttonPanel = new JPanel(new GridLayout(1, 1, 10, 10));
        buttonPanel.setBackground(CARD_COLOR);
        buttonPanel.add(labManagementBtn);
        
        card.add(buttonPanel, BorderLayout.CENTER);
        
        JLabel descLabel = new JLabel("<html><center>Manage lab tests<br>and results</center></html>");
        descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        descLabel.setForeground(new Color(127, 140, 141));
        descLabel.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(descLabel, BorderLayout.SOUTH);
        
        return card;
    }
    
    private JPanel createPharmacyCard() {
        JPanel card = createCard("Pharmacy", "💊", INFO_COLOR);
        
        pharmacyBtn = createCardButton("Pharmacy Management", INFO_COLOR);
        
        JPanel buttonPanel = new JPanel(new GridLayout(1, 1, 10, 10));
        buttonPanel.setBackground(CARD_COLOR);
        buttonPanel.add(pharmacyBtn);
        
        card.add(buttonPanel, BorderLayout.CENTER);
        
        JLabel descLabel = new JLabel("<html><center>Manage medications<br>and prescriptions</center></html>");
        descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        descLabel.setForeground(new Color(127, 140, 141));
        descLabel.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(descLabel, BorderLayout.SOUTH);
        
        return card;
    }
    
    private JPanel createRoomAvailabilityCard() {
        JPanel card = createCard("Room Status", "🛏️", SECONDARY_COLOR);
        
        roomAvailabilityBtn = createCardButton("View Room Availability", SECONDARY_COLOR);
        
        JPanel buttonPanel = new JPanel(new GridLayout(1, 1, 10, 10));
        buttonPanel.setBackground(CARD_COLOR);
        buttonPanel.add(roomAvailabilityBtn);
        
        card.add(buttonPanel, BorderLayout.CENTER);
        
        JLabel descLabel = new JLabel("<html><center>Check available rooms<br>and bed status</center></html>");
        descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        descLabel.setForeground(new Color(127, 140, 141));
        descLabel.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(descLabel, BorderLayout.SOUTH);
        
        return card;
    }

    private JPanel createCard(String title, String icon, Color accentColor) {
        JPanel card = new JPanel(new BorderLayout(10, 15));
        card.setBackground(CARD_COLOR);
        card.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(accentColor, 2, true),
            new EmptyBorder(20, 20, 20, 20)
        ));
        
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        titlePanel.setBackground(CARD_COLOR);
        
        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 32));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(accentColor);
        
        JPanel iconTitlePanel = new JPanel(new GridLayout(2, 1, 0, 5));
        iconTitlePanel.setBackground(CARD_COLOR);
        iconLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        iconTitlePanel.add(iconLabel);
        iconTitlePanel.add(titleLabel);
        
        titlePanel.add(iconTitlePanel);
        card.add(titlePanel, BorderLayout.NORTH);
        
        return card;
    }
    
    private JButton createCardButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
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
    
    private JPanel createFooterPanel() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        footer.setBackground(BACKGROUND_COLOR);
        
        settingsBtn = new JButton("⚙️ Settings");
        settingsBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        settingsBtn.setBackground(new Color(52, 73, 94));
        settingsBtn.setForeground(Color.WHITE);
        settingsBtn.setFocusPainted(false);
        settingsBtn.setBorderPainted(false);
        settingsBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        settingsBtn.setPreferredSize(new Dimension(150, 45));
        settingsBtn.addActionListener(this);
        
        settingsBtn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                settingsBtn.setBackground(new Color(52, 73, 94).brighter());
            }
            public void mouseExited(MouseEvent evt) {
                settingsBtn.setBackground(new Color(52, 73, 94));
            }
        });
        
        logoutBtn = new JButton("🚪 Logout");
        logoutBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        logoutBtn.setBackground(DANGER_COLOR);
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.setFocusPainted(false);
        logoutBtn.setBorderPainted(false);
        logoutBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        logoutBtn.setPreferredSize(new Dimension(150, 45));
        logoutBtn.addActionListener(this);
        
        logoutBtn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                logoutBtn.setBackground(DANGER_COLOR.brighter());
            }
            public void mouseExited(MouseEvent evt) {
                logoutBtn.setBackground(DANGER_COLOR);
            }
        });
        
        footer.add(settingsBtn);
        footer.add(logoutBtn);
        
        return footer;
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == patientManagementBtn) {
            dispose();
            new PatientManagementGUI();
        } else if (e.getSource() == appointmentBtn) {
            dispose();
            new AppointmentManagementGUI();
        } else if (e.getSource() == inpatientOutpatientBtn) {
            dispose();
            new PatientDischargeGUI();
        } else if (e.getSource() == labManagementBtn) {
            JOptionPane.showMessageDialog(this,
                "Laboratory Management\nComing Soon!",
                "Feature Not Available",
                JOptionPane.INFORMATION_MESSAGE);
        } else if (e.getSource() == pharmacyBtn) {
            JOptionPane.showMessageDialog(this,
                "Pharmacy Management\nComing Soon!",
                "Feature Not Available",
                JOptionPane.INFORMATION_MESSAGE);
        } else if (e.getSource() == roomAvailabilityBtn) {
            dispose();
            new RoomAvailabilityGUI();
        } else if (e.getSource() == settingsBtn) {
            openSettings();
        } else if (e.getSource() == logoutBtn) {
            int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to logout?",
                "Confirm Logout",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
            
            if (confirm == JOptionPane.YES_OPTION) {
                dispose();
                JOptionPane.showMessageDialog(null,
                    "✅ Logged out successfully!",
                    "Logout",
                    JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }
    
    private void openSettings() {
        // Get employee data to retrieve phone number
        controllers.EmployeeController employeeController = new controllers.EmployeeController();
        models.Employee employee = employeeController.searchEmployee(loggedInUserId);
        
        if (employee != null) {
            new views.ChangePasswordGUI(this, loggedInUserId, employee.getPhoneNumber(), "Employee");
        } else {
            JOptionPane.showMessageDialog(this,
                "Unable to load user information",
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> new EmployeeGUI());
    }
}
    