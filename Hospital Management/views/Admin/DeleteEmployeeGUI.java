package views.Admin;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.io.*;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.awt.event.*;
import controllers.EmployeeController;
import models.Employee;

public class DeleteEmployeeGUI extends JFrame implements ActionListener {

    private JTextField searchField;
    private JButton searchButton, deleteButton, cancelButton, backButton;
    
    // Display fields (all non-editable)
    private JTextField employeeIDField, nameField, NIDField, dateOfBirthField, bloodGroupField;
    private JTextField emailField, phoneNumberField, countyField, genderField;
    private JTextField educationField, specializationField, maritalStatusField, religionField;
    private JTextField fatherNameField, fatherNIDField, motherNameField, motherNIDField;
    private JTextField joinAsField;
    private JLabel photoArea, signatureArea;
    private JTextArea addressTextArea;
    
    private Employee currentEmployee = null;
    
    // Modern color scheme
    private final Color PRIMARY_COLOR = new Color(41, 128, 185);
    //private final Color SUCCESS_COLOR = new Color(46, 204, 113);
    private final Color DANGER_COLOR = new Color(231, 76, 60);
    private final Color WARNING_COLOR = new Color(230, 126, 34);
    private final Color BACKGROUND_COLOR = new Color(236, 240, 241);
    private final Color CARD_COLOR = Color.WHITE;
    private final Color TEXT_COLOR = new Color(44, 62, 80);
    private final Color LABEL_COLOR = new Color(52, 73, 94);
    private final Color DISABLED_BG = new Color(245, 245, 245);
    
    // Roboto font
    private final Font ROBOTO_REGULAR = new Font("Roboto", Font.PLAIN, 14);
    private final Font ROBOTO_BOLD = new Font("Roboto", Font.BOLD, 16);
    private final Font ROBOTO_TITLE = new Font("Roboto", Font.BOLD, 26);
    private final Font ROBOTO_LABEL = new Font("Roboto", Font.PLAIN, 13);
    
    private JPanel formContainer;
    
    public DeleteEmployeeGUI() {
        super("Delete Employee");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setSize(1200, 850);
        this.setLocationRelativeTo(null);
        this.getContentPane().setBackground(BACKGROUND_COLOR);

        // Main container
        JPanel mainPanel = new JPanel(new BorderLayout(0, 0));
        mainPanel.setBackground(BACKGROUND_COLOR);
        
        // Header
        JPanel headerPanel = createHeader();
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Content area
        JPanel contentPanel = new JPanel(new BorderLayout(20, 20));
        contentPanel.setBackground(BACKGROUND_COLOR);
        contentPanel.setBorder(new EmptyBorder(20, 30, 20, 30));
        
        // Search section
        JPanel searchSection = createSearchSection();
        contentPanel.add(searchSection, BorderLayout.NORTH);
        
        // Form panel (initially hidden)
        formContainer = new JPanel();
        formContainer.setLayout(new BoxLayout(formContainer, BoxLayout.Y_AXIS));
        formContainer.setBackground(BACKGROUND_COLOR);
        formContainer.setVisible(false);
        
        JScrollPane scrollPane = new JScrollPane(formContainer);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        contentPanel.add(scrollPane, BorderLayout.CENTER);
        
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        this.add(mainPanel);
        
        this.setVisible(true);
    }
    
    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(DANGER_COLOR);
        header.setBorder(new EmptyBorder(25, 30, 25, 30));
        
        JPanel textPanel = new JPanel(new GridLayout(2, 1, 0, 5));
        textPanel.setBackground(DANGER_COLOR);
        
        JLabel titleLabel = new JLabel("Delete Employee");
        titleLabel.setFont(ROBOTO_TITLE);
        titleLabel.setForeground(Color.WHITE);
        
        JLabel subtitleLabel = new JLabel("⚠️ Search by Employee ID and permanently delete employee record");
        subtitleLabel.setFont(ROBOTO_REGULAR);
        subtitleLabel.setForeground(new Color(255, 255, 255, 200));
        
        textPanel.add(titleLabel);
        textPanel.add(subtitleLabel);
        header.add(textPanel, BorderLayout.WEST);
        
        backButton = createStyledButton("← Back", new Color(44, 62, 80));
        backButton.setPreferredSize(new Dimension(120, 40));
        header.add(backButton, BorderLayout.EAST);
        
        return header;
    }
    
    private JPanel createSearchSection() {
        JPanel section = new JPanel(new BorderLayout(15, 0));
        section.setBackground(CARD_COLOR);
        section.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(220, 220, 220), 1),
            new EmptyBorder(20, 25, 20, 25)
        ));
        section.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));
        
        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        leftPanel.setBackground(CARD_COLOR);
        
        JLabel searchIcon = new JLabel("🔍");
        searchIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 22));
        
        JLabel searchLabel = new JLabel("Employee ID:");
        searchLabel.setFont(ROBOTO_BOLD);
        searchLabel.setForeground(TEXT_COLOR);
        
        searchField = createTextField();
        searchField.setPreferredSize(new Dimension(300, 40));
        
        searchButton = createStyledButton("Search", PRIMARY_COLOR);
        searchButton.setPreferredSize(new Dimension(120, 40));
        
        leftPanel.add(searchIcon);
        leftPanel.add(searchLabel);
        leftPanel.add(searchField);
        leftPanel.add(searchButton);
        
        section.add(leftPanel, BorderLayout.CENTER);
        
        return section;
    }
    
    private void buildFormPanel() {
        formContainer.removeAll();
        
        // Warning banner
        JPanel warningBanner = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 15));
        warningBanner.setBackground(new Color(255, 243, 205));
        warningBanner.setBorder(new LineBorder(WARNING_COLOR, 2));
        warningBanner.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        
        JLabel warningIcon = new JLabel("⚠️");
        warningIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 24));
        
        JLabel warningText = new JLabel("Warning: This action cannot be undone. All employee data will be permanently deleted.");
        warningText.setFont(new Font("Roboto", Font.BOLD, 14));
        warningText.setForeground(new Color(133, 100, 4));
        
        warningBanner.add(warningIcon);
        warningBanner.add(warningText);
        
        formContainer.add(warningBanner);
        formContainer.add(Box.createVerticalStrut(20));
        formContainer.add(createPersonalInfoSection());
        formContainer.add(Box.createVerticalStrut(20));
        formContainer.add(createContactSection());
        formContainer.add(Box.createVerticalStrut(20));
        formContainer.add(createFamilySection());
        formContainer.add(Box.createVerticalStrut(20));
        formContainer.add(createAccountSection());
        formContainer.add(Box.createVerticalStrut(20));
        formContainer.add(createButtonPanel());
        
        formContainer.revalidate();
        formContainer.repaint();
    }
    
    private JPanel createPersonalInfoSection() {
        JPanel section = createSection("Personal Information", "👤");
        JPanel fieldsPanel = new JPanel(new GridLayout(5, 4, 15, 15));
        fieldsPanel.setBackground(CARD_COLOR);
        fieldsPanel.setBorder(new EmptyBorder(10, 0, 0, 0));
        
        // Row 1
        fieldsPanel.add(createLabel("Employee ID"));
        employeeIDField = createNonEditableField();
        fieldsPanel.add(employeeIDField);
        
        fieldsPanel.add(createLabel("Full Name"));
        nameField = createNonEditableField();
        fieldsPanel.add(nameField);
        
        // Row 2
        fieldsPanel.add(createLabel("Date of Birth"));
        dateOfBirthField = createNonEditableField();
        fieldsPanel.add(dateOfBirthField);
        
        fieldsPanel.add(createLabel("Gender"));
        genderField = createNonEditableField();
        fieldsPanel.add(genderField);
        
        // Row 3
        fieldsPanel.add(createLabel("Blood Group"));
        bloodGroupField = createNonEditableField();
        fieldsPanel.add(bloodGroupField);
        
        fieldsPanel.add(createLabel("NID"));
        NIDField = createNonEditableField();
        fieldsPanel.add(NIDField);
        
        // Row 4
        fieldsPanel.add(createLabel("Education"));
        educationField = createNonEditableField();
        fieldsPanel.add(educationField);
        
        fieldsPanel.add(createLabel("Specialization"));
        specializationField = createNonEditableField();
        fieldsPanel.add(specializationField);
        
        // Row 5
        fieldsPanel.add(createLabel("Marital Status"));
        maritalStatusField = createNonEditableField();
        fieldsPanel.add(maritalStatusField);
        
        fieldsPanel.add(createLabel("Religion"));
        religionField = createNonEditableField();
        fieldsPanel.add(religionField);
        
        section.add(fieldsPanel, BorderLayout.CENTER);
        return section;
    }
    
    private JPanel createContactSection() {
        JPanel section = createSection("Contact Information", "📧");
        JPanel fieldsPanel = new JPanel(new GridLayout(2, 4, 15, 15));
        fieldsPanel.setBackground(CARD_COLOR);
        fieldsPanel.setBorder(new EmptyBorder(10, 0, 0, 0));
        
        fieldsPanel.add(createLabel("Email"));
        emailField = createNonEditableField();
        fieldsPanel.add(emailField);
        
        fieldsPanel.add(createLabel("Phone Number"));
        phoneNumberField = createNonEditableField();
        fieldsPanel.add(phoneNumberField);
        
        fieldsPanel.add(createLabel("County"));
        countyField = createNonEditableField();
        fieldsPanel.add(countyField);
        
        fieldsPanel.add(createLabel("Address"));
        addressTextArea = new JTextArea(2, 20);
        addressTextArea.setFont(ROBOTO_REGULAR);
        addressTextArea.setEditable(false);
        addressTextArea.setBackground(DISABLED_BG);
        addressTextArea.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 200), 1),
            new EmptyBorder(5, 8, 5, 8)
        ));
        addressTextArea.setLineWrap(true);
        addressTextArea.setWrapStyleWord(true);
        
        JScrollPane addressScroll = new JScrollPane(addressTextArea);
        addressScroll.setBorder(null);
        fieldsPanel.add(addressScroll);
        
        section.add(fieldsPanel, BorderLayout.CENTER);
        return section;
    }
    
    private JPanel createFamilySection() {
        JPanel section = createSection("Family Information", "👨‍👩‍👧");
        JPanel fieldsPanel = new JPanel(new GridLayout(2, 4, 15, 15));
        fieldsPanel.setBackground(CARD_COLOR);
        fieldsPanel.setBorder(new EmptyBorder(10, 0, 0, 0));
        
        fieldsPanel.add(createLabel("Father's Name"));
        fatherNameField = createNonEditableField();
        fieldsPanel.add(fatherNameField);
        
        fieldsPanel.add(createLabel("Father's NID"));
        fatherNIDField = createNonEditableField();
        fieldsPanel.add(fatherNIDField);
        
        fieldsPanel.add(createLabel("Mother's Name"));
        motherNameField = createNonEditableField();
        fieldsPanel.add(motherNameField);
        
        fieldsPanel.add(createLabel("Mother's NID"));
        motherNIDField = createNonEditableField();
        fieldsPanel.add(motherNIDField);
        
        section.add(fieldsPanel, BorderLayout.CENTER);
        return section;
    }
    
    private JPanel createAccountSection() {
        JPanel section = createSection("Account, Photo & Signature", "🔐");
        JPanel contentPanel = new JPanel(new BorderLayout(20, 0));
        contentPanel.setBackground(CARD_COLOR);
        contentPanel.setBorder(new EmptyBorder(10, 0, 0, 0));
        
        // Left side - Join As field
        JPanel fieldsPanel = new JPanel(new GridLayout(1, 2, 15, 15));
        fieldsPanel.setBackground(CARD_COLOR);
        
        fieldsPanel.add(createLabel("Join As"));
        joinAsField = createNonEditableField();
        fieldsPanel.add(joinAsField);
        
        contentPanel.add(fieldsPanel, BorderLayout.CENTER);
        
        // Right side - photo and signature display
        JPanel uploadsPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        uploadsPanel.setBackground(CARD_COLOR);
        
        // Photo display
        JPanel photoPanel = new JPanel(new BorderLayout(5, 5));
        photoPanel.setBackground(CARD_COLOR);
        
        JLabel photoTitle = new JLabel("Profile Photo");
        photoTitle.setFont(new Font("Roboto", Font.BOLD, 12));
        photoTitle.setForeground(TEXT_COLOR);
        photoTitle.setHorizontalAlignment(JLabel.CENTER);
        
        photoArea = new JLabel("No Photo");
        photoArea.setPreferredSize(new Dimension(150, 150));
        photoArea.setBackground(DISABLED_BG);
        photoArea.setBorder(new LineBorder(new Color(200, 200, 200), 2));
        photoArea.setHorizontalAlignment(JLabel.CENTER);
        photoArea.setVerticalAlignment(JLabel.CENTER);
        photoArea.setOpaque(true);
        photoArea.setFont(new Font("Roboto", Font.PLAIN, 11));
        photoArea.setForeground(new Color(150, 150, 150));
        
        photoPanel.add(photoTitle, BorderLayout.NORTH);
        photoPanel.add(photoArea, BorderLayout.CENTER);
        
        // Signature display
        JPanel signaturePanel = new JPanel(new BorderLayout(5, 5));
        signaturePanel.setBackground(CARD_COLOR);
        
        JLabel signatureTitle = new JLabel("Signature");
        signatureTitle.setFont(new Font("Roboto", Font.BOLD, 12));
        signatureTitle.setForeground(TEXT_COLOR);
        signatureTitle.setHorizontalAlignment(JLabel.CENTER);
        
        signatureArea = new JLabel("No Signature");
        signatureArea.setPreferredSize(new Dimension(150, 150));
        signatureArea.setBackground(DISABLED_BG);
        signatureArea.setBorder(new LineBorder(new Color(200, 200, 200), 2));
        signatureArea.setHorizontalAlignment(JLabel.CENTER);
        signatureArea.setVerticalAlignment(JLabel.CENTER);
        signatureArea.setOpaque(true);
        signatureArea.setFont(new Font("Roboto", Font.PLAIN, 11));
        signatureArea.setForeground(new Color(150, 150, 150));
        
        signaturePanel.add(signatureTitle, BorderLayout.NORTH);
        signaturePanel.add(signatureArea, BorderLayout.CENTER);
        
        uploadsPanel.add(photoPanel);
        uploadsPanel.add(signaturePanel);
        
        contentPanel.add(uploadsPanel, BorderLayout.EAST);
        
        section.add(contentPanel, BorderLayout.CENTER);
        return section;
    }
    
    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 20));
        buttonPanel.setBackground(BACKGROUND_COLOR);
        
        deleteButton = createStyledButton("🗑️ Delete Employee", DANGER_COLOR);
        deleteButton.setPreferredSize(new Dimension(180, 45));
        deleteButton.setFont(new Font("Roboto", Font.BOLD, 15));
        
        cancelButton = createStyledButton("Cancel", new Color(149, 165, 166));
        cancelButton.setPreferredSize(new Dimension(150, 45));
        cancelButton.setFont(new Font("Roboto", Font.BOLD, 15));
        
        buttonPanel.add(deleteButton);
        buttonPanel.add(cancelButton);
        
        return buttonPanel;
    }
    
    private JPanel createSection(String title, String icon) {
        JPanel section = new JPanel(new BorderLayout(10, 10));
        section.setBackground(CARD_COLOR);
        section.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(220, 220, 220), 1),
            new EmptyBorder(20, 20, 20, 20)
        ));
        section.setMaximumSize(new Dimension(Integer.MAX_VALUE, section.getPreferredSize().height));
        
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        titlePanel.setBackground(CARD_COLOR);
        
        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(ROBOTO_BOLD);
        titleLabel.setForeground(TEXT_COLOR);
        
        titlePanel.add(iconLabel);
        titlePanel.add(titleLabel);
        
        section.add(titlePanel, BorderLayout.NORTH);
        
        return section;
    }
    
    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(ROBOTO_LABEL);
        label.setForeground(LABEL_COLOR);
        return label;
    }
    
    private JTextField createTextField() {
        JTextField field = new JTextField();
        field.setFont(ROBOTO_REGULAR);
        field.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 200), 1),
            new EmptyBorder(8, 10, 8, 10)
        ));
        
        field.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    searchButton.doClick();
                }
            }
        });
        
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                field.setBorder(BorderFactory.createCompoundBorder(
                    new LineBorder(PRIMARY_COLOR, 2),
                    new EmptyBorder(8, 10, 8, 10)
                ));
            }
            
            @Override
            public void focusLost(FocusEvent e) {
                field.setBorder(BorderFactory.createCompoundBorder(
                    new LineBorder(new Color(200, 200, 200), 1),
                    new EmptyBorder(8, 10, 8, 10)
                ));
            }
        });
        
        return field;
    }
    
    private JTextField createNonEditableField() {
        JTextField field = new JTextField();
        field.setFont(ROBOTO_REGULAR);
        field.setEditable(false);
        field.setBackground(DISABLED_BG);
        field.setForeground(new Color(100, 100, 100));
        field.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 200), 1),
            new EmptyBorder(8, 10, 8, 10)
        ));
        return field;
    }
    
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(ROBOTO_REGULAR);
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.addActionListener(this);
        
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                button.setBackground(bgColor.darker());
            }
            public void mouseExited(MouseEvent evt) {
                button.setBackground(bgColor);
            }
        });
        
        return button;
    }
    
    private void loadEmployeeData(Employee employee) {
        currentEmployee = employee;
        
        // Build form if not already built
        if (formContainer.getComponentCount() == 0) {
            buildFormPanel();
        }
        
        // Fill all fields
        employeeIDField.setText(employee.getuserID());
        nameField.setText(employee.getName());
        NIDField.setText(employee.getNID());
        dateOfBirthField.setText(employee.getDateOfBirth());
        bloodGroupField.setText(employee.getBloodGroup());
        genderField.setText(employee.getGender());
        emailField.setText(employee.getEmail());
        phoneNumberField.setText(employee.getPhoneNumber());
        countyField.setText(employee.getCounty());
        addressTextArea.setText(employee.getAddress());
        educationField.setText(employee.getEducation());
        specializationField.setText(employee.getSpecialization());
        maritalStatusField.setText(employee.getMaritalStatus());
        religionField.setText(employee.getReligion());
        fatherNameField.setText(employee.getFatherName());
        fatherNIDField.setText(employee.getFatherNID());
        motherNameField.setText(employee.getMotherName());
        motherNIDField.setText(employee.getMotherNID());
        joinAsField.setText(employee.getJoinAs());
        
        // Load photo
        if (employee.getPhoto() != null && !employee.getPhoto().trim().isEmpty()) {
            try {
                File photoFile = new File(employee.getPhoto());
                if (photoFile.exists()) {
                    BufferedImage image = ImageIO.read(photoFile);
                    ImageIcon icon = new ImageIcon(image);
                    Image img = icon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
                    photoArea.setIcon(new ImageIcon(img));
                    photoArea.setText("");
                }
            } catch (Exception e) {
                photoArea.setText("No Photo");
            }
        }
        
        // Load signature
        if (employee.getSignature() != null && !employee.getSignature().trim().isEmpty()) {
            try {
                File sigFile = new File(employee.getSignature());
                if (sigFile.exists()) {
                    BufferedImage image = ImageIO.read(sigFile);
                    ImageIcon icon = new ImageIcon(image);
                    Image img = icon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
                    signatureArea.setIcon(new ImageIcon(img));
                    signatureArea.setText("");
                }
            } catch (Exception e) {
                signatureArea.setText("No Signature");
            }
        }
        
        formContainer.setVisible(true);
    }
    
    private void clearForm() {
        searchField.setText("");
        formContainer.setVisible(false);
        currentEmployee = null;
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == searchButton) {
            String employeeID = searchField.getText().trim();
            
            if (employeeID.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Please enter an Employee ID",
                    "Input Required",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            EmployeeController controller = new EmployeeController();
            Employee employee = controller.searchEmployee(employeeID);
            
            if (employee != null) {
                loadEmployeeData(employee);
            } else {
                JOptionPane.showMessageDialog(this,
                    "Employee not found with ID: " + employeeID,
                    "Not Found",
                    JOptionPane.ERROR_MESSAGE);
                formContainer.setVisible(false);
            }
            
        } else if (e.getSource() == deleteButton) {
            if (currentEmployee == null) {
                JOptionPane.showMessageDialog(this,
                    "Please search for an employee first",
                    "No Employee Selected",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // Confirmation dialog with strong warning
            int confirm = JOptionPane.showConfirmDialog(this,
                "Are you absolutely sure you want to delete this employee?\n\n" +
                "Employee ID: " + currentEmployee.getuserID() + "\n" +
                "Name: " + currentEmployee.getName() + "\n\n" +
                "⚠️ This action CANNOT be undone!\n" +
                "All data will be permanently deleted.",
                "Confirm Deletion",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
            
            if (confirm == JOptionPane.YES_OPTION) {
                // Second confirmation for extra safety
                int finalConfirm = JOptionPane.showConfirmDialog(this,
                    "Final confirmation: Delete employee " + currentEmployee.getuserID() + "?",
                    "Final Confirmation",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.ERROR_MESSAGE);
                
                if (finalConfirm == JOptionPane.YES_OPTION) {
                    try {
                        EmployeeController controller = new EmployeeController();
                        boolean success = controller.deleteEmployee(currentEmployee.getuserID());
                        
                        if (success) {
                            JOptionPane.showMessageDialog(this,
                                "Employee deleted successfully!\n\n" +
                                "Employee ID: " + currentEmployee.getuserID() + "\n" +
                                "Name: " + currentEmployee.getName(),
                                "Deletion Successful",
                                JOptionPane.INFORMATION_MESSAGE);
                            clearForm();
                        } else {
                            JOptionPane.showMessageDialog(this,
                                "Failed to delete employee. Please try again.",
                                "Error",
                                JOptionPane.ERROR_MESSAGE);
                        }
                        
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(this,
                            "Error deleting employee: " + ex.getMessage(),
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                        ex.printStackTrace();
                    }
                }
            }
            
        } else if (e.getSource() == cancelButton) {
            clearForm();
            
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
        
        SwingUtilities.invokeLater(() -> new DeleteEmployeeGUI());
    }
}
