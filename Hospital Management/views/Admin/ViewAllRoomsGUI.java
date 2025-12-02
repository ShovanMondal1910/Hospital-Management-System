package views.Admin;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.DefaultTableCellRenderer;
import models.Room;
import controllers.RoomController;
import java.util.List;

/**
 * Modern Full-Screen View All Rooms GUI
 * Displays all rooms with basic information in a table
 */
public class ViewAllRoomsGUI extends JFrame implements ActionListener {
    
    // Controllers
    private RoomController roomController;
    
    // Main Components
    private JPanel mainPanel;
    private JTable roomTable;
    private DefaultTableModel tableModel;
    private JScrollPane tableScrollPane;
    
    // Buttons
    private JButton refreshButton, backButton, exportButton;
    
    // Filter Components
    private JComboBox<String> filterTypeCombo, filterStatusCombo;
    private JButton applyFilterButton, clearFilterButton;
    
    // Statistics Panel
    private JLabel totalRoomsLabel, availableRoomsLabel, occupiedRoomsLabel;
    private JLabel occupancyRateLabel, avgPriceLabel;
    
    // Colors - Blue theme for View
    private final Color PRIMARY_COLOR = new Color(41, 128, 185);  // Blue
    private final Color BACKGROUND_COLOR = new Color(236, 240, 241);
    private final Color PANEL_COLOR = Color.WHITE;
    private final Color TABLE_HEADER_COLOR = new Color(52, 73, 94);
    private final Color SUCCESS_COLOR = new Color(46, 204, 113);
    private final Color WARNING_COLOR = new Color(243, 156, 18);
    
    // Table columns
    private final String[] COLUMN_NAMES = {
        "Room No.", "Type", "Status", "Price/Day", "Capacity", 
        "Occupied", "Available", "Floor", "Wing", "Size (m²)", "View"
    };
    
    public ViewAllRoomsGUI() {
        super("Hospital Room Management - View All Rooms");
        roomController = new RoomController();
        
        // Full screen setup
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1400, 800));
        
        initializeComponents();
        layoutComponents();
        loadRoomData();
        updateStatistics();
        
        setVisible(true);
    }
    
    private void initializeComponents() {
        // Main panel
        mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Create table
        tableModel = new DefaultTableModel(COLUMN_NAMES, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;  // Make table read-only
            }
        };
        
        roomTable = new JTable(tableModel);
        styleTable();
        
        tableScrollPane = new JScrollPane(roomTable);
        tableScrollPane.setBorder(BorderFactory.createLineBorder(new Color(189, 195, 199), 1));
    }
    
    private void styleTable() {
        // Table styling
        roomTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        roomTable.setRowHeight(35);
        roomTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        roomTable.setSelectionBackground(new Color(52, 152, 219));
        roomTable.setSelectionForeground(Color.WHITE);
        roomTable.setGridColor(new Color(189, 195, 199));
        roomTable.setShowGrid(true);
        
        // Header styling
        JTableHeader header = roomTable.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(TABLE_HEADER_COLOR);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(header.getWidth(), 40));
        
        // Center align columns
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < roomTable.getColumnCount(); i++) {
            roomTable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
        
        // Set column widths
        roomTable.getColumnModel().getColumn(0).setPreferredWidth(100);  // Room No
        roomTable.getColumnModel().getColumn(1).setPreferredWidth(100);  // Type
        roomTable.getColumnModel().getColumn(2).setPreferredWidth(100);  // Status
        roomTable.getColumnModel().getColumn(3).setPreferredWidth(100);  // Price
        roomTable.getColumnModel().getColumn(4).setPreferredWidth(80);   // Capacity
        roomTable.getColumnModel().getColumn(5).setPreferredWidth(80);   // Occupied
        roomTable.getColumnModel().getColumn(6).setPreferredWidth(80);   // Available
        roomTable.getColumnModel().getColumn(7).setPreferredWidth(120);  // Floor
        roomTable.getColumnModel().getColumn(8).setPreferredWidth(80);   // Wing
        roomTable.getColumnModel().getColumn(9).setPreferredWidth(90);   // Size
        roomTable.getColumnModel().getColumn(10).setPreferredWidth(100); // View
        
        // Custom renderer for status column
        roomTable.getColumnModel().getColumn(2).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                
                if (!isSelected) {
                    String status = (String) value;
                    if ("Available".equals(status)) {
                        c.setBackground(new Color(212, 239, 223));
                        c.setForeground(new Color(39, 174, 96));
                    } else if ("Occupied".equals(status)) {
                        c.setBackground(new Color(248, 215, 218));
                        c.setForeground(new Color(220, 53, 69));
                    } else if ("Maintenance".equals(status)) {
                        c.setBackground(new Color(255, 243, 205));
                        c.setForeground(new Color(255, 193, 7));
                    } else {
                        c.setBackground(Color.WHITE);
                        c.setForeground(Color.BLACK);
                    }
                }
                setHorizontalAlignment(CENTER);
                return c;
            }
        });
    }
    
    private void layoutComponents() {
        // Header Panel
        JPanel headerPanel = createHeaderPanel();
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Center Panel with table and filters
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBackground(BACKGROUND_COLOR);
        
        // Filter Panel
        JPanel filterPanel = createFilterPanel();
        centerPanel.add(filterPanel, BorderLayout.NORTH);
        
        // Table Panel
        JPanel tablePanel = new JPanel(new BorderLayout(10, 10));
        tablePanel.setBackground(PANEL_COLOR);
        tablePanel.setBorder(createTitledBorder("All Hospital Rooms"));
        tablePanel.add(tableScrollPane, BorderLayout.CENTER);
        
        centerPanel.add(tablePanel, BorderLayout.CENTER);
        
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        
        // Bottom Panel with statistics and buttons
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        bottomPanel.setBackground(BACKGROUND_COLOR);
        
        JPanel statsPanel = createStatisticsPanel();
        bottomPanel.add(statsPanel, BorderLayout.CENTER);
        
        JPanel buttonPanel = createButtonPanel();
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(PRIMARY_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        
        JLabel titleLabel = new JLabel("View All Hospital Rooms");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        
        JLabel subtitleLabel = new JLabel("Complete overview of all rooms with basic information");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(236, 240, 241));
        
        JPanel textPanel = new JPanel(new GridLayout(2, 1, 0, 5));
        textPanel.setBackground(PRIMARY_COLOR);
        textPanel.add(titleLabel);
        textPanel.add(subtitleLabel);
        
        panel.add(textPanel, BorderLayout.WEST);
        
        return panel;
    }
    
    private JPanel createFilterPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        panel.setBackground(PANEL_COLOR);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        
        JLabel filterLabel = new JLabel("Filter by:");
        filterLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        panel.add(filterLabel);
        
        // Type Filter
        JLabel typeLabel = new JLabel("Type:");
        typeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        panel.add(typeLabel);
        
        filterTypeCombo = new JComboBox<>(new String[]{
            "All Types", "Single", "Double", "Suite", "ICU", "Emergency", "Operating", "Maternity"
        });
        filterTypeCombo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        panel.add(filterTypeCombo);
        
        // Status Filter
        JLabel statusLabel = new JLabel("Status:");
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        panel.add(statusLabel);
        
        filterStatusCombo = new JComboBox<>(new String[]{
            "All Status", "Available", "Occupied", "Maintenance", "Reserved", "Cleaning"
        });
        filterStatusCombo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        panel.add(filterStatusCombo);
        
        // Filter Buttons
        applyFilterButton = createSmallButton("Apply Filter", PRIMARY_COLOR);
        clearFilterButton = createSmallButton("Clear Filter", new Color(149, 165, 166));
        
        applyFilterButton.addActionListener(this);
        clearFilterButton.addActionListener(this);
        
        panel.add(applyFilterButton);
        panel.add(clearFilterButton);
        
        return panel;
    }
    
    private JPanel createStatisticsPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 5, 15, 0));
        panel.setBackground(BACKGROUND_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        
        // Total Rooms
        totalRoomsLabel = createStatCard("Total Rooms", "0", PRIMARY_COLOR);
        panel.add(totalRoomsLabel);
        
        // Available Rooms
        availableRoomsLabel = createStatCard("Available", "0", SUCCESS_COLOR);
        panel.add(availableRoomsLabel);
        
        // Occupied Rooms
        occupiedRoomsLabel = createStatCard("Occupied", "0", new Color(231, 76, 60));
        panel.add(occupiedRoomsLabel);
        
        // Occupancy Rate
        occupancyRateLabel = createStatCard("Occupancy Rate", "0%", WARNING_COLOR);
        panel.add(occupancyRateLabel);
        
        // Average Price
        avgPriceLabel = createStatCard("Avg Price/Day", "$0.00", new Color(155, 89, 182));
        panel.add(avgPriceLabel);
        
        return panel;
    }
    
    private JLabel createStatCard(String title, String value, Color color) {
        JPanel cardPanel = new JPanel(new BorderLayout(5, 5));
        cardPanel.setBackground(PANEL_COLOR);
        cardPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color, 2),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        titleLabel.setForeground(new Color(127, 140, 141));
        
        JLabel valueLabel = new JLabel(value, SwingConstants.CENTER);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        valueLabel.setForeground(color);
        
        cardPanel.add(titleLabel, BorderLayout.NORTH);
        cardPanel.add(valueLabel, BorderLayout.CENTER);
        
        JLabel containerLabel = new JLabel();
        containerLabel.setLayout(new BorderLayout());
        containerLabel.add(cardPanel);
        
        return containerLabel;
    }
    
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        panel.setBackground(BACKGROUND_COLOR);
        
        exportButton = createStyledButton("Export to File", new Color(52, 152, 219));
        refreshButton = createStyledButton("Refresh", SUCCESS_COLOR);
        backButton = createStyledButton("Back to Admin", new Color(149, 165, 166));
        
        exportButton.addActionListener(this);
        refreshButton.addActionListener(this);
        backButton.addActionListener(this);
        
        panel.add(exportButton);
        panel.add(refreshButton);
        panel.add(backButton);
        
        return panel;
    }
    
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(150, 40));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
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
    
    private JButton createSmallButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(120, 30));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        return button;
    }
    
    private TitledBorder createTitledBorder(String title) {
        TitledBorder border = BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
            title,
            TitledBorder.LEFT,
            TitledBorder.TOP,
            new Font("Segoe UI", Font.BOLD, 16),
            PRIMARY_COLOR
        );
        return border;
    }
    
    private void loadRoomData() {
        loadRoomData(null, null);
    }
    
    private void loadRoomData(String typeFilter, String statusFilter) {
        // Clear existing data
        tableModel.setRowCount(0);
        
        // Load all rooms
        List<Room> rooms = roomController.getAllRooms();
        
        for (Room room : rooms) {
            // Apply filters
            if (typeFilter != null && !typeFilter.equals("All Types")) {
                if (!room.getRoomType().equals(typeFilter)) {
                    continue;
                }
            }
            
            if (statusFilter != null && !statusFilter.equals("All Status")) {
                if (!room.getStatus().equals(statusFilter)) {
                    continue;
                }
            }
            
            Object[] rowData = {
                room.getRoomNumber(),
                room.getRoomType(),
                room.getStatus(),
                String.format("$%.2f", room.getPricePerDay()),
                room.getBedCapacity(),
                room.getOccupiedBeds(),
                room.getAvailableBeds(),
                room.getFloor(),
                room.getWing(),
                String.format("%.1f", room.getRoomSize()),
                room.getViewType()
            };
            tableModel.addRow(rowData);
        }
    }
    
    private void updateStatistics() {
        int total = roomController.getTotalRooms();
        int available = roomController.getAvailableRoomsCount();
        int occupied = roomController.getOccupiedRoomsCount();
        double occupancyRate = roomController.getOccupancyRate();
        double avgPrice = roomController.getAverageRoomPrice();
        
        // Update stat cards
        updateStatCard(totalRoomsLabel, String.valueOf(total));
        updateStatCard(availableRoomsLabel, String.valueOf(available));
        updateStatCard(occupiedRoomsLabel, String.valueOf(occupied));
        updateStatCard(occupancyRateLabel, String.format("%.1f%%", occupancyRate));
        updateStatCard(avgPriceLabel, String.format("$%.2f", avgPrice));
    }
    
    private void updateStatCard(JLabel containerLabel, String newValue) {
        Component[] components = ((JPanel) containerLabel.getComponent(0)).getComponents();
        for (Component comp : components) {
            if (comp instanceof JLabel) {
                JLabel label = (JLabel) comp;
                if (label.getFont().getSize() == 24) {  // Value label
                    label.setText(newValue);
                    break;
                }
            }
        }
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == applyFilterButton) {
            String typeFilter = (String) filterTypeCombo.getSelectedItem();
            String statusFilter = (String) filterStatusCombo.getSelectedItem();
            loadRoomData(typeFilter, statusFilter);
            JOptionPane.showMessageDialog(
                this,
                "Filter applied successfully!",
                "Filter Applied",
                JOptionPane.INFORMATION_MESSAGE
            );
        } else if (e.getSource() == clearFilterButton) {
            filterTypeCombo.setSelectedIndex(0);
            filterStatusCombo.setSelectedIndex(0);
            loadRoomData();
            JOptionPane.showMessageDialog(
                this,
                "Filter cleared. Showing all rooms.",
                "Filter Cleared",
                JOptionPane.INFORMATION_MESSAGE
            );
        } else if (e.getSource() == refreshButton) {
            loadRoomData();
            updateStatistics();
            JOptionPane.showMessageDialog(
                this,
                "Room data refreshed successfully!",
                "Refreshed",
                JOptionPane.INFORMATION_MESSAGE
            );
        } else if (e.getSource() == exportButton) {
            exportToFile();
        } else if (e.getSource() == backButton) {
            this.dispose();
            new AdminGUI();
        }
    }
    
    private void exportToFile() {
        try {
            StringBuilder content = new StringBuilder();
            content.append("HOSPITAL ROOM MANAGEMENT SYSTEM - ALL ROOMS REPORT\n");
            content.append("Generated: ").append(java.time.LocalDateTime.now()).append("\n");
            content.append("=".repeat(100)).append("\n\n");
            
            content.append("STATISTICS:\n");
            content.append(String.format("Total Rooms: %d\n", roomController.getTotalRooms()));
            content.append(String.format("Available Rooms: %d\n", roomController.getAvailableRoomsCount()));
            content.append(String.format("Occupied Rooms: %d\n", roomController.getOccupiedRoomsCount()));
            content.append(String.format("Occupancy Rate: %.2f%%\n", roomController.getOccupancyRate()));
            content.append(String.format("Average Price: $%.2f/day\n\n", roomController.getAverageRoomPrice()));
            
            content.append("=".repeat(100)).append("\n\n");
            content.append("ALL ROOMS:\n\n");
            
            // Add table header
            content.append(String.format("%-12s %-12s %-12s %-12s %-8s %-8s %-8s %-15s %-8s %-10s %-12s\n",
                "Room No.", "Type", "Status", "Price/Day", "Capacity", "Occupied", "Available", 
                "Floor", "Wing", "Size(m²)", "View"));
            content.append("-".repeat(140)).append("\n");
            
            // Add all rows
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                content.append(String.format("%-12s %-12s %-12s %-12s %-8s %-8s %-8s %-15s %-8s %-10s %-12s\n",
                    tableModel.getValueAt(i, 0),
                    tableModel.getValueAt(i, 1),
                    tableModel.getValueAt(i, 2),
                    tableModel.getValueAt(i, 3),
                    tableModel.getValueAt(i, 4),
                    tableModel.getValueAt(i, 5),
                    tableModel.getValueAt(i, 6),
                    tableModel.getValueAt(i, 7),
                    tableModel.getValueAt(i, 8),
                    tableModel.getValueAt(i, 9),
                    tableModel.getValueAt(i, 10)
                ));
            }
            
            // Save to file
            String filename = "room_report_" + System.currentTimeMillis() + ".txt";
            java.nio.file.Files.write(
                java.nio.file.Paths.get(filename),
                content.toString().getBytes()
            );
            
            JOptionPane.showMessageDialog(
                this,
                "Report exported successfully!\n\nFile: " + filename,
                "Export Successful",
                JOptionPane.INFORMATION_MESSAGE
            );
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                this,
                "Error exporting report: " + ex.getMessage(),
                "Export Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ViewAllRoomsGUI());
    }
}
