package views.Appointment;

import controllers.AppointmentController;
import models.Appointment;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class ViewAllAppointmentsGUI extends JFrame implements ActionListener {

    private JTable table;
    private DefaultTableModel tableModel;
    private JComboBox<String> cmbFilterStatus;
    private JButton btnRefresh;
    private JButton btnMarkCompleted;
    private JButton btnCancelSelected;
    private JButton btnClose;

    private AppointmentController appointmentController;

    private static final String[] COLUMN_NAMES = {
            "Appointment ID", "Patient ID", "Doctor ID", "Doctor Name", "Department", "Date", "Time Slot", "Status"
    };

    private static final String[] STATUS_FILTERS = {
            "All Statuses", "Pending", "Completed", "Cancelled"
    };

    public ViewAllAppointmentsGUI() {
        appointmentController = new AppointmentController();
        initFrame();
        initUI();
        loadAppointments("All Statuses");
    }

    private void initFrame() {
        setTitle("View All Appointments");
        setSize(920, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
    }

    private void initUI() {
        // Top Filter Panel
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        topPanel.add(new JLabel("Filter by Status:"));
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
        btnRefresh = new JButton("Refresh");
        btnMarkCompleted = new JButton("Mark Completed");
        btnCancelSelected = new JButton("Cancel Selected");
        btnClose = new JButton("Close");

        btnRefresh.addActionListener(this);
        btnMarkCompleted.addActionListener(this);
        btnCancelSelected.addActionListener(this);
        btnClose.addActionListener(this);

        btnPanel.add(btnRefresh);
        btnPanel.add(btnMarkCompleted);
        btnPanel.add(btnCancelSelected);
        btnPanel.add(btnClose);
        add(btnPanel, BorderLayout.SOUTH);
    }

    private void loadAppointments(String statusFilter) {
        tableModel.setRowCount(0);

        List<Appointment> list = appointmentController.getAppointmentsByStatus(statusFilter);
        for (Appointment a : list) {
            Object[] row = {
                    a.getAppointmentID(),
                    a.getPatientID(),
                    a.getDoctorID(),
                    a.getDoctorName(),
                    a.getDepartment(),
                    a.getDate(),
                    a.getTimeSlot(),
                    a.getStatus()
            };
            tableModel.addRow(row);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == cmbFilterStatus) {
            String status = (String) cmbFilterStatus.getSelectedItem();
            loadAppointments(status);
        } else if (e.getSource() == btnRefresh) {
            String status = (String) cmbFilterStatus.getSelectedItem();
            loadAppointments(status);
            JOptionPane.showMessageDialog(this, "Appointments reloaded!", "Refreshed", JOptionPane.INFORMATION_MESSAGE);
        } else if (e.getSource() == btnMarkCompleted) {
            handleStatusUpdate("Completed");
        } else if (e.getSource() == btnCancelSelected) {
            handleStatusUpdate("Cancelled");
        } else if (e.getSource() == btnClose) {
            dispose();
        }
    }

    private void handleStatusUpdate(String newStatus) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an appointment from the table first.", "Selection Required", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String aptId = (String) tableModel.getValueAt(selectedRow, 0);

        boolean ok = false;
        if ("Completed".equalsIgnoreCase(newStatus)) {
            ok = appointmentController.completeAppointment(aptId);
        } else if ("Cancelled".equalsIgnoreCase(newStatus)) {
            ok = appointmentController.cancelAppointment(aptId);
        }

        if (ok) {
            JOptionPane.showMessageDialog(this, "Appointment " + aptId + " marked as " + newStatus + ".", "Status Updated", JOptionPane.INFORMATION_MESSAGE);
            loadAppointments((String) cmbFilterStatus.getSelectedItem());
        } else {
            JOptionPane.showMessageDialog(this, "Failed to update appointment status.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ViewAllAppointmentsGUI().setVisible(true));
    }
}
