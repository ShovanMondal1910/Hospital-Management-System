package views.Admin;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import controllers.EmployeeController;
import models.Employee;

public class SearchEmployeeGUI extends JFrame implements ActionListener {
    
    private JTextField searchField;
    private JButton searchButton, backButton, clearButton;
    private JPanel panel, resultPanel;
    private JScrollPane scrollPane;
    
    // Display components
    private JLabel photoArea, signatureArea;
    private JLabel nameValueLabel, idValueLabel, dobValueLabel, genderValueLabel, bloodGroupValueLabel, nidValueLabel;
    private JLabel educationValueLabel, specializationValueLabel, emailValueLabel, phoneValueLabel, countyValueLabel;
    private JLabel fatherNameValueLabel, fatherNIDValueLabel, motherNameValueLabel, motherNIDValueLabel;
    private JLabel maritalStatusValueLabel, religionValueLabel, joinAsValueLabel, addressValueLabel;
    
    // Modern color scheme
    private final Color PRIMARY_COLOR = new Color(41, 128, 185);
    private final Color SUCCESS_COLOR = new Color(46, 204, 113);
    private final Color DANGER_COLOR = new Color(231, 76, 60);
    private final Color BACKGROUND_COLOR = new Color(236, 240, 241);
    private final Color CARD_COLOR = Color.WHITE;
    private final Color TEXT_COLOR = new Color(44, 62, 80);
    private final Color LABEL_COLOR = new Color(127, 140, 141);
    
    public SearchEmployeeGUI() {
        super("Search Employee");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setSize(1100, 900);
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout());
        this.getContentPane().setBackground(BACKGROUND_COLOR);
        
        this.panel = new JPanel();
        this.panel.setLayout(null);
        this.panel.setBackground(BACKGROUND_COLOR);
        
        // Add component listener to handle resizing
        this.addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentResized(java.awt.event.ComponentEvent evt) {
                adjustLayout();
            }
        });
        
        createComponents();
        adjustLayout();
        
        this.add(panel, BorderLayout.CENTER);
        this.setVisible(true);
    }
    
    private void createComponents() {
        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setName("headerPanel");
        headerPanel.setLayout(null);
        headerPanel.setBackground(PRIMARY_COLOR);
        this.panel.add(headerPanel);
        
        JLabel titleLabel = new JLabel("Search Employee");
        titleLabel.setName("titleLabel");
        titleLabel.setFont(new Font("Roboto", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        
        JLabel subtitleLabel = new JLabel("Enter Employee ID to search for employee details");
        subtitleLabel.setName("subtitleLabel");
        subtitleLabel.setFont(new Font("Roboto", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(255, 255, 255, 180));
        headerPanel.add(subtitleLabel);
        
        backButton = createStyledButton("← Back", DANGER_COLOR);
        backButton.setName("backButton");
        headerPanel.add(backButton);
        
        // Search Panel
        JPanel searchPanel = new JPanel();
        searchPanel.setName("searchPanel");
        searchPanel.setLayout(null);
        searchPanel.setBackground(CARD_COLOR);
        searchPanel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(220, 220, 220), 1),
            new EmptyBorder(15, 20, 15, 20)
        ));
        this.panel.add(searchPanel);
        
        JLabel searchIconLabel = new JLabel("🔍");
        searchIconLabel.setBounds(10, 20, 30, 30);
        searchIconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
        searchPanel.add(searchIconLabel);
        
        JLabel searchLabel = new JLabel("Employee ID:");
        searchLabel.setBounds(50, 20, 120, 30);
        searchLabel.setFont(new Font("Roboto", Font.BOLD, 15));
        searchLabel.setForeground(TEXT_COLOR);
        searchPanel.add(searchLabel);
        
        searchField = new JTextField();
        searchField.setBounds(170, 18, 280, 35);
        searchField.setFont(new Font("Roboto", Font.PLAIN, 15));
        searchField.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 200), 1),
            new EmptyBorder(5, 10, 5, 10)
        ));
        searchPanel.add(searchField);
        
        searchButton = createStyledButton("Search", SUCCESS_COLOR);
        searchButton.setBounds(470, 18, 120, 35);
        searchButton.setFont(new Font("Roboto", Font.BOLD, 14));
        searchPanel.add(searchButton);
        
        clearButton = createStyledButton("Clear", new Color(149, 165, 166));
        clearButton.setBounds(600, 18, 120, 35);
        clearButton.setFont(new Font("Roboto", Font.BOLD, 14));
        searchPanel.add(clearButton);
        
        // Result Panel (scrollable)
        resultPanel = new JPanel();
        resultPanel.setLayout(null);
        resultPanel.setBackground(BACKGROUND_COLOR);
        resultPanel.setPreferredSize(new Dimension(1020, 1200));
        
        scrollPane = new JScrollPane(resultPanel);
        scrollPane.setName("scrollPane");
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        this.panel.add(scrollPane);
        
        // Initially hide result panel content
        initializeResultComponents();
    }
    
    private void adjustLayout() {
        int width = this.getWidth();
        int height = this.getHeight();
        
        // Adjust panel size
        panel.setBounds(0, 0, width, height);
        
        // Find and adjust header panel
        for (Component comp : panel.getComponents()) {
            if ("headerPanel".equals(comp.getName())) {
                comp.setBounds(0, 0, width, 100);
                JPanel headerPanel = (JPanel) comp;
                
                // Adjust header components
                for (Component headerComp : headerPanel.getComponents()) {
                    if ("titleLabel".equals(headerComp.getName())) {
                        headerComp.setBounds(30, 20, 300, 35);
                    } else if ("subtitleLabel".equals(headerComp.getName())) {
                        headerComp.setBounds(30, 55, 450, 20);
                    } else if ("backButton".equals(headerComp.getName())) {
                        headerComp.setBounds(width - 150, 30, 120, 40);
                    }
                }
            } else if ("searchPanel".equals(comp.getName())) {
                int panelWidth = width - 60;
                comp.setBounds(30, 120, panelWidth, 80);
            } else if ("scrollPane".equals(comp.getName())) {
                int scrollWidth = width - 60;
                int scrollHeight = height - 240;
                comp.setBounds(30, 220, scrollWidth, scrollHeight);
                
                // Adjust result panel width
                if (resultPanel != null) {
                    resultPanel.setPreferredSize(new Dimension(scrollWidth - 20, 1200));
                    
                    // Adjust card width in result panel
                    for (Component resultComp : resultPanel.getComponents()) {
                        if (resultComp instanceof JPanel) {
                            resultComp.setBounds(10, 10, scrollWidth - 40, 1180);
                        }
                    }
                }
            }
        }
        
        panel.revalidate();
        panel.repaint();
    }
    
    private void initializeResultComponents() {
        resultPanel.removeAll();
        
        // Main card
        JPanel card = new JPanel();
        card.setLayout(null);
        card.setBounds(10, 10, 1000, 1180);
        card.setBackground(CARD_COLOR);
        card.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(220, 220, 220), 1),
            new EmptyBorder(20, 20, 20, 20)
        ));
        resultPanel.add(card);
        
        // Photo section
        JLabel photoTitleLabel = new JLabel("Profile Photo");
        photoTitleLabel.setBounds(30, 20, 150, 20);
        photoTitleLabel.setFont(new Font("Roboto", Font.BOLD, 13));
        photoTitleLabel.setForeground(LABEL_COLOR);
        photoTitleLabel.setHorizontalAlignment(JLabel.CENTER);
        card.add(photoTitleLabel);
        
        photoArea = new JLabel("No Photo");
        photoArea.setBounds(30, 45, 150, 180);
        photoArea.setBackground(new Color(245, 245, 245));
        photoArea.setBorder(new LineBorder(new Color(200, 200, 200), 2));
        photoArea.setHorizontalAlignment(JLabel.CENTER);
        photoArea.setVerticalAlignment(JLabel.CENTER);
        photoArea.setOpaque(true);
        photoArea.setFont(new Font("Roboto", Font.PLAIN, 12));
        photoArea.setForeground(LABEL_COLOR);
        card.add(photoArea);
        
        // Signature section
        JLabel signatureTitleLabel = new JLabel("Signature");
        signatureTitleLabel.setBounds(30, 240, 150, 20);
        signatureTitleLabel.setFont(new Font("Roboto", Font.BOLD, 13));
        signatureTitleLabel.setForeground(LABEL_COLOR);
        signatureTitleLabel.setHorizontalAlignment(JLabel.CENTER);
        card.add(signatureTitleLabel);
        
        signatureArea = new JLabel("No Signature");
        signatureArea.setBounds(30, 265, 150, 100);
        signatureArea.setBackground(new Color(250, 250, 250));
        signatureArea.setBorder(new LineBorder(new Color(220, 220, 220), 1));
        signatureArea.setHorizontalAlignment(JLabel.CENTER);
        signatureArea.setVerticalAlignment(JLabel.CENTER);
        signatureArea.setOpaque(true);
        signatureArea.setFont(new Font("Roboto", Font.PLAIN, 11));
        signatureArea.setForeground(LABEL_COLOR);
        card.add(signatureArea);
        
        // Name and ID (prominent display)
        nameValueLabel = new JLabel("");
        nameValueLabel.setBounds(220, 30, 500, 35);
        nameValueLabel.setFont(new Font("Roboto", Font.BOLD, 26));
        nameValueLabel.setForeground(TEXT_COLOR);
        card.add(nameValueLabel);
        
        idValueLabel = new JLabel("");
        idValueLabel.setBounds(220, 70, 300, 25);
        idValueLabel.setFont(new Font("Roboto", Font.PLAIN, 16));
        idValueLabel.setForeground(PRIMARY_COLOR);
        card.add(idValueLabel);
        
        joinAsValueLabel = new JLabel("");
        joinAsValueLabel.setBounds(220, 100, 300, 25);
        joinAsValueLabel.setFont(new Font("Roboto", Font.BOLD, 15));
        joinAsValueLabel.setForeground(SUCCESS_COLOR);
        card.add(joinAsValueLabel);
        
        // Personal Information Section
        createSectionHeader(card, "Personal Information", 220, 140);
        
        int yPos = 180;
        dobValueLabel = createInfoRow(card, "Date of Birth:", 220, yPos);
        genderValueLabel = createInfoRow(card, "Gender:", 520, yPos);
        
        yPos += 35;
        bloodGroupValueLabel = createInfoRow(card, "Blood Group:", 220, yPos);
        nidValueLabel = createInfoRow(card, "NID:", 520, yPos);
        
        yPos += 35;
        educationValueLabel = createInfoRow(card, "Education:", 220, yPos);
        specializationValueLabel = createInfoRow(card, "Specialization:", 520, yPos);
        
        yPos += 35;
        maritalStatusValueLabel = createInfoRow(card, "Marital Status:", 220, yPos);
        religionValueLabel = createInfoRow(card, "Religion:", 520, yPos);
        
        // Contact Information Section
        yPos += 60;
        createSectionHeader(card, "Contact Information", 220, yPos);
        
        yPos += 40;
        emailValueLabel = createInfoRow(card, "Email:", 220, yPos);
        phoneValueLabel = createInfoRow(card, "Phone Number:", 520, yPos);
        
        yPos += 35;
        countyValueLabel = createInfoRow(card, "County:", 220, yPos);
        
        yPos += 35;
        JLabel addressLabel = new JLabel("Address:");
        addressLabel.setBounds(220, yPos, 120, 20);
        addressLabel.setFont(new Font("Roboto", Font.BOLD, 13));
        addressLabel.setForeground(LABEL_COLOR);
        card.add(addressLabel);
        
        addressValueLabel = new JLabel("");
        addressValueLabel.setBounds(340, yPos, 620, 60);
        addressValueLabel.setFont(new Font("Roboto", Font.PLAIN, 13));
        addressValueLabel.setForeground(TEXT_COLOR);
        addressValueLabel.setVerticalAlignment(JLabel.TOP);
        addressValueLabel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(230, 230, 230), 1),
            new EmptyBorder(5, 8, 5, 8)
        ));
        addressValueLabel.setOpaque(true);
        addressValueLabel.setBackground(new Color(250, 250, 250));
        card.add(addressValueLabel);
        
        // Family Information Section
        yPos += 85;
        createSectionHeader(card, "Family Information", 220, yPos);
        
        yPos += 40;
        fatherNameValueLabel = createInfoRow(card, "Father's Name:", 220, yPos);
        fatherNIDValueLabel = createInfoRow(card, "Father's NID:", 520, yPos);
        
        yPos += 35;
        motherNameValueLabel = createInfoRow(card, "Mother's Name:", 220, yPos);
        motherNIDValueLabel = createInfoRow(card, "Mother's NID:", 520, yPos);
    }
    
    private void createSectionHeader(JPanel parent, String title, int x, int y) {
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(null);
        headerPanel.setBounds(x, y, 740, 30);
        headerPanel.setBackground(new Color(248, 249, 250));
        headerPanel.setBorder(new MatteBorder(0, 0, 2, 0, PRIMARY_COLOR));
        parent.add(headerPanel);
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setBounds(10, 5, 400, 20);
        titleLabel.setFont(new Font("Roboto", Font.BOLD, 16));
        titleLabel.setForeground(PRIMARY_COLOR);
        headerPanel.add(titleLabel);
    }
    
    private JLabel createInfoRow(JPanel parent, String labelText, int x, int y) {
        JLabel label = new JLabel(labelText);
        label.setBounds(x, y, 120, 20);
        label.setFont(new Font("Roboto", Font.BOLD, 13));
        label.setForeground(LABEL_COLOR);
        parent.add(label);
        
        JLabel valueLabel = new JLabel("");
        valueLabel.setBounds(x + 120, y, 180, 20);
        valueLabel.setFont(new Font("Roboto", Font.PLAIN, 13));
        valueLabel.setForeground(TEXT_COLOR);
        parent.add(valueLabel);
        
        return valueLabel;
    }
    
    private void displayEmployeeDetails(Employee employee) {
        // Reinitialize to ensure clean display
        initializeResultComponents();
        
        // Load photo
        if (employee.getPhoto() != null && !employee.getPhoto().trim().isEmpty()) {
            try {
                File photoFile = new File(employee.getPhoto());
                if (photoFile.exists()) {
                    BufferedImage image = ImageIO.read(photoFile);
                    ImageIcon icon = new ImageIcon(image);
                    Image img = icon.getImage().getScaledInstance(150, 180, Image.SCALE_SMOOTH);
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
                    Image img = icon.getImage().getScaledInstance(150, 100, Image.SCALE_SMOOTH);
                    signatureArea.setIcon(new ImageIcon(img));
                    signatureArea.setText("");
                }
            } catch (Exception e) {
                signatureArea.setText("No Signature");
            }
        }
        
        // Fill in all data (all labels are uneditable by default)
        nameValueLabel.setText(employee.getName());
        idValueLabel.setText("ID: " + employee.getuserID());
        joinAsValueLabel.setText("Role: " + employee.getJoinAs());
        dobValueLabel.setText(getValueOrNA(employee.getDateOfBirth()));
        genderValueLabel.setText(getValueOrNA(employee.getGender()));
        bloodGroupValueLabel.setText(getValueOrNA(employee.getBloodGroup()));
        nidValueLabel.setText(getValueOrNA(employee.getNID()));
        educationValueLabel.setText(getValueOrNA(employee.getEducation()));
        specializationValueLabel.setText(getValueOrNA(employee.getSpecialization()));
        maritalStatusValueLabel.setText(getValueOrNA(employee.getMaritalStatus()));
        religionValueLabel.setText(getValueOrNA(employee.getReligion()));
        emailValueLabel.setText(getValueOrNA(employee.getEmail()));
        phoneValueLabel.setText(getValueOrNA(employee.getPhoneNumber()));
        countyValueLabel.setText(getValueOrNA(employee.getCounty()));
        
        // Handle address with HTML for wrapping
        String address = getValueOrNA(employee.getAddress());
        addressValueLabel.setText("<html>" + address.replace("\n", "<br>") + "</html>");
        
        fatherNameValueLabel.setText(getValueOrNA(employee.getFatherName()));
        fatherNIDValueLabel.setText(getValueOrNA(employee.getFatherNID()));
        motherNameValueLabel.setText(getValueOrNA(employee.getMotherName()));
        motherNIDValueLabel.setText(getValueOrNA(employee.getMotherNID()));
        
        resultPanel.revalidate();
        resultPanel.repaint();
    }
    
    private String getValueOrNA(String value) {
        return (value != null && !value.trim().isEmpty()) ? value : "N/A";
    }
    
    private void clearDisplay() {
        searchField.setText("");
        initializeResultComponents();
        resultPanel.revalidate();
        resultPanel.repaint();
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
                displayEmployeeDetails(employee);
            } else {
                JOptionPane.showMessageDialog(this,
                    "Employee not found with ID: " + employeeID,
                    "Not Found",
                    JOptionPane.ERROR_MESSAGE);
                clearDisplay();
            }
            
        } else if (e.getSource() == clearButton) {
            clearDisplay();
            searchField.requestFocus();
            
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
        
        SwingUtilities.invokeLater(() -> new SearchEmployeeGUI());
    }
}
