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
 * Modern Full-Screen Hospital Room Delete GUI
 * Shows all rooms in a table with detailed information
 */
public class DeleteRoomGUI extends JFrame implements ActionListener {
    
    // Controllers
    private RoomController roomController;
    
    // Main Components
    private JPanel mainPanel;
    private JTable roomTable;
    private DefaultTableModel tableModel;
    private JScrollPane tableScrollPane;
    
    // Buttons
    private JButton deleteButton, refreshButton, cancelButton;
    
    // Info Panel
    private JTextArea selectedRoomInfoArea;
    
    // Colors - Red theme for Delete
    private final Color PRIMARY_COLOR = new Color(192, 57, 43);  // Dark Red
    private final Color DANGER_COLOR = new Color(231, 76, 60);   // Red
    private final Color BACKGROUND_COLOR = new Color(236, 240, 241);
    private final Color PANEL_COLOR = Color.WHITE;
    private final Color TABLE_HEADER_COLOR = new Color(52, 73, 94);
    
    // Table columns
    private final String[] COLUMN_NAMES = {
        "Room No.", "Type", "Status", "Price/Day", "Beds", "Occupied",
        "Floor", "Wing", "Size (m²)", "View", "WiFi", "AC", "Oxygen"
    };
    
    public DeleteRoomGUI() {
        super("Hospital Room Management - Delete Room");
        roomController = new RoomController();
        
        // Full screen setup
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1400, 800));
        
        initializeComponents();
        layoutComponents();
        loadRoomData();
        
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
        roomTable.getColumnModel().getColumn(3).setPreferredWidth(90);   // Price
        roomTable.getColumnModel().getColumn(4).setPreferredWidth(60);   // Beds
        roomTable.getColumnModel().getColumn(5).setPreferredWidth(80);   // Occupied
        roomTable.getColumnModel().getColumn(6).setPreferredWidth(100);  // Floor
        roomTable.getColumnModel().getColumn(7).setPreferredWidth(80);   // Wing
        roomTable.getColumnModel().getColumn(8).setPreferredWidth(80);   // Size
        roomTable.getColumnModel().getColumn(9).setPreferredWidth(90);   // View
        roomTable.getColumnModel().getColumn(10).setPreferredWidth(60);  // WiFi
        roomTable.getColumnModel().getColumn(11).setPreferredWidth(60);  // AC
        roomTable.getColumnModel().getColumn(12).setPreferredWidth(70);  // Oxygen
        
        // Add selection listener
        roomTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                updateSelectedRoomInfo();
            }
        });
    }
    
    private void layoutComponents() {
        // Header Panel
        JPanel headerPanel = createHeaderPanel();
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Center - Split between table and info
        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT);
        splitPane.setDividerLocation(350);  // Smaller table section
        splitPane.setResizeWeight(0.4);     // Give more space to details (60% details, 40% table)
        
        // Top - Table Panel
        JPanel tablePanel = new JPanel(new BorderLayout(10, 10));
        tablePanel.setBackground(PANEL_COLOR);
        tablePanel.setBorder(createTitledBorder("All Rooms"));
        tablePanel.add(tableScrollPane, BorderLayout.CENTER);
        
        // Bottom - Selected Room Info Panel
        JPanel infoPanel = createInfoPanel();
        
        splitPane.setTopComponent(tablePanel);
        splitPane.setBottomComponent(infoPanel);
        
        mainPanel.add(splitPane, BorderLayout.CENTER);
        
        // Bottom - Buttons
        JPanel buttonPanel = createButtonPanel();
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(PRIMARY_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        
        JLabel titleLabel = new JLabel("Delete Hospital Room");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        
        JLabel subtitleLabel = new JLabel("⚠ Select a room from the table and click Delete to remove it permanently");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(236, 240, 241));
        
        JPanel textPanel = new JPanel(new GridLayout(2, 1, 0, 5));
        textPanel.setBackground(PRIMARY_COLOR);
        textPanel.add(titleLabel);
        textPanel.add(subtitleLabel);
        
        panel.add(textPanel, BorderLayout.WEST);
        
        // Add room count label
        JLabel countLabel = new JLabel("Total Rooms: " + roomController.getTotalRooms());
        countLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        countLabel.setForeground(Color.WHITE);
        panel.add(countLabel, BorderLayout.EAST);
        
        return panel;
    }
    
    private JPanel createInfoPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(PANEL_COLOR);
        panel.setBorder(createTitledBorder("Selected Room Details"));
        
        selectedRoomInfoArea = new JTextArea(10, 50);
        selectedRoomInfoArea.setFont(new Font("Consolas", Font.PLAIN, 13));
        selectedRoomInfoArea.setEditable(false);
        selectedRoomInfoArea.setBackground(new Color(250, 250, 250));
        selectedRoomInfoArea.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        selectedRoomInfoArea.setText("No room selected. Please select a room from the table above.");
        
        JScrollPane infoScroll = new JScrollPane(selectedRoomInfoArea);
        panel.add(infoScroll, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 15));
        panel.setBackground(BACKGROUND_COLOR);
        
        refreshButton = createStyledButton("Refresh List", new Color(52, 152, 219));
        cancelButton = createStyledButton("Cancel", new Color(149, 165, 166));
        deleteButton = createStyledButton("Delete Room", DANGER_COLOR);
        
        refreshButton.addActionListener(this);
        cancelButton.addActionListener(this);
        deleteButton.addActionListener(this);
        
        deleteButton.setEnabled(false);  // Disabled until room is selected
        
        panel.add(refreshButton);
        panel.add(cancelButton);
        panel.add(deleteButton);
        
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
        // Clear existing data
        tableModel.setRowCount(0);
        
        // Load all rooms
        List<Room> rooms = roomController.getAllRooms();
        
        for (Room room : rooms) {
            Object[] rowData = {
                room.getRoomNumber(),
                room.getRoomType(),
                room.getStatus(),
                String.format("$%.2f", room.getPricePerDay()),
                room.getBedCapacity(),
                room.getOccupiedBeds(),
                room.getFloor(),
                room.getWing(),
                String.format("%.1f", room.getRoomSize()),
                room.getViewType(),
                room.hasWifi() ? "✓" : "✗",
                room.hasAC() ? "✓" : "✗",
                room.hasOxygenSupply() ? "✓" : "✗"
            };
            tableModel.addRow(rowData);
        }
        
        // Update header with room count
        updateRoomCount();
    }
    
    private void updateRoomCount() {
        Component[] components = ((JPanel) mainPanel.getComponent(0)).getComponents();
        for (Component comp : components) {
            if (comp instanceof JLabel) {
                JLabel label = (JLabel) comp;
                if (label.getText().startsWith("Total Rooms:")) {
                    label.setText("Total Rooms: " + roomController.getTotalRooms());
                    break;
                }
            }
        }
    }
    
    private void updateSelectedRoomInfo() {
        int selectedRow = roomTable.getSelectedRow();
        
        if (selectedRow == -1) {
            selectedRoomInfoArea.setText("No room selected. Please select a room from the table above.");
            deleteButton.setEnabled(false);
            return;
        }
        
        // Get room number from selected row
        String roomNumber = (String) tableModel.getValueAt(selectedRow, 0);
        Room room = roomController.getRoomByNumber(roomNumber);
        
        if (room == null) {
            selectedRoomInfoArea.setText("Error: Room not found!");
            deleteButton.setEnabled(false);
            return;
        }
        
        // Enable delete button
        deleteButton.setEnabled(true);
        
        // Build detailed info
        StringBuilder info = new StringBuilder();
        info.append("╔══════════════════════════════════════════════════════════════════════════╗\n");
        info.append("                         SELECTED ROOM DETAILS                              \n");
        info.append("╚══════════════════════════════════════════════════════════════════════════╝\n\n");
        
        info.append("═══ BASIC INFORMATION ═══\n");
        info.append(String.format("  Room Number:           %s\n", room.getRoomNumber()));
        info.append(String.format("  Room Type:             %s\n", room.getRoomType()));
        info.append(String.format("  Status:                %s\n", room.getStatus()));
        info.append(String.format("  Price Per Day:         $%.2f\n", room.getPricePerDay()));
        info.append(String.format("  Bed Capacity:          %d\n", room.getBedCapacity()));
        info.append(String.format("  Occupied Beds:         %d\n", room.getOccupiedBeds()));
        info.append(String.format("  Available Beds:        %d\n", room.getAvailableBeds()));
        
        info.append("\n═══ ROOM DETAILS ═══\n");
        info.append(String.format("  Floor:                 %s\n", room.getFloor()));
        info.append(String.format("  Wing:                  %s\n", room.getWing()));
        info.append(String.format("  Room Size:             %.1f sq m\n", room.getRoomSize()));
        info.append(String.format("  View Type:             %s\n", room.getViewType()));
        info.append(String.format("  Priority Level:        %d/5\n", room.getPriorityLevel()));
        
        info.append("\n═══ BASIC FACILITIES ═══\n");
        info.append(String.format("  WiFi:                  %s\n", room.hasWifi() ? "✓ Yes" : "✗ No"));
        info.append(String.format("  Air Conditioning:      %s\n", room.hasAC() ? "✓ Yes" : "✗ No"));
        info.append(String.format("  Television:            %s\n", room.hasTV() ? "✓ Yes" : "✗ No"));
        info.append(String.format("  Private Bathroom:      %s\n", room.hasPrivateBathroom() ? "✓ Yes" : "✗ No"));
        info.append(String.format("  Refrigerator:          %s\n", room.hasRefrigerator() ? "✓ Yes" : "✗ No"));
        info.append(String.format("  Attendant Bed:         %s\n", room.hasAttendantBed() ? "✓ Yes" : "✗ No"));
        
        info.append("\n═══ MEDICAL EQUIPMENT ═══\n");
        info.append(String.format("  Oxygen Supply:         %s\n", room.hasOxygenSupply() ? "✓ Yes" : "✗ No"));
        info.append(String.format("  Ventilator:            %s\n", room.hasVentilator() ? "✓ Yes" : "✗ No"));
        info.append(String.format("  Monitoring Equipment:  %s\n", room.hasMonitoringEquipment() ? "✓ Yes" : "✗ No"));
        info.append(String.format("  Emergency Button:      %s\n", room.hasEmergencyButton() ? "✓ Yes" : "✗ No"));
        
        info.append("\n═══ ADDITIONAL SERVICES ═══\n");
        info.append(String.format("  Meal Service:          %s\n", room.hasMealService() ? "✓ Yes" : "✗ No"));
        info.append(String.format("  Laundry Service:       %s\n", room.hasLaundryService() ? "✓ Yes" : "✗ No"));
        info.append(String.format("  Pharmacy Access:       %s\n", room.hasPharmacyAccess() ? "✓ Yes" : "✗ No"));
        
        if (room.getSpecialEquipment() != null && !room.getSpecialEquipment().isEmpty()) {
            info.append(String.format("  Special Equipment:     %s\n", room.getSpecialEquipment()));
        }
        
        if (room.getNotes() != null && !room.getNotes().isEmpty()) {
            info.append("\n═══ NOTES ═══\n");
            info.append("  " + room.getNotes() + "\n");
        }
        
        // Warning if room is occupied
        if (room.getOccupiedBeds() > 0) {
            info.append("\n");
            info.append("╔══════════════════════════════════════════════════════════════════════════╗\n");
            info.append("  ⚠ WARNING: THIS ROOM IS CURRENTLY OCCUPIED!\n");
            info.append(String.format("  Cannot delete room with %d occupied bed(s).\n", room.getOccupiedBeds()));
            info.append("  Please deallocate all patients before deleting this room.\n");
            info.append("╚══════════════════════════════════════════════════════════════════════════╝\n");
        }
        
        selectedRoomInfoArea.setText(info.toString());
        selectedRoomInfoArea.setCaretPosition(0);  // Scroll to top
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == deleteButton) {
            deleteSelectedRoom();
        } else if (e.getSource() == refreshButton) {
            loadRoomData();
            selectedRoomInfoArea.setText("Room list refreshed. Please select a room from the table.");
            deleteButton.setEnabled(false);
            JOptionPane.showMessageDialog(
                this,
                "Room list refreshed successfully!",
                "Refreshed",
                JOptionPane.INFORMATION_MESSAGE
            );
        } else if (e.getSource() == cancelButton) {
            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to go back to Admin Panel?",
                "Confirm Cancel",
                JOptionPane.YES_NO_OPTION
            );
            if (confirm == JOptionPane.YES_OPTION) {
                this.dispose();
                new AdminGUI();
            }
        }
    }
    
    private void deleteSelectedRoom() {
        int selectedRow = roomTable.getSelectedRow();
        
        if (selectedRow == -1) {
            showError("Please select a room to delete!");
            return;
        }
        
        // Get room number from selected row
        String roomNumber = (String) tableModel.getValueAt(selectedRow, 0);
        Room room = roomController.getRoomByNumber(roomNumber);
        
        if (room == null) {
            showError("Room not found!");
            return;
        }
        
        // Check if room is occupied
        if (room.getOccupiedBeds() > 0) {
            showError("Cannot delete an occupied room!\n\n" +
                     "This room currently has " + room.getOccupiedBeds() + 
                     " occupied bed(s).\n\n" +
                     "Please deallocate all patients before deleting this room.");
            return;
        }
        
        // Create custom confirmation dialog
        JPanel confirmPanel = new JPanel(new BorderLayout(10, 10));
        confirmPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel warningLabel = new JLabel("⚠ WARNING: This action cannot be undone!");
        warningLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        warningLabel.setForeground(DANGER_COLOR);
        
        JTextArea roomDetails = new JTextArea(
            String.format("Room Number: %s\n", room.getRoomNumber()) +
            String.format("Room Type: %s\n", room.getRoomType()) +
            String.format("Floor: %s\n", room.getFloor()) +
            String.format("Status: %s\n", room.getStatus()) +
            String.format("Price: $%.2f/day", room.getPricePerDay())
        );
        roomDetails.setEditable(false);
        roomDetails.setBackground(new Color(250, 250, 250));
        roomDetails.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        roomDetails.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        confirmPanel.add(warningLabel, BorderLayout.NORTH);
        confirmPanel.add(roomDetails, BorderLayout.CENTER);
        
        int confirm = JOptionPane.showConfirmDialog(
            this,
            confirmPanel,
            "Confirm Room Deletion",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (roomController.deleteRoom(room.getRoomNumber())) {
                JOptionPane.showMessageDialog(
                    this,
                    "Room deleted successfully!\n\n" +
                    "Room " + room.getRoomNumber() + " has been permanently removed from the system.",
                    "Deleted Successfully",
                    JOptionPane.INFORMATION_MESSAGE
                );
                
                // Refresh table
                loadRoomData();
                selectedRoomInfoArea.setText("Room deleted. Please select another room if needed.");
                deleteButton.setEnabled(false);
            } else {
                showError("Failed to delete room. Please try again.");
            }
        }
    }
    
    private void showError(String message) {
        JOptionPane.showMessageDialog(
            this,
            message,
            "Error",
            JOptionPane.ERROR_MESSAGE
        );
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DeleteRoomGUI());
    }
}
