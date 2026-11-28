package views.Room;

import controllers.RoomController;
import models.Room;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class DischargePatientGUI extends JFrame implements ActionListener {

    private JComboBox<String> cmbOccupiedRooms;
    private JTextField txtPatientID;
    private JTextField txtPatientName;
    private JTextField txtAdmissionDate;
    private JTextField txtRoomType;
    private JTextField txtDailyCharge;
    private JButton btnDischarge, btnClear;

    private RoomController roomController;
    private List<Room> occupiedRoomList;

    public DischargePatientGUI() {
        roomController = new RoomController();
        initFrame();
        initUI();
        loadOccupiedRooms();
    }

    private void initFrame() {
        setTitle("Discharge Patient");
        setSize(480, 420);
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

        JLabel lblRoom = new JLabel("Occupied Bed/Room:");
        lblRoom.setBounds(40, 20, 130, 25);
        panel.add(lblRoom);

        cmbOccupiedRooms = new JComboBox<>();
        cmbOccupiedRooms.setBounds(180, 20, 240, 25);
        cmbOccupiedRooms.addActionListener(e -> displayRoomDetails());
        panel.add(cmbOccupiedRooms);

        JLabel lblPatID = new JLabel("Admitted Patient ID:");
        lblPatID.setBounds(40, 60, 130, 25);
        panel.add(lblPatID);
        txtPatientID = new JTextField();
        txtPatientID.setBounds(180, 60, 240, 25);
        txtPatientID.setEditable(false);
        panel.add(txtPatientID);

        JLabel lblName = new JLabel("Patient Name:");
        lblName.setBounds(40, 100, 130, 25);
        panel.add(lblName);
        txtPatientName = new JTextField();
        txtPatientName.setBounds(180, 100, 240, 25);
        txtPatientName.setEditable(false);
        panel.add(txtPatientName);

        JLabel lblType = new JLabel("Room / Bed Type:");
        lblType.setBounds(40, 140, 130, 25);
        panel.add(lblType);
        txtRoomType = new JTextField();
        txtRoomType.setBounds(180, 140, 240, 25);
        txtRoomType.setEditable(false);
        panel.add(txtRoomType);

        JLabel lblDate = new JLabel("Admission Date:");
        lblDate.setBounds(40, 180, 130, 25);
        panel.add(lblDate);
        txtAdmissionDate = new JTextField();
        txtAdmissionDate.setBounds(180, 180, 240, 25);
        txtAdmissionDate.setEditable(false);
        panel.add(txtAdmissionDate);

        JLabel lblCharge = new JLabel("Daily Charge (BDT):");
        lblCharge.setBounds(40, 220, 130, 25);
        panel.add(lblCharge);
        txtDailyCharge = new JTextField();
        txtDailyCharge.setBounds(180, 220, 240, 25);
        txtDailyCharge.setEditable(false);
        panel.add(txtDailyCharge);

        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel btnPanel = new JPanel();

        btnDischarge = new JButton("Discharge Patient & Free Bed");
        btnDischarge.addActionListener(this);
        btnPanel.add(btnDischarge);

        btnClear = new JButton("Clear");
        btnClear.addActionListener(this);
        btnPanel.add(btnClear);

        return btnPanel;
    }

    private void loadOccupiedRooms() {
        cmbOccupiedRooms.removeAllItems();
        occupiedRoomList = roomController.getOccupiedRooms();

        if (occupiedRoomList.isEmpty()) {
            cmbOccupiedRooms.addItem("No occupied beds at present");
            btnDischarge.setEnabled(false);
            clearFields();
        } else {
            for (Room r : occupiedRoomList) {
                cmbOccupiedRooms.addItem(r.getRoomID() + " - " + r.getPatientName() + " (" + r.getRoomType() + ")");
            }
            btnDischarge.setEnabled(true);
            displayRoomDetails();
        }
    }

    private void displayRoomDetails() {
        int idx = cmbOccupiedRooms.getSelectedIndex();
        if (occupiedRoomList != null && idx >= 0 && idx < occupiedRoomList.size()) {
            Room r = occupiedRoomList.get(idx);
            txtPatientID.setText(r.getPatientID());
            txtPatientName.setText(r.getPatientName());
            txtRoomType.setText(r.getRoomType());
            txtAdmissionDate.setText(r.getAdmissionDate());
            txtDailyCharge.setText(String.valueOf(r.getDailyCharge()));
        }
    }

    private void clearFields() {
        txtPatientID.setText("");
        txtPatientName.setText("");
        txtRoomType.setText("");
        txtAdmissionDate.setText("");
        txtDailyCharge.setText("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnDischarge) {
            handleDischarge();
        } else if (e.getSource() == btnClear) {
            loadOccupiedRooms();
        }
    }

    private void handleDischarge() {
        int idx = cmbOccupiedRooms.getSelectedIndex();
        if (occupiedRoomList == null || idx < 0 || idx >= occupiedRoomList.size()) {
            JOptionPane.showMessageDialog(this, "Please select an occupied room.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Room room = occupiedRoomList.get(idx);

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Confirm discharge for patient " + room.getPatientName() + " (ID: " + room.getPatientID() + ")?\n" +
                        "Bed " + room.getRoomID() + " will be marked as Available.",
                "Confirm Discharge",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (choice == JOptionPane.YES_OPTION) {
            boolean ok = roomController.dischargePatient(room.getRoomID());
            if (ok) {
                JOptionPane.showMessageDialog(this,
                        "Patient discharged successfully!\nBed " + room.getRoomID() + " is now Available.",
                        "Discharge Completed",
                        JOptionPane.INFORMATION_MESSAGE);
                loadOccupiedRooms();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to discharge patient.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DischargePatientGUI().setVisible(true));
    }
}
