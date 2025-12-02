
package views.Admin;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class AdminGUI extends JFrame implements ActionListener {
    
    private JButton AddAdminButton, ViewAdminButton, SearchAdminButton, UpdateAdminButton, DeleteAdminButton, AddEmployeeButton, SearchEmployeeButton, EditEmployeeButton, DeleteEmployeeButton, ViewEmployeeButton;
    private JButton AddDoctorButton, SearchDoctorButton, EditDoctorButton, DeleteDoctorButton, ViewDoctorButton;
    private JButton AddNurseButton, SearchNurseButton, EditNurseButton, DeleteNurseButton, ViewNurseButton;
    private JButton AddRoomButton, SearchRoomButton, EditRoomButton, DeleteRoomButton, ViewRoomButton;
    private JButton viewTotalPatient, viewEmptyBed, settingsBtn;
    private String loggedInUserId = "A-10000"; // Default, should be passed from login
    
    // Modern color scheme
    private final Color PRIMARY_COLOR = new Color(41, 128, 185);
    private final Color SECONDARY_COLOR = new Color(52, 152, 219);
    private final Color SUCCESS_COLOR = new Color(46, 204, 113);
    private final Color WARNING_COLOR = new Color(230, 126, 34);
    private final Color DANGER_COLOR = new Color(231, 76, 60);
    private final Color BACKGROUND_COLOR = new Color(236, 240, 241);
    private final Color CARD_COLOR = Color.WHITE;


    public AdminGUI() {
        this("A-10000"); // Default user ID
    }
    
    public AdminGUI(String userId) {
        super("Hospital Management System - Admin Dashboard");
        this.loggedInUserId = userId;
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1100, 750);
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
        JPanel contentPanel = new JPanel(new GridLayout(3, 2, 20, 20));
        contentPanel.setBackground(BACKGROUND_COLOR);
        
        contentPanel.add(createAdminCard());
        contentPanel.add(createEmployeeCard());
        contentPanel.add(createDoctorCard());
        contentPanel.add(createNurseCard());
        contentPanel.add(createRoomCard());
        contentPanel.add(createReportsCard());
        
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        
        // Footer with settings button
        mainPanel.add(createFooterPanel(), BorderLayout.SOUTH);
        
        this.add(mainPanel);
        this.setVisible(true);
    }
    
    private JPanel createHeaderPanel() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(PRIMARY_COLOR);
        header.setBorder(new EmptyBorder(20, 25, 20, 25));
        
        JLabel titleLabel = new JLabel("Admin Dashboard");
        titleLabel.setFont(new Font("Roboto", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        
        JLabel subtitleLabel = new JLabel("Manage hospital resources and staff");
        subtitleLabel.setFont(new Font("Roboto", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(255, 255, 255, 180));
        
        JPanel textPanel = new JPanel(new GridLayout(2, 1, 0, 5));
        textPanel.setBackground(PRIMARY_COLOR);
        textPanel.add(titleLabel);
        textPanel.add(subtitleLabel);
        
        header.add(textPanel, BorderLayout.WEST);
        
        return header;
    }
    
    private JPanel createAdminCard() {
        JPanel card = createCard("Admin Management", "👤");
        
        AddAdminButton = createStyledButton("Add Admin", SUCCESS_COLOR);
        SearchAdminButton = createStyledButton("Search Admin", PRIMARY_COLOR);
        UpdateAdminButton = createStyledButton("Update Admin", SECONDARY_COLOR);
        DeleteAdminButton = createStyledButton("Delete Admin", DANGER_COLOR);
        ViewAdminButton = createStyledButton("View All Admins", WARNING_COLOR);
        
        JPanel buttonPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        buttonPanel.setBackground(CARD_COLOR);
        buttonPanel.add(AddAdminButton);
        buttonPanel.add(SearchAdminButton);
        buttonPanel.add(UpdateAdminButton);
        buttonPanel.add(DeleteAdminButton);
        buttonPanel.add(ViewAdminButton);
        
        card.add(buttonPanel, BorderLayout.CENTER);
        return card;
    }
    
    private JPanel createEmployeeCard() {
        JPanel card = createCard("Employee Management", "👥");
        
        AddEmployeeButton = createStyledButton("Add Employee", SUCCESS_COLOR);
        SearchEmployeeButton = createStyledButton("Search Employee", PRIMARY_COLOR);
        EditEmployeeButton = createStyledButton("Edit Employee", SECONDARY_COLOR);
        DeleteEmployeeButton = createStyledButton("Delete Employee", DANGER_COLOR);
        ViewEmployeeButton = createStyledButton("View All Employees", WARNING_COLOR);
        
        JPanel buttonPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        buttonPanel.setBackground(CARD_COLOR);
        buttonPanel.add(AddEmployeeButton);
        buttonPanel.add(SearchEmployeeButton);
        buttonPanel.add(EditEmployeeButton);
        buttonPanel.add(DeleteEmployeeButton);
        buttonPanel.add(ViewEmployeeButton);
        
        card.add(buttonPanel, BorderLayout.CENTER);
        return card;
    }
    
    private JPanel createDoctorCard() {
        JPanel card = createCard("Doctor Management", "⚕️");
        
        AddDoctorButton = createStyledButton("Add", SUCCESS_COLOR);
        SearchDoctorButton = createStyledButton("Search", PRIMARY_COLOR);
        EditDoctorButton = createStyledButton("Edit", SECONDARY_COLOR);
        DeleteDoctorButton = createStyledButton("Delete", DANGER_COLOR);
        ViewDoctorButton = createStyledButton("View All", WARNING_COLOR);
        
        JPanel buttonPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        buttonPanel.setBackground(CARD_COLOR);
        buttonPanel.add(AddDoctorButton);
        buttonPanel.add(SearchDoctorButton);
        buttonPanel.add(EditDoctorButton);
        buttonPanel.add(DeleteDoctorButton);
        buttonPanel.add(ViewDoctorButton);
        
        card.add(buttonPanel, BorderLayout.CENTER);
        return card;
    }
    
    private JPanel createNurseCard() {
        JPanel card = createCard("Nurse Management", "💉");
        
        AddNurseButton = createStyledButton("Add", SUCCESS_COLOR);
        SearchNurseButton = createStyledButton("Search", PRIMARY_COLOR);
        EditNurseButton = createStyledButton("Edit", SECONDARY_COLOR);
        DeleteNurseButton = createStyledButton("Delete", DANGER_COLOR);
        ViewNurseButton = createStyledButton("View All", WARNING_COLOR);
        
        JPanel buttonPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        buttonPanel.setBackground(CARD_COLOR);
        buttonPanel.add(AddNurseButton);
        buttonPanel.add(SearchNurseButton);
        buttonPanel.add(EditNurseButton);
        buttonPanel.add(DeleteNurseButton);
        buttonPanel.add(ViewNurseButton);
        
        card.add(buttonPanel, BorderLayout.CENTER);
        return card;
    }
    
    private JPanel createRoomCard() {
        JPanel card = createCard("Room Management", "🏥");
        
        AddRoomButton = createStyledButton("Add", SUCCESS_COLOR);
        SearchRoomButton = createStyledButton("Search", new Color(142, 68, 173));
        EditRoomButton = createStyledButton("Edit", SECONDARY_COLOR);
        DeleteRoomButton = createStyledButton("Delete", DANGER_COLOR);
        ViewRoomButton = createStyledButton("View All", PRIMARY_COLOR);
        
        JPanel buttonPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        buttonPanel.setBackground(CARD_COLOR);
        buttonPanel.add(AddRoomButton);
        buttonPanel.add(SearchRoomButton);
        buttonPanel.add(EditRoomButton);
        buttonPanel.add(DeleteRoomButton);
        buttonPanel.add(ViewRoomButton);
        
        card.add(buttonPanel, BorderLayout.CENTER);
        return card;
    }
    
    private JPanel createReportsCard() {
        JPanel card = createCard("Reports & Statistics", "📊");
        
        viewTotalPatient = createStyledButton("Total Patients", WARNING_COLOR);
        viewEmptyBed = createStyledButton("Available Beds", SUCCESS_COLOR);
        
        JPanel buttonPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        buttonPanel.setBackground(CARD_COLOR);
        buttonPanel.add(viewTotalPatient);
        buttonPanel.add(viewEmptyBed);
        
        card.add(buttonPanel, BorderLayout.CENTER);
        return card;
    }
    
    private JPanel createCard(String title, String icon) {
        JPanel card = new JPanel(new BorderLayout(10, 10));
        card.setBackground(CARD_COLOR);
        card.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(220, 220, 220), 1, true),
            new EmptyBorder(15, 15, 15, 15)
        ));
        
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        titlePanel.setBackground(CARD_COLOR);
        
        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 24));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Roboto", Font.BOLD, 16));
        titleLabel.setForeground(new Color(44, 62, 80));
        
        titlePanel.add(iconLabel);
        titlePanel.add(Box.createHorizontalStrut(10));
        titlePanel.add(titleLabel);
        
        card.add(titlePanel, BorderLayout.NORTH);
        
        return card;
    }
    
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Roboto", Font.PLAIN, 14));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.addActionListener(this);
        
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
        
        footer.add(settingsBtn);
        
        return footer;
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == AddAdminButton) {
            new AddAdminGUI();
            dispose();
        } else if (e.getSource() == SearchAdminButton) {
            new SearchAdminGUI();
            dispose();
        } else if (e.getSource() == UpdateAdminButton) {
            new UpdateAdminGUI();
            dispose();
        } else if (e.getSource() == DeleteAdminButton) {
            new DeleteAdminGUI();
            dispose();
        } else if (e.getSource() == ViewAdminButton) {
            new ViewAllAdminsGUI();
            dispose();
        } else if (e.getSource() == AddEmployeeButton) {
            new AddEmployeeGUI();
            dispose();
        } else if (e.getSource() == SearchEmployeeButton) {
            new SearchEmployeeGUI();
            dispose();
        } else if (e.getSource() == EditEmployeeButton) {
            new EditEmployeeGUI();
            dispose();
        } else if (e.getSource() == DeleteEmployeeButton) {
            new DeleteEmployeeGUI();
            dispose();
        } else if (e.getSource() == ViewEmployeeButton) {
            new ViewAllEmployeesGUI();
            dispose();
        } else if (e.getSource() == AddDoctorButton) {
            new AddDoctorGUI();
            dispose();
        } else if (e.getSource() == SearchDoctorButton) {
            new SearchDoctorGUI();
            dispose();
        } else if (e.getSource() == EditDoctorButton) {
            new EditDoctorGUI();
            dispose();
        } else if (e.getSource() == DeleteDoctorButton) {
            new DeleteDoctorGUI();
            dispose();
        } else if (e.getSource() == ViewDoctorButton) {
            dispose();
            new ViewAllDoctorsGUI();
        } else if (e.getSource() == AddNurseButton) {
            new AddNurseGUI();
            dispose();
        } else if (e.getSource() == SearchNurseButton) {
            new SearchNurseGUI();
            dispose();
        } else if (e.getSource() == EditNurseButton) {
            new EditNurseGUI();
            dispose();
        } else if (e.getSource() == DeleteNurseButton) {
            new DeleteNurseGUI();
            dispose();
        } else if (e.getSource() == ViewNurseButton) {
            new ViewAllNursesGUI();
            dispose();
        } else if (e.getSource() == AddRoomButton) {
            new AddRoomGUI();
            dispose();
        } else if (e.getSource() == SearchRoomButton) {
            new SearchRoomGUI();
            dispose();
        } else if (e.getSource() == EditRoomButton) {
            new EditRoomGUI();
            dispose();
        } else if (e.getSource() == DeleteRoomButton) {
            new DeleteRoomGUI();
            dispose();
        } else if (e.getSource() == ViewRoomButton) {
            new ViewAllRoomsGUI();
            dispose();
        } else if (e.getSource() == settingsBtn) {
            openSettings();
        }
    }
    
    private void openSettings() {
        // Get admin data to retrieve phone number
        controllers.AdminController adminController = new controllers.AdminController();
        models.Admin admin = adminController.searchAdmin(loggedInUserId);
        
        if (admin != null) {
            //new views.ChangePasswordGUI(this, loggedInUserId, admin.getPhoneNumber(), "Admin");
        } else {
            JOptionPane.showMessageDialog(this,
                "Unable to load user information",
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public static void main(String[] args) {
        // Use system look and feel for better appearance
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> new AdminGUI());
    }
}
