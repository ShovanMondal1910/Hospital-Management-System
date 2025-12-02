package views.Admin;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.util.List;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import controllers.EmployeeController;
import models.Employee;

public class ViewAllEmployeesGUI extends JFrame implements ActionListener {
    
    private JTable employeeTable;
    private DefaultTableModel tableModel;
    private JButton backButton, refreshButton, viewDetailsButton;
    private JTextField searchField;
    private JLabel totalCountLabel;
    
    // Modern color scheme
    private final Color PRIMARY_COLOR = new Color(41, 128, 185);
    private final Color SUCCESS_COLOR = new Color(46, 204, 113);
    private final Color DANGER_COLOR = new Color(231, 76, 60);
    private final Color BACKGROUND_COLOR = new Color(236, 240, 241);
    private final Color CARD_COLOR = Color.WHITE;
    private final Color TEXT_COLOR = new Color(44, 62, 80);
    //private final Color LABEL_COLOR = new Color(52, 73, 94);
    
    // Roboto font
    private final Font ROBOTO_REGULAR = new Font("Roboto", Font.PLAIN, 14);
    private final Font ROBOTO_BOLD = new Font("Roboto", Font.BOLD, 16);
    private final Font ROBOTO_TITLE = new Font("Roboto", Font.BOLD, 26);
    
    private List<Employee> allEmployees;
    
    public ViewAllEmployeesGUI() {
        super("View All Employees");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setSize(1400, 850);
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
        
        // Top controls (search and stats)
        JPanel controlsPanel = createControlsPanel();
        contentPanel.add(controlsPanel, BorderLayout.NORTH);
        
        // Table panel
        JPanel tablePanel = createTablePanel();
        contentPanel.add(tablePanel, BorderLayout.CENTER);
        
        // Bottom buttons
        JPanel bottomPanel = createBottomPanel();
        contentPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        this.add(mainPanel);
        
        // Load data
        loadEmployeeData();
        
        this.setVisible(true);
    }
    
    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(PRIMARY_COLOR);
        header.setBorder(new EmptyBorder(25, 30, 25, 30));
        
        JPanel textPanel = new JPanel(new GridLayout(2, 1, 0, 5));
        textPanel.setBackground(PRIMARY_COLOR);
        
        JLabel titleLabel = new JLabel("All Employees");
        titleLabel.setFont(ROBOTO_TITLE);
        titleLabel.setForeground(Color.WHITE);
        
        JLabel subtitleLabel = new JLabel("View and manage all employee records");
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
    
    private JPanel createControlsPanel() {
        JPanel panel = new JPanel(new BorderLayout(15, 0));
        panel.setBackground(CARD_COLOR);
        panel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(220, 220, 220), 1),
            new EmptyBorder(15, 20, 15, 20)
        ));
        
        // Left side - search
        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        leftPanel.setBackground(CARD_COLOR);
        
        JLabel searchIcon = new JLabel("🔍");
        searchIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
        
        JLabel searchLabel = new JLabel("Search:");
        searchLabel.setFont(ROBOTO_BOLD);
        searchLabel.setForeground(TEXT_COLOR);
        
        searchField = new JTextField(25);
        searchField.setFont(ROBOTO_REGULAR);
        searchField.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 200), 1),
            new EmptyBorder(8, 10, 8, 10)
        ));
        searchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                filterTable(searchField.getText());
            }
        });
        
        leftPanel.add(searchIcon);
        leftPanel.add(searchLabel);
        leftPanel.add(searchField);
        
        // Right side - stats and refresh
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        rightPanel.setBackground(CARD_COLOR);
        
        totalCountLabel = new JLabel("Total: 0");
        totalCountLabel.setFont(new Font("Roboto", Font.BOLD, 15));
        totalCountLabel.setForeground(PRIMARY_COLOR);
        
        refreshButton = createStyledButton("🔄 Refresh", SUCCESS_COLOR);
        refreshButton.setPreferredSize(new Dimension(120, 35));
        
        rightPanel.add(totalCountLabel);
        rightPanel.add(refreshButton);
        
        panel.add(leftPanel, BorderLayout.WEST);
        panel.add(rightPanel, BorderLayout.EAST);
        
        return panel;
    }
    
    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(CARD_COLOR);
        panel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(220, 220, 220), 1),
            new EmptyBorder(15, 15, 15, 15)
        ));
        
        // Table columns: Photo, ID, Name, NID, Specialization, Email, Phone Number, Join As
        String[] columnNames = {"Photo", "Employee ID", "Name", "NID", "Specialization", "Email", "Phone Number", "Join As"};
        
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table read-only
            }
            
            @Override
            public Class<?> getColumnClass(int column) {
                if (column == 0) {
                    return ImageIcon.class; // Photo column
                }
                return String.class;
            }
        };
        
        employeeTable = new JTable(tableModel);
        employeeTable.setFont(ROBOTO_REGULAR);
        employeeTable.setRowHeight(80);
        employeeTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        employeeTable.setShowGrid(true);
        employeeTable.setGridColor(new Color(230, 230, 230));
        employeeTable.getTableHeader().setFont(ROBOTO_BOLD);
        employeeTable.getTableHeader().setBackground(new Color(52, 73, 94));
        employeeTable.getTableHeader().setForeground(Color.WHITE);
        employeeTable.getTableHeader().setPreferredSize(new Dimension(0, 45));
        
        // Set column widths
        employeeTable.getColumnModel().getColumn(0).setPreferredWidth(80);  // Photo
        employeeTable.getColumnModel().getColumn(1).setPreferredWidth(100); // ID
        employeeTable.getColumnModel().getColumn(2).setPreferredWidth(180); // Name
        employeeTable.getColumnModel().getColumn(3).setPreferredWidth(120); // NID
        employeeTable.getColumnModel().getColumn(4).setPreferredWidth(150); // Specialization
        employeeTable.getColumnModel().getColumn(5).setPreferredWidth(200); // Email
        employeeTable.getColumnModel().getColumn(6).setPreferredWidth(130); // Phone
        employeeTable.getColumnModel().getColumn(7).setPreferredWidth(100); // Join As
        
        // Center align photo column
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        employeeTable.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        employeeTable.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
        employeeTable.getColumnModel().getColumn(7).setCellRenderer(centerRenderer);
        
        // Add alternating row colors
        employeeTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                
                if (isSelected) {
                    c.setBackground(new Color(52, 152, 219, 100));
                    c.setForeground(TEXT_COLOR);
                } else {
                    if (row % 2 == 0) {
                        c.setBackground(Color.WHITE);
                    } else {
                        c.setBackground(new Color(248, 249, 250));
                    }
                    c.setForeground(TEXT_COLOR);
                }
                
                if (column == 0 || column == 1 || column == 7) {
                    ((JLabel) c).setHorizontalAlignment(JLabel.CENTER);
                }
                
                return c;
            }
        });
        
        // Custom renderer for photo column
        employeeTable.getColumnModel().getColumn(0).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                if (value instanceof ImageIcon) {
                    setIcon((ImageIcon) value);
                    setText("");
                } else {
                    setIcon(null);
                    setText("No Photo");
                }
                setHorizontalAlignment(JLabel.CENTER);
                
                if (isSelected) {
                    setBackground(new Color(52, 152, 219, 100));
                } else {
                    if (row % 2 == 0) {
                        setBackground(Color.WHITE);
                    } else {
                        setBackground(new Color(248, 249, 250));
                    }
                }
                
                return this;
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(employeeTable);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createBottomPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        panel.setBackground(BACKGROUND_COLOR);
        
        viewDetailsButton = createStyledButton("View Selected Details", PRIMARY_COLOR);
        viewDetailsButton.setPreferredSize(new Dimension(180, 40));
        viewDetailsButton.setFont(new Font("Roboto", Font.BOLD, 14));
        
        panel.add(viewDetailsButton);
        
        return panel;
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
    
    private void loadEmployeeData() {
        EmployeeController controller = new EmployeeController();
        allEmployees = controller.getAllEmployees();
        
        tableModel.setRowCount(0); // Clear existing data
        
        for (Employee employee : allEmployees) {
            Object[] rowData = new Object[8];
            
            // Photo
            ImageIcon photoIcon = loadPhoto(employee.getPhoto());
            rowData[0] = photoIcon;
            
            // Data
            rowData[1] = employee.getuserID();
            rowData[2] = employee.getName();
            rowData[3] = employee.getNID() != null && !employee.getNID().isEmpty() ? employee.getNID() : "N/A";
            rowData[4] = employee.getSpecialization() != null && !employee.getSpecialization().isEmpty() ? employee.getSpecialization() : "N/A";
            rowData[5] = employee.getEmail();
            rowData[6] = employee.getPhoneNumber() != null && !employee.getPhoneNumber().isEmpty() ? employee.getPhoneNumber() : "N/A";
            rowData[7] = employee.getJoinAs();
            
            tableModel.addRow(rowData);
        }
        
        updateTotalCount();
    }
    
    private ImageIcon loadPhoto(String photoPath) {
        if (photoPath != null && !photoPath.trim().isEmpty()) {
            try {
                File photoFile = new File(photoPath);
                if (photoFile.exists()) {
                    BufferedImage image = ImageIO.read(photoFile);
                    Image scaledImage = image.getScaledInstance(60, 70, Image.SCALE_SMOOTH);
                    return new ImageIcon(scaledImage);
                }
            } catch (Exception e) {
                // Return null if photo can't be loaded
            }
        }
        return null;
    }
    
    private void filterTable(String searchText) {
        tableModel.setRowCount(0);
        
        String lowerSearch = searchText.toLowerCase().trim();
        
        for (Employee employee : allEmployees) {
            boolean matches = lowerSearch.isEmpty() ||
                employee.getuserID().toLowerCase().contains(lowerSearch) ||
                employee.getName().toLowerCase().contains(lowerSearch) ||
                (employee.getNID() != null && employee.getNID().toLowerCase().contains(lowerSearch)) ||
                (employee.getEmail() != null && employee.getEmail().toLowerCase().contains(lowerSearch)) ||
                (employee.getPhoneNumber() != null && employee.getPhoneNumber().toLowerCase().contains(lowerSearch)) ||
                (employee.getSpecialization() != null && employee.getSpecialization().toLowerCase().contains(lowerSearch)) ||
                (employee.getJoinAs() != null && employee.getJoinAs().toLowerCase().contains(lowerSearch));
            
            if (matches) {
                Object[] rowData = new Object[8];
                
                ImageIcon photoIcon = loadPhoto(employee.getPhoto());
                rowData[0] = photoIcon;
                rowData[1] = employee.getuserID();
                rowData[2] = employee.getName();
                rowData[3] = employee.getNID() != null && !employee.getNID().isEmpty() ? employee.getNID() : "N/A";
                rowData[4] = employee.getSpecialization() != null && !employee.getSpecialization().isEmpty() ? employee.getSpecialization() : "N/A";
                rowData[5] = employee.getEmail();
                rowData[6] = employee.getPhoneNumber() != null && !employee.getPhoneNumber().isEmpty() ? employee.getPhoneNumber() : "N/A";
                rowData[7] = employee.getJoinAs();
                
                tableModel.addRow(rowData);
            }
        }
        
        updateTotalCount();
    }
    
    private void updateTotalCount() {
        totalCountLabel.setText("Total: " + tableModel.getRowCount() + " / " + allEmployees.size());
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == backButton) {
            dispose();
            new AdminGUI();
            
        } else if (e.getSource() == refreshButton) {
            searchField.setText("");
            loadEmployeeData();
            JOptionPane.showMessageDialog(this,
                "Data refreshed successfully!",
                "Refresh Complete",
                JOptionPane.INFORMATION_MESSAGE);
            
        } else if (e.getSource() == viewDetailsButton) {
            int selectedRow = employeeTable.getSelectedRow();
            
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this,
                    "Please select an employee from the table",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // Open SearchEmployeeGUI with the selected employee
            dispose();
            new SearchEmployeeGUI();
        }
    }
    
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> new ViewAllEmployeesGUI());
    }
}
