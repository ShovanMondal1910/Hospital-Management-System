package views.Room;

import controllers.RoomController;
import models.Room;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DeleteRoomGUI extends JFrame implements ActionListener {

    private JTextField txtRoomID;
    private JButton btnSearch;
    private JTextField txtRoomType;
    private JTextField txtStatus;
    private JTextField txtDailyCharge;
    private JTextField txtPatientID;
    private JTextField txtPatientName;
    private JTextField txtAdmissionDate;
    private JButton btnDelete, btnClear, btnClose;

    private String loadedRoomID = null;
    private RoomController roomController;

    public DeleteRoomGUI() {
        this(null);
    }

    public DeleteRoomGUI(String prefillRoomId) {
        roomController = new RoomController();
        initFrame();
        initUI();
        if (prefillRoomId != null && !prefillRoomId.trim().isEmpty()) {
            txtRoomID.setText(prefillRoomId.trim());
            handleSearchRoom();
        }
    }

    private void initFrame() {
        setTitle("Delete Room / Bed");
        setSize(460, 420);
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
        lblID.setBounds(40, 20, 120, 25);
        panel.add(lblID);

        txtRoomID = new JTextField();
        txtRoomID.setBounds(170, 20, 130, 25);
        panel.add(txtRoomID);

        btnSearch = new JButton("Search");
        btnSearch.setBounds(310, 20, 85, 25);
        btnSearch.addActionListener(this);
        panel.add(btnSearch);

        JLabel lblType = new JLabel("Room Type:");
        lblType.setBounds(40, 60, 120, 25);
        panel.add(lblType);
        txtRoomType = new JTextField();
        txtRoomType.setBounds(170, 60, 225, 25);
        txtRoomType.setEditable(false);
        panel.add(txtRoomType);

        JLabel lblStatus = new JLabel("Current Status:");
        lblStatus.setBounds(40, 100, 120, 25);
        panel.add(lblStatus);
        txtStatus = new JTextField();
        txtStatus.setBounds(170, 100, 225, 25);
        txtStatus.setEditable(false);
        panel.add(txtStatus);

        JLabel lblCharge = new JLabel("Daily Charge (BDT):");
        lblCharge.setBounds(40, 140, 120, 25);
        panel.add(lblCharge);
        txtDailyCharge = new JTextField();
        txtDailyCharge.setBounds(170, 140, 225, 25);
        txtDailyCharge.setEditable(false);
        panel.add(txtDailyCharge);

        JLabel lblPatId = new JLabel("Patient ID:");
        lblPatId.setBounds(40, 180, 120, 25);
        panel.add(lblPatId);
        txtPatientID = new JTextField();
        txtPatientID.setBounds(170, 180, 225, 25);
        txtPatientID.setEditable(false);
        panel.add(txtPatientID);

        JLabel lblPatName = new JLabel("Patient Name:");
        lblPatName.setBounds(40, 220, 120, 25);
        panel.add(lblPatName);
        txtPatientName = new JTextField();
        txtPatientName.setBounds(170, 220, 225, 25);
        txtPatientName.setEditable(false);
        panel.add(txtPatientName);

        JLabel lblAdmDate = new JLabel("Admission Date:");
        lblAdmDate.setBounds(40, 260, 120, 25);
        panel.add(lblAdmDate);
        txtAdmissionDate = new JTextField();
        txtAdmissionDate.setBounds(170, 260, 225, 25);
        txtAdmissionDate.setEditable(false);
        panel.add(txtAdmissionDate);

        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel btnPanel = new JPanel();

        btnDelete = new JButton("Delete Room");
        btnDelete.setEnabled(false);
        btnDelete.addActionListener(this);
        btnPanel.add(btnDelete);

        btnClear = new JButton("Clear");
        btnClear.addActionListener(this);
        btnPanel.add(btnClear);

        btnClose = new JButton("Close");
        btnClose.addActionListener(this);
        btnPanel.add(btnClose);

        return btnPanel;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSearch) {
            handleSearchRoom();
        } else if (e.getSource() == btnDelete) {
            handleDeleteRoom();
        } else if (e.getSource() == btnClear) {
            resetForm();
        } else if (e.getSource() == btnClose) {
            dispose();
        }
    }

    private void handleSearchRoom() {
        String roomId = txtRoomID.getText().trim();
        if (roomId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a Room/Bed ID to search.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Room r = roomController.getRoomById(roomId);
        if (r != null) {
            loadedRoomID = r.getRoomID();
            txtRoomType.setText(r.getRoomType());
            txtStatus.setText(r.getStatus());
            txtDailyCharge.setText(String.valueOf(r.getDailyCharge()));
            txtPatientID.setText(r.getPatientID() != null ? r.getPatientID() : "None");
            txtPatientName.setText(r.getPatientName() != null ? r.getPatientName() : "None");
            txtAdmissionDate.setText(r.getAdmissionDate() != null ? r.getAdmissionDate() : "N/A");

            txtRoomID.setEditable(false);
            btnDelete.setEnabled(true);
            JOptionPane.showMessageDialog(this, "Room record found! Click 'Delete Room' to proceed.", "Found", JOptionPane.INFORMATION_MESSAGE);
        } else {
            resetForm();
            JOptionPane.showMessageDialog(this, "No Room/Bed found with ID: " + roomId, "Not Found", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleDeleteRoom() {
        if (loadedRoomID == null || loadedRoomID.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please search and load a Room record first.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Room room = roomController.getRoomById(loadedRoomID);
        if (room != null && "Occupied".equalsIgnoreCase(room.getStatus())) {
            JOptionPane.showMessageDialog(
                    this,
                    "Cannot delete Room/Bed " + loadedRoomID + " because it is currently OCCUPIED by patient " +
                    room.getPatientName() + " (ID: " + room.getPatientID() + ").\n" +
                    "Please discharge the patient before deleting this room.",
                    "Room Occupied",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to permanently delete Room/Bed: " + loadedRoomID + " (" + txtRoomType.getText() + ")?",
                "Confirm Room Deletion",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (choice == JOptionPane.YES_OPTION) {
            boolean deleted = roomController.deleteRoom(loadedRoomID);
            if (deleted) {
                JOptionPane.showMessageDialog(this, "Room/Bed " + loadedRoomID + " deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                resetForm();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete Room/Bed record.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void resetForm() {
        loadedRoomID = null;
        txtRoomID.setText("");
        txtRoomID.setEditable(true);
        txtRoomType.setText("");
        txtStatus.setText("");
        txtDailyCharge.setText("");
        txtPatientID.setText("");
        txtPatientName.setText("");
        txtAdmissionDate.setText("");
        btnDelete.setEnabled(false);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DeleteRoomGUI().setVisible(true));
    }
}
