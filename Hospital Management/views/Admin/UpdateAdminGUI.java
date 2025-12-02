package views.Admin;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.io.*;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.awt.event.*;
import controllers.AdminController;
import models.Admin;

public class UpdateAdminGUI extends JFrame implements ActionListener {

    private JTextField searchField;
    private JButton searchButton, updateButton, cancelButton, backButton;
    
    // Non-editable fields (gray background)
    private JTextField adminIDField, NIDField, dateOfBirthField, bloodGroupField;
    private JTextField fatherNIDField, motherNIDField;
    
    // Editable fields
    private JTextField nameField, countyField, phoneNumberField, emailField;
    private JTextField fatherNameField, motherNameField, educationField, specializationField;
    private JLabel photoArea, signatureArea;
    private JTextField photoField, signatureField;
    private JComboBox<String> genderComboBox, maritalStatusComboBox, religionComboBox, joinAsComboBox;
    private JTextArea addressTextArea;
    private JButton browseButton, browseSignatureButton;
    
    private Admin currentAdmin = null;
    
    // Modern color scheme
    private final Color PRIMARY_COLOR = new Color(41, 128, 185);
    private final Color SUCCESS_COLOR = new Color(46, 204, 113);
    private final Color DANGER_COLOR = new Color(231, 76, 60);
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
    
    public UpdateAdminGUI() {
        super("Update Admin");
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
        header.setBackground(PRIMARY_COLOR);
        header.setBorder(new EmptyBorder(25, 30, 25, 30));
        
        JPanel textPanel = new JPanel(new GridLayout(2, 1, 0, 5));
        textPanel.setBackground(PRIMARY_COLOR);
        
        JLabel titleLabel = new JLabel("Update Admin");
        titleLabel.setFont(ROBOTO_TITLE);
        titleLabel.setForeground(Color.WHITE);
        
        JLabel subtitleLabel = new JLabel("Search by Admin ID and update admin information");
        subtitleLabel.setFont(ROBOTO_REGULAR);
        subtitleLabel.setForeground(new Color(255, 255, 255, 180));
        
        textPanel.add(titleLabel);
        textPanel.add(subtitleLabel);
        header.add(textPanel, BorderLayout.WEST);
        
        backButton = createStyledButton("← Back", DANGER_COLOR);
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
        
        JLabel searchLabel = new JLabel("Admin ID:");
        searchLabel.setFont(ROBOTO_BOLD);
        searchLabel.setForeground(TEXT_COLOR);
        
        searchField = createTextField();
        searchField.setPreferredSize(new Dimension(300, 40));
        
        searchButton = createStyledButton("Search", SUCCESS_COLOR);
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
        
        // Row 1 - Admin ID (non-editable)
        fieldsPanel.add(createLabel("Admin ID *"));
        adminIDField = createNonEditableField();
        fieldsPanel.add(adminIDField);
        
        fieldsPanel.add(createLabel("Full Name *"));
        nameField = createTextField();
        fieldsPanel.add(nameField);
        
        // Row 2 - Date of Birth (non-editable), Gender (editable)
        fieldsPanel.add(createLabel("Date of Birth"));
        dateOfBirthField = createNonEditableField();
        fieldsPanel.add(dateOfBirthField);
        
        fieldsPanel.add(createLabel("Gender"));
        genderComboBox = createComboBox(new String[]{"Male", "Female", "Other"});
        fieldsPanel.add(genderComboBox);
        
        // Row 3 - Blood Group (non-editable), NID (non-editable)
        fieldsPanel.add(createLabel("Blood Group"));
        bloodGroupField = createNonEditableField();
        fieldsPanel.add(bloodGroupField);
        
        fieldsPanel.add(createLabel("NID"));
        NIDField = createNonEditableField();
        fieldsPanel.add(NIDField);
        
        // Row 4 - Education, Specialization (editable)
        fieldsPanel.add(createLabel("Education"));
        educationField = createTextField();
        fieldsPanel.add(educationField);
        
        fieldsPanel.add(createLabel("Specialization"));
        specializationField = createTextField();
        fieldsPanel.add(specializationField);
        
        // Row 5 - Marital Status, Religion (editable)
        fieldsPanel.add(createLabel("Marital Status"));
        maritalStatusComboBox = createComboBox(new String[]{"Single", "Married", "Divorced", "Widowed"});
        fieldsPanel.add(maritalStatusComboBox);
        
        fieldsPanel.add(createLabel("Religion"));
        religionComboBox = createComboBox(new String[]{"Hindu", "Islam", "Christian", "Buddhist", "Other"});
        fieldsPanel.add(religionComboBox);
        
        section.add(fieldsPanel, BorderLayout.CENTER);
        return section;
    }
    
    private JPanel createContactSection() {
        JPanel section = createSection("Contact Information", "📧");
        JPanel fieldsPanel = new JPanel(new GridLayout(2, 4, 15, 15));
        fieldsPanel.setBackground(CARD_COLOR);
        fieldsPanel.setBorder(new EmptyBorder(10, 0, 0, 0));
        
        fieldsPanel.add(createLabel("Email *"));
        emailField = createTextField();
        fieldsPanel.add(emailField);
        
        fieldsPanel.add(createLabel("Phone Number"));
        phoneNumberField = createTextField();
        fieldsPanel.add(phoneNumberField);
        
        fieldsPanel.add(createLabel("County"));
        countyField = createTextField();
        fieldsPanel.add(countyField);
        
        fieldsPanel.add(createLabel("Address"));
        addressTextArea = new JTextArea(2, 20);
        addressTextArea.setFont(ROBOTO_REGULAR);
        addressTextArea.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 200), 1),
            new EmptyBorder(5, 8, 5, 8)
        ));
        addressTextArea.setLineWrap(true);
        addressTextArea.setWrapStyleWord(true);
        
        addressTextArea.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_TAB) {
                    if (e.isShiftDown()) {
                        addressTextArea.transferFocusBackward();
                    } else {
                        addressTextArea.transferFocus();
                    }
                    e.consume();
                }
            }
        });
        
        addressTextArea.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                addressTextArea.setBorder(BorderFactory.createCompoundBorder(
                    new LineBorder(PRIMARY_COLOR, 2),
                    new EmptyBorder(5, 8, 5, 8)
                ));
            }
            
            @Override
            public void focusLost(FocusEvent e) {
                addressTextArea.setBorder(BorderFactory.createCompoundBorder(
                    new LineBorder(new Color(200, 200, 200), 1),
                    new EmptyBorder(5, 8, 5, 8)
                ));
            }
        });
        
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
        
        // Father's Name (editable), Father's NID (non-editable)
        fieldsPanel.add(createLabel("Father's Name"));
        fatherNameField = createTextField();
        fieldsPanel.add(fatherNameField);
        
        fieldsPanel.add(createLabel("Father's NID"));
        fatherNIDField = createNonEditableField();
        fieldsPanel.add(fatherNIDField);
        
        // Mother's Name (editable), Mother's NID (non-editable)
        fieldsPanel.add(createLabel("Mother's Name"));
        motherNameField = createTextField();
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
        joinAsComboBox = createComboBox(new String[]{"Office Administrator","HR Administrator","IT Administrator","Finance Administrator",
        "Executive Administrator / Personal Assistant","Facilities Administrator","Project Administrator","Sales Administrator","Marketing Administrator",
        "Legal Administrator","Compliance Administrator","Operations Administrator","Data Administrator","System Administrator","Network Administrator",
        "Database Administrator","Procurement Administrator","Training Administrator","Customer Service Administrator","Payroll Administrator","Security Administrator",
        "Event Administrator","Contract Administrator","Production Administrator","Logistics Administrator"});
        fieldsPanel.add(joinAsComboBox);
        
        contentPanel.add(fieldsPanel, BorderLayout.CENTER);
        
        // Right side - photo and signature upload
        JPanel uploadsPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        uploadsPanel.setBackground(CARD_COLOR);
        
        // Photo upload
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
        
        photoField = new JTextField();
        photoField.setVisible(false);
        
        browseButton = createStyledButton("Upload Photo", new Color(52, 152, 219));
        browseButton.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
            int returnValue = fileChooser.showOpenDialog(null);
            if (returnValue == JFileChooser.APPROVE_OPTION) {
                File selectedFile = fileChooser.getSelectedFile();
                photoField.setText(selectedFile.getAbsolutePath());
                try {
                    BufferedImage image = ImageIO.read(selectedFile);
                    ImageIcon icon = new ImageIcon(image);
                    Image img = icon.getImage();
                    Image newimg = img.getScaledInstance(150, 150, Image.SCALE_SMOOTH);
                    ImageIcon newIcon = new ImageIcon(newimg);
                    photoArea.setIcon(newIcon);
                    photoArea.setText("");
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(null, "Error loading image.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        photoPanel.add(photoTitle, BorderLayout.NORTH);
        photoPanel.add(photoArea, BorderLayout.CENTER);
        photoPanel.add(browseButton, BorderLayout.SOUTH);
        
        // Signature upload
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
        
        signatureField = new JTextField();
        signatureField.setVisible(false);
        
        browseSignatureButton = createStyledButton("Upload Signature", new Color(142, 68, 173));
        browseSignatureButton.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
            int returnValue = fileChooser.showOpenDialog(null);
            if (returnValue == JFileChooser.APPROVE_OPTION) {
                File selectedFile = fileChooser.getSelectedFile();
                signatureField.setText(selectedFile.getAbsolutePath());
                try {
                    BufferedImage image = ImageIO.read(selectedFile);
                    ImageIcon icon = new ImageIcon(image);
                    Image img = icon.getImage();
                    Image newimg = img.getScaledInstance(150, 150, Image.SCALE_SMOOTH);
                    ImageIcon newIcon = new ImageIcon(newimg);
                    signatureArea.setIcon(newIcon);
                    signatureArea.setText("");
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(null, "Error loading signature image.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        signaturePanel.add(signatureTitle, BorderLayout.NORTH);
        signaturePanel.add(signatureArea, BorderLayout.CENTER);
        signaturePanel.add(browseSignatureButton, BorderLayout.SOUTH);
        
        uploadsPanel.add(photoPanel);
        uploadsPanel.add(signaturePanel);
        
        contentPanel.add(uploadsPanel, BorderLayout.EAST);
        
        section.add(contentPanel, BorderLayout.CENTER);
        return section;
    }
    
    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 20));
        buttonPanel.setBackground(BACKGROUND_COLOR);
        
        updateButton = createStyledButton("Update Admin", SUCCESS_COLOR);
        updateButton.setPreferredSize(new Dimension(150, 40));
        updateButton.setFont(new Font("Roboto", Font.BOLD, 15));
        
        cancelButton = createStyledButton("Cancel", DANGER_COLOR);
        cancelButton.setPreferredSize(new Dimension(150, 40));
        cancelButton.setFont(new Font("Roboto", Font.BOLD, 15));
        
        buttonPanel.add(updateButton);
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
                    field.transferFocus();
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
    
    private JComboBox<String> createComboBox(String[] items) {
        JComboBox<String> comboBox = new JComboBox<>(items);
        comboBox.setFont(ROBOTO_REGULAR);
        comboBox.setBackground(Color.WHITE);
        
        comboBox.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    comboBox.transferFocus();
                }
            }
        });
        
        return comboBox;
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
    
    private void loadAdminData(Admin admin) {
        currentAdmin = admin;
        
        // Build form if not already built
        if (formContainer.getComponentCount() == 0) {
            buildFormPanel();
        }
        
        // Non-editable fields
        adminIDField.setText(admin.getuserID());
        NIDField.setText(admin.getNID());
        dateOfBirthField.setText(admin.getDateOfBirth());
        bloodGroupField.setText(admin.getBloodGroup());
        fatherNIDField.setText(admin.getFatherNID());
        motherNIDField.setText(admin.getMotherNID());
        
        // Editable fields
        nameField.setText(admin.getName());
        emailField.setText(admin.getEmail());
        phoneNumberField.setText(admin.getPhoneNumber());
        countyField.setText(admin.getCounty());
        addressTextArea.setText(admin.getAddress());
        educationField.setText(admin.getEducation());
        specializationField.setText(admin.getSpecialization());
        fatherNameField.setText(admin.getFatherName());
        motherNameField.setText(admin.getMotherName());
        
        // Combo boxes
        genderComboBox.setSelectedItem(admin.getGender());
        maritalStatusComboBox.setSelectedItem(admin.getMaritalStatus());
        religionComboBox.setSelectedItem(admin.getReligion());
        joinAsComboBox.setSelectedItem(admin.getJoinAs());
        
        // Photo
        photoField.setText(admin.getPhoto());
        if (admin.getPhoto() != null && !admin.getPhoto().trim().isEmpty()) {
            try {
                File photoFile = new File(admin.getPhoto());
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
        
        // Signature
        signatureField.setText(admin.getSignature());
        if (admin.getSignature() != null && !admin.getSignature().trim().isEmpty()) {
            try {
                File sigFile = new File(admin.getSignature());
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
        currentAdmin = null;
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == searchButton) {
            String adminID = searchField.getText().trim();
            
            if (adminID.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Please enter an Admin ID",
                    "Input Required",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            AdminController controller = new AdminController();
            Admin admin = controller.searchAdmin(adminID);
            
            if (admin != null) {
                loadAdminData(admin);
            } else {
                JOptionPane.showMessageDialog(this,
                    "Admin not found with ID: " + adminID,
                    "Not Found",
                    JOptionPane.ERROR_MESSAGE);
                formContainer.setVisible(false);
            }
            
        } else if (e.getSource() == updateButton) {
            if (currentAdmin == null) {
                JOptionPane.showMessageDialog(this,
                    "Please search for an admin first",
                    "No Admin Selected",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // Validate required fields
            if (nameField.getText().trim().isEmpty() || 
                emailField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Please fill in all required fields (Name, Email)",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            try {
                // Update admin object with editable fields only
                currentAdmin.setName(nameField.getText().trim());
                currentAdmin.setEmail(emailField.getText().trim());
                currentAdmin.setPhoneNumber(phoneNumberField.getText().trim());
                currentAdmin.setCounty(countyField.getText().trim());
                currentAdmin.setAddress(addressTextArea.getText().trim());
                currentAdmin.setEducation(educationField.getText().trim());
                currentAdmin.setSpecialization(specializationField.getText().trim());
                currentAdmin.setFatherName(fatherNameField.getText().trim());
                currentAdmin.setMotherName(motherNameField.getText().trim());
                currentAdmin.setGender((String) genderComboBox.getSelectedItem());
                currentAdmin.setMaritalStatus((String) maritalStatusComboBox.getSelectedItem());
                currentAdmin.setReligion((String) religionComboBox.getSelectedItem());
                currentAdmin.setJoinAs((String) joinAsComboBox.getSelectedItem());
                currentAdmin.setPhoto(photoField.getText().trim());
                currentAdmin.setSignature(signatureField.getText().trim());
                
                // Update using controller
                AdminController controller = new AdminController();
                boolean success = controller.updateAdmin(currentAdmin);
                
                if (success) {
                    JOptionPane.showMessageDialog(this,
                        "Admin updated successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
                    clearForm();
                } else {
                    JOptionPane.showMessageDialog(this,
                        "Failed to update admin. Please try again.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                }
                
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                    "Error updating admin: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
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
        
        SwingUtilities.invokeLater(() -> new UpdateAdminGUI());
    }
}
