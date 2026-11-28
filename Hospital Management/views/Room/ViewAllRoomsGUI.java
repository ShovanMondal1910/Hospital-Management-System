package views.Room;

import controllers.RoomController;
import models.Room;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class ViewAllRoomsGUI extends JFrame implements ActionListener {

    private JTable table;
    private DefaultTableModel tableModel;
    private JComboBox<String> cmbFilterStatus;
    private JButton btnAdmit;
    private JButton btnDischarge;
    private JButton btnToggleMaintenance;
    private JButton btnDeleteRoom;
    private JButton btnRefresh;
    private JButton btnClose;

    private RoomController roomController;

    private static final String[] COLUMN_NAMES = {
            "Room/Bed ID", "Room Type", "Status", "Daily Charge (BDT)", "Patient ID", "Patient Name", "Admission Date"
    };

    private static final String[] STATUS_FILTERS = {
            "All Statuses", "Available", "Occupied", "Maintenance"
    };

    public ViewAllRoomsGUI() {
        roomController = new RoomController();
        initFrame();
        initUI();
        loadRooms("All Statuses");
    }

    private void initFrame() {
        setTitle("Bed & Room / Cabin Allocation Overview");
        setSize(920, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
    }

    private void initUI() {
        // Top Filter Panel
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        topPanel.add(new JLabel("Filter by Bed Status:"));
        cmbFilterStatus = new JComboBox<>(STATUS_FILTERS);
        cmbFilterStatus.addActionListener(this);
        topPanel.add(cmbFilterStatus);
        add(topPanel, BorderLayout.NORTH);

        // Center Table
        tableModel = new DefaultTableModel(COLUMN_NAMES, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        table.setFont(new Font("Arial", Font.PLAIN, 12));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));
        add(scrollPane, BorderLayout.CENTER);

        // Bottom Button Panel
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 12));
        btnAdmit = new JButton("Admit Patient");
        btnDischarge = new JButton("Discharge Selected");
        btnToggleMaintenance = new JButton("Toggle Maintenance");
        btnDeleteRoom = new JButton("Delete Room");
        btnRefresh = new JButton("Refresh");
        btnClose = new JButton("Close");

        btnAdmit.addActionListener(this);
        btnDischarge.addActionListener(this);
        btnToggleMaintenance.addActionListener(this);
        btnDeleteRoom.addActionListener(this);
        btnRefresh.addActionListener(this);
        btnClose.addActionListener(this);

        btnPanel.add(btnAdmit);
        btnPanel.add(btnDischarge);
        btnPanel.add(btnToggleMaintenance);
        btnPanel.add(btnDeleteRoom);
        btnPanel.add(btnRefresh);
        btnPanel.add(btnClose);
        add(btnPanel, BorderLayout.SOUTH);
    }

    private void loadRooms(String status) {
        tableModel.setRowCount(0);

        List<Room> list = roomController.getRoomsByStatus(status);
        for (Room r : list) {
            Object[] row = {
                    r.getRoomID(),
                    r.getRoomType(),
                    r.getStatus(),
                    r.getDailyCharge(),
                    r.getPatientID(),
                    r.getPatientName(),
                    r.getAdmissionDate()
            };
            tableModel.addRow(row);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == cmbFilterStatus) {
            loadRooms((String) cmbFilterStatus.getSelectedItem());
        } else if (e.getSource() == btnRefresh) {
            loadRooms((String) cmbFilterStatus.getSelectedItem());
            JOptionPane.showMessageDialog(this, "Rooms & beds reloaded!", "Refreshed", JOptionPane.INFORMATION_MESSAGE);
        } else if (e.getSource() == btnAdmit) {
            new AdmitPatientGUI().setVisible(true);
        } else if (e.getSource() == btnDischarge) {
            handleDischargeSelected();
        } else if (e.getSource() == btnToggleMaintenance) {
            handleToggleMaintenance();
        } else if (e.getSource() == btnDeleteRoom) {
            int row = table.getSelectedRow();
            if (row != -1) {
                String roomId = (String) tableModel.getValueAt(row, 0);
                new DeleteRoomGUI(roomId).setVisible(true);
            } else {
                new DeleteRoomGUI().setVisible(true);
            }
        } else if (e.getSource() == btnClose) {
            dispose();
        }
    }

    private void handleDischargeSelected() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select an occupied room from the table.", "Selection Required", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String roomId = (String) tableModel.getValueAt(row, 0);
        String status = (String) tableModel.getValueAt(row, 2);
        String patientName = (String) tableModel.getValueAt(row, 5);

        if (!"Occupied".equalsIgnoreCase(status)) {
            JOptionPane.showMessageDialog(this, "Selected bed " + roomId + " is not currently occupied.", "Notice", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Discharge patient " + patientName + " and free Bed " + roomId + "?",
                "Confirm Discharge",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (choice == JOptionPane.YES_OPTION) {
            boolean ok = roomController.dischargePatient(roomId);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Patient discharged! Bed " + roomId + " is now Available.", "Success", JOptionPane.INFORMATION_MESSAGE);
                loadRooms((String) cmbFilterStatus.getSelectedItem());
            }
        }
    }

    private void handleToggleMaintenance() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a bed/room from the table.", "Selection Required", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String roomId = (String) tableModel.getValueAt(row, 0);
        String status = (String) tableModel.getValueAt(row, 2);

        if ("Occupied".equalsIgnoreCase(status)) {
            JOptionPane.showMessageDialog(this, "Cannot put an occupied bed under maintenance. Discharge patient first.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String newStatus = "Maintenance".equalsIgnoreCase(status) ? "Available" : "Maintenance";
        boolean ok = roomController.setRoomStatus(roomId, newStatus);
        if (ok) {
            JOptionPane.showMessageDialog(this, "Bed " + roomId + " status changed to: " + newStatus, "Status Updated", JOptionPane.INFORMATION_MESSAGE);
            loadRooms((String) cmbFilterStatus.getSelectedItem());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ViewAllRoomsGUI().setVisible(true));
    }
}
