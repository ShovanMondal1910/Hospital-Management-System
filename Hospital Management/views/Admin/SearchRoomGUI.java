package views.Admin;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import controllers.RoomController;
import models.Room;

public class SearchRoomGUI extends JFrame implements ActionListener {
    
    private RoomController roomController;
    
    // Filter Components
    private JComboBox<String> roomTypeCombo;
    private JComboBox<String> statusCombo;
    private JComboBox<String> floorCombo;
    private JComboBox<String> hasACCombo;
    
    // Buttons
    private JButton searchButton, resetButton, backButton;
    
    // Table
    private JTable resultTable;
    private DefaultTableModel tableModel;
    
    // Colorful scheme
    private final Color PRIMARY_COLOR = new Color(142, 68, 173);      // Purple
    private final Color SECONDARY_COLOR = new Color(52, 152, 219);    // Blue
    private final Color SUCCESS_COLOR = new Color(46, 204, 113);      // Green
    private final Color WARNING_COLOR = new Color(241, 196, 15);      // Yellow
    private final Color DANGER_COLOR = new Color(231, 76, 60);        // Red
    private final Color INFO_COLOR = new Color(26, 188, 156);         // Teal
    private final Color BACKGROUND_COLOR = new Color(245, 246, 250);  // Light gray
    private final Color CARD_COLOR = Color.WHITE;
    
    public SearchRoomGUI() {
        super("Search Rooms - Advanced Filters");
        roomController = new RoomController();
        
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);  // Fullscreen by default
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.getContentPane().setBackground(BACKGROUND_COLOR);
        
        // Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Header
        mainPanel.add(createHeaderPanel(), BorderLayout.NORTH);
        
        // Filter Panel
        mainPanel.add(createFilterPanel(), BorderLayout.WEST);
        
        // Results Panel
        mainPanel.add(createResultsPanel(), BorderLayout.CENTER);
        
        // Button Panel
        mainPanel.add(createButtonPanel(), BorderLayout.SOUTH);
        
        this.add(mainPanel);
        this.setVisible(true);
        
        // Load all rooms initially
        loadAllRooms();
    }
    
    private JPanel createHeaderPanel() {
        JPanel header = new JPanel(new BorderLayout());
        // Gradient-like effect with purple
        header.setBackground(PRIMARY_COLOR);
        header.setBorder(new EmptyBorder(25, 30, 25, 30));
        
        JLabel titleLabel = new JLabel("🔍 Advanced Room Search");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(Color.WHITE);
        
        JLabel subtitleLabel = new JLabel("Filter rooms by any criteria - Type, Status, Floor, or AC availability");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        subtitleLabel.setForeground(new Color(255, 255, 255, 200));
        
        JPanel textPanel = new JPanel(new GridLayout(2, 1, 0, 8));
        textPanel.setBackground(PRIMARY_COLOR);
        textPanel.add(titleLabel);
        textPanel.add(subtitleLabel);
        
        header.add(textPanel, BorderLayout.WEST);
        
        return header;
    }
    
    private JPanel createFilterPanel() {
        JPanel filterPanel = new JPanel();
        filterPanel.setLayout(new BoxLayout(filterPanel, BoxLayout.Y_AXIS));
        filterPanel.setBackground(CARD_COLOR);
        filterPanel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(PRIMARY_COLOR, 2, true),
            new EmptyBorder(25, 25, 25, 25)
        ));
        filterPanel.setPreferredSize(new Dimension(320, 0));
        
        // Title with icon
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        titlePanel.setBackground(CARD_COLOR);
        JLabel filterTitle = new JLabel("🎯 Filter Options");
        filterTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        filterTitle.setForeground(PRIMARY_COLOR);
        titlePanel.add(filterTitle);
        titlePanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        titlePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        filterPanel.add(titlePanel);
        filterPanel.add(Box.createVerticalStrut(10));
        
        // Info label
        JLabel infoLabel = new JLabel("<html><i>Select any filter to search</i></html>");
        infoLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        infoLabel.setForeground(new Color(127, 140, 141));
        infoLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        filterPanel.add(infoLabel);
        filterPanel.add(Box.createVerticalStrut(20));
        
        // Room Type Filter
        filterPanel.add(createColoredFilterLabel("🏠 Room Type:", SECONDARY_COLOR));
        String[] roomTypes = {"All", "Single", "Double", "Suite", "ICU", "Emergency", "Operating", "Maternity"};
        roomTypeCombo = new JComboBox<>(roomTypes);
        roomTypeCombo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        roomTypeCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        filterPanel.add(roomTypeCombo);
        filterPanel.add(Box.createVerticalStrut(18));
        
        // Status Filter
        filterPanel.add(createColoredFilterLabel("📊 Status:", SUCCESS_COLOR));
        String[] statuses = {"All", "Available", "Occupied", "Maintenance", "Reserved", "Cleaning"};
        statusCombo = new JComboBox<>(statuses);
        statusCombo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        statusCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        filterPanel.add(statusCombo);
        filterPanel.add(Box.createVerticalStrut(18));
        
        // Floor Filter
        filterPanel.add(createColoredFilterLabel("🏢 Floor:", WARNING_COLOR));
        String[] floors = {"All", "Ground", "1st", "2nd", "3rd", "4th", "5th"};
        floorCombo = new JComboBox<>(floors);
        floorCombo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        floorCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        filterPanel.add(floorCombo);
        filterPanel.add(Box.createVerticalStrut(18));
        
        // AC Filter
        filterPanel.add(createColoredFilterLabel("❄️ Air Conditioning:", INFO_COLOR));
        String[] acOptions = {"All", "Yes", "No"};
        hasACCombo = new JComboBox<>(acOptions);
        hasACCombo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        hasACCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        filterPanel.add(hasACCombo);
        filterPanel.add(Box.createVerticalStrut(30));
        
        // Search Button
        searchButton = createStyledButton("🔍 Search Rooms", SUCCESS_COLOR);
        searchButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        searchButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        filterPanel.add(searchButton);
        filterPanel.add(Box.createVerticalStrut(12));
        
        // Reset Button
        resetButton = createStyledButton("🔄 Reset All Filters", DANGER_COLOR);
        resetButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        resetButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        filterPanel.add(resetButton);
        
        filterPanel.add(Box.createVerticalGlue());
        
        return filterPanel;
    }
    
    private JLabel createColoredFilterLabel(String text, Color color) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 15));
        label.setForeground(color);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }
    

    
    private JPanel createResultsPanel() {
        JPanel resultsPanel = new JPanel(new BorderLayout(12, 12));
        resultsPanel.setBackground(CARD_COLOR);
        resultsPanel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(SECONDARY_COLOR, 2, true),
            new EmptyBorder(25, 25, 25, 25)
        ));
        
        // Results Title with icon
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        titlePanel.setBackground(CARD_COLOR);
        JLabel resultsTitle = new JLabel("📋 Search Results");
        resultsTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        resultsTitle.setForeground(SECONDARY_COLOR);
        titlePanel.add(resultsTitle);
        resultsPanel.add(titlePanel, BorderLayout.NORTH);
        
        // Table
        String[] columns = {"Room No.", "Type", "Status", "Floor", "Beds", "Available", "Price/Day", "AC", "WiFi", "TV"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        resultTable = new JTable(tableModel);
        resultTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        resultTable.setRowHeight(35);
        resultTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        resultTable.getTableHeader().setBackground(PRIMARY_COLOR);
        resultTable.getTableHeader().setForeground(Color.WHITE);
        resultTable.getTableHeader().setPreferredSize(new Dimension(0, 40));
        resultTable.setSelectionBackground(new Color(155, 89, 182, 80));
        resultTable.setGridColor(new Color(220, 220, 220));
        resultTable.setShowGrid(true);
        
        JScrollPane scrollPane = new JScrollPane(resultTable);
        scrollPane.setBorder(new LineBorder(new Color(189, 195, 199), 1));
        resultsPanel.add(scrollPane, BorderLayout.CENTER);
        
        return resultsPanel;
    }
    
    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        buttonPanel.setBackground(BACKGROUND_COLOR);
        
        backButton = createStyledButton("← Back to Dashboard", new Color(52, 73, 94));
        backButton.setPreferredSize(new Dimension(220, 45));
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
        
        // Hover effect with smooth transition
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
    
    private void loadAllRooms() {
        List<Room> rooms = roomController.getAllRooms();
        displayRooms(rooms);
    }
    
    private void performSearch() {
        List<Room> allRooms = roomController.getAllRooms();
        List<Room> filteredRooms = new ArrayList<>();
        
        // Get selected filters
        String selectedType = (String) roomTypeCombo.getSelectedItem();
        String selectedStatus = (String) statusCombo.getSelectedItem();
        String selectedFloor = (String) floorCombo.getSelectedItem();
        String selectedAC = (String) hasACCombo.getSelectedItem();
        
        // Check if any filter is selected (not "All")
        boolean hasTypeFilter = selectedType != null && !selectedType.equals("All");
        boolean hasStatusFilter = selectedStatus != null && !selectedStatus.equals("All");
        boolean hasFloorFilter = selectedFloor != null && !selectedFloor.equals("All");
        boolean hasACFilter = selectedAC != null && !selectedAC.equals("All");
        
        // If no filters selected, show all rooms
        if (!hasTypeFilter && !hasStatusFilter && !hasFloorFilter && !hasACFilter) {
            displayRooms(allRooms);
            showResultMessage(allRooms.size(), "No filters applied - showing all rooms");
            return;
        }
        
        // OR logic: Add room if it matches ANY of the selected filters
        for (Room room : allRooms) {
            boolean matches = false;
            
            // Check room type
            if (hasTypeFilter && room.getRoomType().equalsIgnoreCase(selectedType)) {
                matches = true;
            }
            
            // Check status
            if (hasStatusFilter && room.getStatus().equalsIgnoreCase(selectedStatus)) {
                matches = true;
            }
            
            // Check floor
            if (hasFloorFilter && room.getFloor() != null && room.getFloor().equalsIgnoreCase(selectedFloor)) {
                matches = true;
            }
            
            // Check AC
            if (hasACFilter) {
                boolean hasAC = selectedAC.equals("Yes");
                if (room.hasAC() == hasAC) {
                    matches = true;
                }
            }
            
            // Add room if it matches any filter
            if (matches && !filteredRooms.contains(room)) {
                filteredRooms.add(room);
            }
        }
        
        displayRooms(filteredRooms);
        showResultMessage(filteredRooms.size(), "Rooms matching ANY selected filter");
    }
    
    private void showResultMessage(int count, String message) {
        String icon = count > 0 ? "✅" : "❌";
        String title = count > 0 ? "Search Complete" : "No Results";
        JOptionPane.showMessageDialog(this, 
            icon + " Found " + count + " room(s)\n" + message,
            title,
            count > 0 ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.WARNING_MESSAGE);
    }
    
    private void displayRooms(List<Room> rooms) {
        tableModel.setRowCount(0);
        
        for (Room room : rooms) {
            Object[] row = {
                room.getRoomNumber(),
                room.getRoomType(),
                room.getStatus(),
                room.getFloor() != null ? room.getFloor() : "N/A",
                room.getBedCapacity(),
                room.getAvailableBeds(),
                String.format("$%.2f", room.getPricePerDay()),
                room.hasAC() ? "✓" : "✗",
                room.hasWifi() ? "✓" : "✗",
                room.hasTV() ? "✓" : "✗"
            };
            tableModel.addRow(row);
        }
    }
    
    private void resetFilters() {
        roomTypeCombo.setSelectedIndex(0);
        statusCombo.setSelectedIndex(0);
        floorCombo.setSelectedIndex(0);
        hasACCombo.setSelectedIndex(0);
        loadAllRooms();
        JOptionPane.showMessageDialog(this, 
            "🔄 All filters have been reset!",
            "Filters Reset",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == searchButton) {
            performSearch();
        } else if (e.getSource() == resetButton) {
            resetFilters();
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
        
        SwingUtilities.invokeLater(() -> new SearchRoomGUI());
    }
}
