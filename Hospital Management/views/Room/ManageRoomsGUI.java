package views.Room;

import controllers.RoomController;
import models.Room;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ManageRoomsGUI extends JFrame implements ActionListener {

    private JTextField txtRoomID;
    private JComboBox<String> cmbRoomType;
    private JTextField txtDailyCharge;
    private JComboBox<String> cmbStatus;
    private JButton btnAddRoom, btnDeleteRoom, btnClear;

    private RoomController roomController;

    private static final String[] ROOM_TYPES = {
            "General Ward", "Single Cabin", "Deluxe Cabin", "ICU", "CCU"
    };

    private static final String[] STATUSES = {
            "Available", "Maintenance"
    };

    public ManageRoomsGUI() {
        roomController = new RoomController();
        initFrame();
        initUI();
    }

    private void initFrame() {
        setTitle("Add / Configure Bed & Room");
        setSize(440, 320);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
    }

    private void initUI() {
        add(createFormPanel(), BorderLayout.CENTER);
        add(createButtonPanel(), BorderLayout.SOUTH);
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel lblID = new JLabel("Room / Bed ID:");
        lblID.setBounds(40, 20, 130, 25);
        panel.add(lblID);

        txtRoomID = new JTextField();
        txtRoomID.setBounds(180, 20, 200, 25);
        panel.add(txtRoomID);

        JLabel lblType = new JLabel("Room Type:");
        lblType.setBounds(40, 60, 130, 25);
        panel.add(lblType);

        cmbRoomType = new JComboBox<>(ROOM_TYPES);
        cmbRoomType.setBounds(180, 60, 200, 25);
        panel.add(cmbRoomType);

        JLabel lblCharge = new JLabel("Daily Charge (BDT):");
        lblCharge.setBounds(40, 100, 130, 25);
        panel.add(lblCharge);

        txtDailyCharge = new JTextField();
        txtDailyCharge.setBounds(180, 100, 200, 25);
        panel.add(txtDailyCharge);

        JLabel lblStatus = new JLabel("Initial Status:");
        lblStatus.setBounds(40, 140, 130, 25);
        panel.add(lblStatus);

        cmbStatus = new JComboBox<>(STATUSES);
        cmbStatus.setBounds(180, 140, 200, 25);
        panel.add(cmbStatus);

        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel btnPanel = new JPanel();

        btnAddRoom = new JButton("Add Bed / Room");
        btnAddRoom.addActionListener(this);
        btnPanel.add(btnAddRoom);

        btnDeleteRoom = new JButton("Delete Room");
        btnDeleteRoom.addActionListener(this);
        btnPanel.add(btnDeleteRoom);

        btnClear = new JButton("Clear");
        btnClear.addActionListener(this);
        btnPanel.add(btnClear);

        return btnPanel;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnAddRoom) {
            handleAddRoom();
        } else if (e.getSource() == btnDeleteRoom) {
            new DeleteRoomGUI().setVisible(true);
        } else if (e.getSource() == btnClear) {
            resetForm();
        }
    }

    private void handleAddRoom() {
        String roomId = txtRoomID.getText().trim();
        String roomType = (String) cmbRoomType.getSelectedItem();
        String chargeStr = txtDailyCharge.getText().trim();
        String status = (String) cmbStatus.getSelectedItem();

        if (roomId.isEmpty() || chargeStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Room ID and Daily Charge.", "Input Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (roomController.getRoomById(roomId) != null) {
            JOptionPane.showMessageDialog(this, "Room ID " + roomId + " already exists. Please choose a unique ID.", "Duplicate ID", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double charge = 0;
        try {
            charge = Double.parseDouble(chargeStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Daily Charge must be a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Room r = new Room(roomId, roomType, status, "None", "None", charge, "N/A");
        if (roomController.addRoom(r)) {
            JOptionPane.showMessageDialog(this, "Room/Bed " + roomId + " added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            resetForm();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to save room.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void resetForm() {
        txtRoomID.setText("");
        cmbRoomType.setSelectedIndex(0);
        txtDailyCharge.setText("");
        cmbStatus.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ManageRoomsGUI().setVisible(true));
    }
}
