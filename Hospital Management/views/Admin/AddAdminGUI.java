package views.Admin;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.io.*;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.awt.event.*;
import java.util.Random;
import java.util.HashSet;
import controllers.AdminController;
import models.Admin;

public class AddAdminGUI extends JFrame implements ActionListener {

    private JTextField AdminIDField, nameField, dateOfBirthField, countyField, phoneNumberField, emailField;
    private JTextField fatherNameField, fatherNIDField, motherNameField, motherNIDField;
    private JTextField NIDField, educationField, specializationField;
    private JPasswordField passwordField;
    private JLabel photoArea, signatureArea;
    private JTextField photoField, signatureField;
    private JComboBox<String> genderComboBox, bloodGroupComboBox, maritalStatusComboBox, religionComboBox, JoinAsComboBox;
    private JTextArea addressTextArea;
    private JButton browseButton, browseSignatureButton, addAdminButton, cancelButton;
    
    // Modern color scheme
    private final Color PRIMARY_COLOR = new Color(41, 128, 185);
    private final Color SUCCESS_COLOR = new Color(46, 204, 113);
    private final Color DANGER_COLOR = new Color(231, 76, 60);
    private final Color BACKGROUND_COLOR = new Color(236, 240, 241);
    private final Color CARD_COLOR = Color.WHITE;
    private final Color TEXT_COLOR = new Color(44, 62, 80);
    private final Color LABEL_COLOR = new Color(52, 73, 94);
    
    // Roboto font
    private final Font ROBOTO_REGULAR = new Font("Roboto", Font.PLAIN, 14);
    private final Font ROBOTO_BOLD = new Font("Roboto", Font.BOLD, 16);
    private final Font ROBOTO_TITLE = new Font("Roboto", Font.BOLD, 26);
    private final Font ROBOTO_LABEL = new Font("Roboto", Font.PLAIN, 13);
    
    
    public AddAdminGUI() {
        super("Add New Admin");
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
        
        // Scrollable content
        JPanel contentPanel = new JPanel(new BorderLayout(20, 20));
        contentPanel.setBackground(BACKGROUND_COLOR);
        contentPanel.setBorder(new EmptyBorder(20, 30, 20, 30));
        
        // Form panel with sections
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBackground(BACKGROUND_COLOR);
        
        formPanel.add(createPersonalInfoSection());
        formPanel.add(Box.createVerticalStrut(20));
        formPanel.add(createContactSection());
        formPanel.add(Box.createVerticalStrut(20));
        formPanel.add(createFamilySection());
        formPanel.add(Box.createVerticalStrut(20));
        formPanel.add(createAccountSection());
        formPanel.add(Box.createVerticalStrut(20));
        formPanel.add(createButtonPanel());
        
        JScrollPane scrollPane = new JScrollPane(formPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        contentPanel.add(scrollPane, BorderLayout.CENTER);
        
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        this.add(mainPanel);
        
        // Generate unique Admin ID
        generateUniqueAdminID();
        
        this.setVisible(true);
    }
    
    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(PRIMARY_COLOR);
        header.setBorder(new EmptyBorder(25, 30, 25, 30));
        
        JPanel textPanel = new JPanel(new GridLayout(2, 1, 0, 5));
        textPanel.setBackground(PRIMARY_COLOR);
        
        JLabel titleLabel = new JLabel("Add New Admin");
        titleLabel.setFont(ROBOTO_TITLE);
        titleLabel.setForeground(Color.WHITE);
        
        JLabel subtitleLabel = new JLabel("Fill in the details to create a new admin account");
        subtitleLabel.setFont(ROBOTO_REGULAR);
        subtitleLabel.setForeground(new Color(255, 255, 255, 180));
        
        textPanel.add(titleLabel);
        textPanel.add(subtitleLabel);
        header.add(textPanel, BorderLayout.WEST);
        
        return header;
    }
    
    private JPanel createPersonalInfoSection() {
        JPanel section = createSection("Personal Information", "👤");
        JPanel fieldsPanel = new JPanel(new GridLayout(5, 4, 15, 15));
        fieldsPanel.setBackground(CARD_COLOR);
        fieldsPanel.setBorder(new EmptyBorder(10, 0, 0, 0));
        
        // Row 1
        fieldsPanel.add(createLabel("Admin ID *"));
        AdminIDField = createTextField();
        AdminIDField.setEditable(false);
        AdminIDField.setBackground(new Color(245, 245, 245));
        fieldsPanel.add(AdminIDField);

        
        fieldsPanel.add(createLabel("Full Name *"));
        nameField = createTextField();
        fieldsPanel.add(nameField);
        
        // Row 2
        fieldsPanel.add(createLabel("Date of Birth"));
        dateOfBirthField = createTextField();
        dateOfBirthField.setToolTipText("Format: DD/MM/YYYY");
        fieldsPanel.add(dateOfBirthField);
        
        fieldsPanel.add(createLabel("Gender"));
        genderComboBox = createComboBox(new String[]{"Male", "Female"});
        fieldsPanel.add(genderComboBox);
        
        // Row 3
        fieldsPanel.add(createLabel("Blood Group"));
        bloodGroupComboBox = createComboBox(new String[]{"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"});
        fieldsPanel.add(bloodGroupComboBox);
        
        fieldsPanel.add(createLabel("NID"));
        NIDField = createTextField();
        fieldsPanel.add(NIDField);
        
        // Row 4
        fieldsPanel.add(createLabel("Education"));
        educationField = createTextField();
        fieldsPanel.add(educationField);
        
        fieldsPanel.add(createLabel("Specialization"));
        specializationField = createTextField();
        fieldsPanel.add(specializationField);
        
        // Row 5
        fieldsPanel.add(createLabel("Marital Status"));
        maritalStatusComboBox = createComboBox(new String[]{"Single", "Married", "Divorced", "Widowed"});
        fieldsPanel.add(maritalStatusComboBox);
        
        fieldsPanel.add(createLabel("Religion"));
        religionComboBox = createComboBox(new String[]{"Hindu", "Islam", "Christian", "Buddhist", "Shikh"});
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
        
        // Add keyboard listener for Tab navigation (Enter creates new line in text area)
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
        
        // Add focus listener for border highlight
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
        
        fieldsPanel.add(createLabel("Father's Name"));
        fatherNameField = createTextField();
        fieldsPanel.add(fatherNameField);
        
        fieldsPanel.add(createLabel("Father's NID"));
        fatherNIDField = createTextField();
        fieldsPanel.add(fatherNIDField);
        
        fieldsPanel.add(createLabel("Mother's Name"));
        motherNameField = createTextField();
        fieldsPanel.add(motherNameField);
        
        fieldsPanel.add(createLabel("Mother's NID"));
        motherNIDField = createTextField();
        fieldsPanel.add(motherNIDField);
        
        section.add(fieldsPanel, BorderLayout.CENTER);
        return section;
    }
    
    private JPanel createAccountSection() {
        JPanel section = createSection("Account, Photo & Signature", "🔐");
        JPanel contentPanel = new JPanel(new BorderLayout(20, 0));
        contentPanel.setBackground(CARD_COLOR);
        contentPanel.setBorder(new EmptyBorder(10, 0, 0, 0));
        
        // Left side - account fields
        JPanel fieldsPanel = new JPanel(new GridLayout(2, 2, 15, 15));
        fieldsPanel.setBackground(CARD_COLOR);
        
        fieldsPanel.add(createLabel("Join As"));
        JoinAsComboBox = createComboBox(new String[]{"Office Administrator","HR Administrator","IT Administrator","Finance Administrator",
        "Executive Administrator / Personal Assistant","Facilities Administrator","Project Administrator","Sales Administrator","Marketing Administrator",
        "Legal Administrator","Compliance Administrator","Operations Administrator","Data Administrator","System Administrator","Network Administrator",
        "Database Administrator","Procurement Administrator","Training Administrator","Customer Service Administrator","Payroll Administrator","Security Administrator",
        "Event Administrator","Contract Administrator","Production Administrator","Logistics Administrator"});
        fieldsPanel.add(JoinAsComboBox);
        
        fieldsPanel.add(createLabel("Password *"));
        passwordField = new JPasswordField();
        passwordField.setFont(ROBOTO_REGULAR);
        passwordField.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 200), 1),
            new EmptyBorder(8, 10, 8, 10)
        ));
        
        // Add Enter key listener to move to next field
        passwordField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    passwordField.transferFocus();
                }
            }
        });
        
        // Add focus listener for border highlight
        passwordField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                passwordField.setBorder(BorderFactory.createCompoundBorder(
                    new LineBorder(PRIMARY_COLOR, 2),
                    new EmptyBorder(8, 10, 8, 10)
                ));
            }
            
            @Override
            public void focusLost(FocusEvent e) {
                passwordField.setBorder(BorderFactory.createCompoundBorder(
                    new LineBorder(new Color(200, 200, 200), 1),
                    new EmptyBorder(8, 10, 8, 10)
                ));
            }
        });
        
        fieldsPanel.add(passwordField);
        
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
        photoArea.setBackground(new Color(245, 245, 245));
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
        signatureArea.setBackground(new Color(245, 245, 245));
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
        
        addAdminButton = createStyledButton("Add Admin", SUCCESS_COLOR);
        addAdminButton.setPreferredSize(new Dimension(150, 40));
        addAdminButton.setFont(new Font("Roboto", Font.BOLD, 15));
        
        cancelButton = createStyledButton("Cancel", DANGER_COLOR);
        cancelButton.setPreferredSize(new Dimension(150, 40));
        cancelButton.setFont(new Font("Roboto", Font.BOLD, 15));
        
        buttonPanel.add(addAdminButton);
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
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20)); // Keep emoji font for icons
        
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
        
        // Add Enter key listener to move to next field
        field.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    field.transferFocus();
                }
            }
        });
        
        // Add mouse listener for visual feedback
        field.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                field.setBorder(BorderFactory.createCompoundBorder(
                    new LineBorder(PRIMARY_COLOR, 1),
                    new EmptyBorder(8, 10, 8, 10)
                ));
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                if (!field.isFocusOwner()) {
                    field.setBorder(BorderFactory.createCompoundBorder(
                        new LineBorder(new Color(200, 200, 200), 1),
                        new EmptyBorder(8, 10, 8, 10)
                    ));
                }
            }
        });
        
        // Add focus listener for border highlight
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
    
    private JComboBox<String> createComboBox(String[] items) {
        JComboBox<String> comboBox = new JComboBox<>(items);
        comboBox.setFont(ROBOTO_REGULAR);
        comboBox.setBackground(Color.WHITE);
        
        // Add keyboard listener for Enter key navigation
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
        
        // Add keyboard listener
        button.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER || e.getKeyCode() == KeyEvent.VK_SPACE) {
                    button.doClick();
                }
            }
        });
        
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
    
    
    private void generateUniqueAdminID() {
        try {
            File file = new File("controllers/data/Admin.txt");
            HashSet<Integer> existingIDs = new HashSet<>();
            
            // Read existing IDs
            if (file.exists()) {
                BufferedReader reader = new BufferedReader(new FileReader(file));
                String line;
                
                while ((line = reader.readLine()) != null) {
                    String[] data = line.split(",");
                    if (data.length > 0) {
                        String id = data[0].trim();
                        // Extract numeric part from A-XXXX format
                        if (id.startsWith("A-")) {
                            try {
                                int numericPart = Integer.parseInt(id.substring(2));
                                existingIDs.add(numericPart);
                            } catch (NumberFormatException e) {
                                // Skip invalid IDs
                            }
                        }
                    }
                }
                reader.close();
            }
            
            // Generate random unique ID (1000-9999 for 4 digits)
            Random random = new Random();
            int randomID;
            int attempts = 0;
            int maxAttempts = 1000;
            
            do {
                randomID = 1000 + random.nextInt(9000); // Generates 1000-9999
                attempts++;
                
                // Fallback if too many attempts (unlikely unless database is nearly full)
                if (attempts >= maxAttempts) {
                    // Find first available ID
                    for (int i = 1000; i <= 9999; i++) {
                        if (!existingIDs.contains(i)) {
                            randomID = i;
                            break;
                        }
                    }
                    break;
                }
            } while (existingIDs.contains(randomID));
            
            String generatedID = String.format("A-%04d", randomID);
            AdminIDField.setText(generatedID);
            
        } catch (IOException e) {
            // If file doesn't exist or error reading, generate random ID
            Random random = new Random();
            int randomID = 1000 + random.nextInt(9000);
            AdminIDField.setText(String.format("A-%04d", randomID));
        }
    }
    
    private void clearFields() {
        generateUniqueAdminID(); // Generate new ID instead of clearing
        nameField.setText("");
        dateOfBirthField.setText("");
        genderComboBox.setSelectedIndex(0);
        bloodGroupComboBox.setSelectedIndex(0);
        NIDField.setText("");
        educationField.setText("");
        specializationField.setText("");
        addressTextArea.setText("");
        countyField.setText("");
        phoneNumberField.setText("");
        emailField.setText("");
        fatherNameField.setText("");
        fatherNIDField.setText("");
        motherNameField.setText("");
        motherNIDField.setText("");
        maritalStatusComboBox.setSelectedIndex(0);
        religionComboBox.setSelectedIndex(0);
        JoinAsComboBox.setSelectedIndex(0);
        passwordField.setText("");
        photoField.setText("");
        signatureField.setText("");
        photoArea.setIcon(null);
        photoArea.setText("No Photo");
        signatureArea.setIcon(null);
        signatureArea.setText("No Signature");
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addAdminButton) {
            // Validate required fields
            if (AdminIDField.getText().trim().isEmpty() || 
                nameField.getText().trim().isEmpty() || 
                emailField.getText().trim().isEmpty() || 
                passwordField.getPassword().length == 0) {
                JOptionPane.showMessageDialog(this, 
                    "Please fill in all required fields (Admin ID, Name, Email, Password)", 
                    "Validation Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            try {
                // Create Admin object with all the form data
                Admin newAdmin = new Admin(
                    AdminIDField.getText().trim(),
                    nameField.getText().trim(),
                    dateOfBirthField.getText().trim(),
                    (String) genderComboBox.getSelectedItem(),
                    (String) bloodGroupComboBox.getSelectedItem(),
                    NIDField.getText().trim(),
                    educationField.getText().trim(),
                    specializationField.getText().trim(),
                    addressTextArea.getText().trim(),
                    countyField.getText().trim(),
                    phoneNumberField.getText().trim(),
                    emailField.getText().trim(),
                    fatherNameField.getText().trim(),
                    fatherNIDField.getText().trim(),
                    motherNameField.getText().trim(),
                    motherNIDField.getText().trim(),
                    (String) maritalStatusComboBox.getSelectedItem(),
                    (String) religionComboBox.getSelectedItem(),
                    (String) JoinAsComboBox.getSelectedItem(),
                    photoField.getText().trim(),
                    signatureField.getText().trim()
                );
                
                // Get password
                String password = new String(passwordField.getPassword());
                
                // Save admin using AdminController
                AdminController adminController = new AdminController();
                boolean success = adminController.insertAdmin(newAdmin, password);
                
                if (success) {
                    JOptionPane.showMessageDialog(this, 
                        "Admin added successfully!\nData saved to Admin.txt and Users.txt", 
                        "Success", 
                        JOptionPane.INFORMATION_MESSAGE);
                    clearFields();
                } else {
                    JOptionPane.showMessageDialog(this, 
                        "Failed to add admin. Admin ID may already exist.", 
                        "Error", 
                        JOptionPane.ERROR_MESSAGE);
                }
                
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, 
                    "Error adding admin: " + ex.getMessage(), 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
            
        } else if (e.getSource() == cancelButton) {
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
        SwingUtilities.invokeLater(() -> new AddAdminGUI());
    }
}