package views.Employee;

import controllers.RoomController;
import models.Room;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class RoomAvailabilityGUI extends JFrame implements ActionListener {
    
    private RoomController roomController;
    
    // UI Components
    private JTable roomTable;
    private DefaultTableModel tableModel;
    private JButton refreshBtn, backBtn, availableOnlyBtn, allRoomsBtn, updateStatusBtn;
    private JLabel statsLabel;
    
    // Colors
    private final Color PRIMARY_COLOR = new Color(52, 152, 219);
    private final Color SUCCESS_COLOR = new Color(46, 204, 113);
    private final Color DANGER_COLOR = new Color(231, 76, 60);
    private final Color BACKGROUND_COLOR = new Color(236, 240, 241);
    private final Color CARD_COLOR = Color.WHITE;

    public RoomAvailabilityGUI() {
        super("Room Availability - Hospital Management");
        roomController = new RoomController();
        
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.getContentPane().setBackground(BACKGROUND_COLOR);
        
        // Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Header
        mainPanel.add(createHeaderPanel(), BorderLayout.NORTH);
        
        // Center - Table
        mainPanel.add(createTablePanel(), BorderLayout.CENTER);
        
        // Bottom - Buttons
        mainPanel.add(createBottomPanel(), BorderLayout.SOUTH);
        
        this.add(mainPanel);
        this.setVisible(true);
        
        // Load all rooms
        loadAllRooms();
    }
    
    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setBorder(new EmptyBorder(25, 30, 25, 30));
        
        JLabel titleLabel = new JLabel("🏥 Room Availability");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(Color.WHITE);
        
        statsLabel = new JLabel("Loading room data...");
        statsLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        statsLabel.setForeground(new Color(255, 255, 255, 200));
        
        JPanel textPanel = new JPanel(new GridLayout(2, 1, 0, 8));
        textPanel.setBackground(PRIMARY_COLOR);
        textPanel.add(titleLabel);
        textPanel.add(statsLabel);
        
        headerPanel.add(textPanel, BorderLayout.WEST);
        
        return headerPanel;
    }
    
    private JPanel createTablePanel() {
        JPanel tablePanel = new JPanel(new BorderLayout(15, 15));
        tablePanel.setBackground(CARD_COLOR);
        tablePanel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(PRIMARY_COLOR, 2, true),
            new EmptyBorder(25, 25, 25, 25)
        ));
        
        // Table title
        JLabel tableTitle = new JLabel("📋 Room Status");
        tableTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        tableTitle.setForeground(PRIMARY_COLOR);
        tablePanel.add(tableTitle, BorderLayout.NORTH);
        
        // Create table
        String[] columns = {
            "Room Number", "Type", "Status", "Beds (Used/Total)", 
            "Available Beds", "Price/Day", "Floor", "Facilities"
        };
        
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        roomTable = new JTable(tableModel);
        roomTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        roomTable.setRowHeight(35);
        roomTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        roomTable.setGridColor(new Color(220, 220, 220));
        roomTable.setShowGrid(true);
        
        // Custom cell renderer for status column
        roomTable.getColumnModel().getColumn(2).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                
                if (!isSelected) {
                    String status = value.toString();
                    if (status.equals("Available")) {
                        c.setBackground(new Color(46, 204, 113, 50));
                        c.setForeground(new Color(39, 174, 96));
                    } else if (status.equals("Occupied")) {
                        c.setBackground(new Color(231, 76, 60, 50));
                        c.setForeground(new Color(192, 57, 43));
                    } else {
                        c.setBackground(new Color(241, 196, 15, 50));
                        c.setForeground(new Color(243, 156, 18));
                    }
                    setFont(new Font("Segoe UI", Font.BOLD, 13));
                }
                
                setHorizontalAlignment(CENTER);
                return c;
            }
        });
        
        // Table header styling
        JTableHeader header = roomTable.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(PRIMARY_COLOR);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(0, 45));
        
        JScrollPane scrollPane = new JScrollPane(roomTable);
        scrollPane.setBorder(new LineBorder(new Color(189, 195, 199), 1));
        
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        
        return tablePanel;
    }
    
    private JPanel createBottomPanel() {
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        bottomPanel.setBackground(BACKGROUND_COLOR);
        
        allRoomsBtn = createStyledButton("📋 All Rooms", PRIMARY_COLOR);
        allRoomsBtn.setPreferredSize(new Dimension(180, 45));
        
        availableOnlyBtn = createStyledButton("✅ Available Only", SUCCESS_COLOR);
        availableOnlyBtn.setPreferredSize(new Dimension(180, 45));
        
        updateStatusBtn = createStyledButton("🔧 Update Status", new Color(243, 156, 18));
        updateStatusBtn.setPreferredSize(new Dimension(180, 45));
        
        refreshBtn = createStyledButton("🔄 Refresh", new Color(52, 73, 94));
        refreshBtn.setPreferredSize(new Dimension(150, 45));
        
        backBtn = createStyledButton("← Back", DANGER_COLOR);
        backBtn.setPreferredSize(new Dimension(150, 45));
        
        bottomPanel.add(allRoomsBtn);
        bottomPanel.add(availableOnlyBtn);
        bottomPanel.add(updateStatusBtn);
        bottomPanel.add(refreshBtn);
        bottomPanel.add(backBtn);
        
        return bottomPanel;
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
        tableModel.setRowCount(0);
        List<Room> rooms = roomController.getAllRooms();
        
        for (Room room : rooms) {
            addRoomToTable(room);
        }
        
        updateStats(rooms.size());
    }
    
    private void loadAvailableRooms() {
        tableModel.setRowCount(0);
        List<Room> rooms = roomController.getAvailableRooms();
        
        for (Room room : rooms) {
            addRoomToTable(room);
        }
        
        updateStats(rooms.size());
    }
    
    private void addRoomToTable(Room room) {
        String facilities = buildFacilitiesString(room);
        
        Object[] row = {
            room.getRoomNumber(),
            room.getRoomType(),
            room.getStatus(),
            room.getOccupiedBeds() + "/" + room.getBedCapacity(),
            room.getAvailableBeds(),
            String.format("$%.2f", room.getPricePerDay()),
            room.getFloor() != null ? room.getFloor() : "N/A",
            facilities
        };
        tableModel.addRow(row);
    }
    
    private String buildFacilitiesString(Room room) {
        StringBuilder facilities = new StringBuilder();
        
        if (room.hasWifi()) facilities.append("WiFi, ");
        if (room.hasAC()) facilities.append("AC, ");
        if (room.hasTV()) facilities.append("TV, ");
        if (room.hasOxygenSupply()) facilities.append("Oxygen, ");
        if (room.hasVentilator()) facilities.append("Ventilator, ");
        
        String result = facilities.toString();
        if (result.endsWith(", ")) {
            result = result.substring(0, result.length() - 2);
        }
        
        return result.isEmpty() ? "Basic" : result;
    }
    
    private void updateStats(int displayedCount) {
        int totalRooms = roomController.getTotalRooms();
        int availableRooms = roomController.getAvailableRoomsCount();
        int occupiedRooms = roomController.getOccupiedRoomsCount();
        double occupancyRate = roomController.getOccupancyRate();
        
        statsLabel.setText(String.format(
            "Showing %d rooms | Total: %d | Available: %d | Occupied: %d | Occupancy: %.1f%%",
            displayedCount, totalRooms, availableRooms, occupiedRooms, occupancyRate
        ));
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == allRoomsBtn) {
            loadAllRooms();
        } else if (e.getSource() == availableOnlyBtn) {
            loadAvailableRooms();
        } else if (e.getSource() == updateStatusBtn) {
            updateRoomStatus();
        } else if (e.getSource() == refreshBtn) {
            roomController.loadRooms();
            loadAllRooms();
            JOptionPane.showMessageDialog(this,
                "✅ Room data refreshed!",
                "Refresh",
                JOptionPane.INFORMATION_MESSAGE);
        } else if (e.getSource() == backBtn) {
            dispose();
            new EmployeeGUI();
        }
    }
    
    private void updateRoomStatus() {
        int selectedRow = roomTable.getSelectedRow();
        
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                "Please select a room from the table first",
                "No Room Selected",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String roomNumber = tableModel.getValueAt(selectedRow, 0).toString();
        String currentStatus = tableModel.getValueAt(selectedRow, 2).toString();
        
        Room room = roomController.getRoomByNumber(roomNumber);
        if (room == null) {
            JOptionPane.showMessageDialog(this,
                "Room not found: " + roomNumber,
                "Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Create dialog for status update
        JDialog dialog = new JDialog(this, "Update Room Status - " + roomNumber, true);
        dialog.setSize(550, 450);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout(15, 15));
        
        // Content panel
        JPanel contentPanel = new JPanel(new GridBagLayout());
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // Room info
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        JLabel infoLabel = new JLabel("<html><b>Room:</b> " + roomNumber + 
            " (" + room.getRoomType() + ")<br>" +
            "<b>Current Status:</b> " + currentStatus + "<br>" +
            "<b>Total Bed Capacity:</b> " + room.getBedCapacity() + "<br>" +
            "<b>Currently Occupied Beds:</b> " + room.getOccupiedBeds() + "<br>" +
            "<b>Available Beds:</b> " + room.getAvailableBeds() + "</html>");
        infoLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        contentPanel.add(infoLabel, gbc);
        
        // Status selection
        gbc.gridy = 1; gbc.gridwidth = 1;
        JLabel statusLabel = new JLabel("New Status:");
        statusLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        contentPanel.add(statusLabel, gbc);
        
        gbc.gridx = 1;
        String[] statuses = {"Available", "Occupied", "Maintenance", "Reserved"};
        JComboBox<String> statusCombo = new JComboBox<>(statuses);
        statusCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        statusCombo.setSelectedItem(currentStatus);
        contentPanel.add(statusCombo, gbc);
        
        // Occupied Beds
        gbc.gridx = 0; gbc.gridy = 2;
        JLabel occupiedBedsLabel = new JLabel("Occupied Beds:");
        occupiedBedsLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        contentPanel.add(occupiedBedsLabel, gbc);
        
        gbc.gridx = 1;
        JSpinner occupiedBedsSpinner = new JSpinner(new SpinnerNumberModel(
            room.getOccupiedBeds(), 0, room.getBedCapacity(), 1));
        occupiedBedsSpinner.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        ((JSpinner.DefaultEditor) occupiedBedsSpinner.getEditor()).getTextField().setEditable(false);
        contentPanel.add(occupiedBedsSpinner, gbc);
        
        // Available beds info (read-only, calculated)
        gbc.gridx = 0; gbc.gridy = 3;
        JLabel availableBedsLabel = new JLabel("Available Beds:");
        availableBedsLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        contentPanel.add(availableBedsLabel, gbc);
        
        gbc.gridx = 1;
        JLabel availableBedsValueLabel = new JLabel(String.valueOf(room.getAvailableBeds()));
        availableBedsValueLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        availableBedsValueLabel.setForeground(SUCCESS_COLOR);
        contentPanel.add(availableBedsValueLabel, gbc);
        
        // Update available beds label when occupied beds change
        occupiedBedsSpinner.addChangeListener(e -> {
            int occupied = (Integer) occupiedBedsSpinner.getValue();
            int available = room.getBedCapacity() - occupied;
            availableBedsValueLabel.setText(String.valueOf(available));
            availableBedsValueLabel.setForeground(available > 0 ? SUCCESS_COLOR : DANGER_COLOR);
        });
        
        // Notes
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        JLabel notesLabel = new JLabel("Notes (optional):");
        notesLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        contentPanel.add(notesLabel, gbc);
        
        gbc.gridy = 5;
        JTextArea notesArea = new JTextArea(3, 30);
        notesArea.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        notesArea.setLineWrap(true);
        notesArea.setWrapStyleWord(true);
        notesArea.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(Color.LIGHT_GRAY, 1),
            new EmptyBorder(5, 5, 5, 5)
        ));
        JScrollPane notesScroll = new JScrollPane(notesArea);
        contentPanel.add(notesScroll, gbc);
        
        // Buttons panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setBackground(Color.WHITE);
        
        JButton updateBtn = new JButton("✅ Update Status");
        updateBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        updateBtn.setBackground(SUCCESS_COLOR);
        updateBtn.setForeground(Color.WHITE);
        updateBtn.setFocusPainted(false);
        updateBtn.setPreferredSize(new Dimension(160, 40));
        updateBtn.addActionListener(ev -> {
            String newStatus = statusCombo.getSelectedItem().toString();
            int newOccupiedBeds = (Integer) occupiedBedsSpinner.getValue();
            String notes = notesArea.getText().trim();
            
            // Validate occupied beds
            if (newOccupiedBeds > room.getBedCapacity()) {
                JOptionPane.showMessageDialog(dialog,
                    "Occupied beds cannot exceed bed capacity (" + room.getBedCapacity() + ")",
                    "Invalid Input",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Update room status and occupied beds
            room.setStatus(newStatus);
            room.setOccupiedBeds(newOccupiedBeds);
            if (!notes.isEmpty()) {
                room.setNotes(notes);
            }
            
            // Auto-update status based on bed availability
            if (newOccupiedBeds == 0 && !newStatus.equals("Maintenance")) {
                room.setStatus("Available");
            } else if (newOccupiedBeds >= room.getBedCapacity()) {
                room.setStatus("Occupied");
            }
            
            if (roomController.updateRoom(room)) {
                int availableBeds = room.getBedCapacity() - newOccupiedBeds;
                JOptionPane.showMessageDialog(dialog,
                    "✅ Room updated successfully!\n\n" +
                    "Room: " + roomNumber + "\n" +
                    "Status: " + room.getStatus() + "\n" +
                    "Occupied Beds: " + newOccupiedBeds + "/" + room.getBedCapacity() + "\n" +
                    "Available Beds: " + availableBeds,
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
                dialog.dispose();
                
                // Refresh table
                roomController.loadRooms();
                loadAllRooms();
            } else {
                JOptionPane.showMessageDialog(dialog,
                    "Failed to update room information",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        });
        
        JButton cancelBtn = new JButton("❌ Cancel");
        cancelBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        cancelBtn.setBackground(DANGER_COLOR);
        cancelBtn.setForeground(Color.WHITE);
        cancelBtn.setFocusPainted(false);
        cancelBtn.setPreferredSize(new Dimension(120, 40));
        cancelBtn.addActionListener(ev -> dialog.dispose());
        
        buttonPanel.add(updateBtn);
        buttonPanel.add(cancelBtn);
        
        dialog.add(contentPanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
    
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> new RoomAvailabilityGUI());
    }
}
