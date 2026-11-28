package views.Staff;

import controllers.StaffController;
import models.Staff;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class ViewAllStaffGUI extends JFrame implements ActionListener {

    // UI Components
    private JTable table;
    private DefaultTableModel tableModel;
    private JButton btnRefresh;
    private JButton btnClose;

    // Controller
    private StaffController staffController;

    // Table Column Headers
    private static final String[] COLUMN_NAMES = {
            "User ID", "Full Name", "Gender", "NID", "Address", "Phone Number", "Email", "Join As"
    };

    public ViewAllStaffGUI() {
        staffController = new StaffController();
        initFrame();
        initUI();
        loadStaffData();
    }

    // Frame setup
    private void initFrame() {
        setTitle("View All Staff");
        setSize(850, 480);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
    }

    // Main UI Assembly
    private void initUI() {
        // Top Title
        JLabel lblTitle = new JLabel("Registered Staff Members", JLabel.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));
        add(lblTitle, BorderLayout.NORTH);

        // Center Table inside ScrollPane
        tableModel = new DefaultTableModel(COLUMN_NAMES, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make cells non-editable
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
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        btnRefresh = new JButton("Refresh");
        btnClose = new JButton("Close");

        btnRefresh.addActionListener(this);
        btnClose.addActionListener(this);

        btnPanel.add(btnRefresh);
        btnPanel.add(btnClose);
        add(btnPanel, BorderLayout.SOUTH);
    }

    // Load data from StaffController into JTable
    private void loadStaffData() {
        tableModel.setRowCount(0);

        List<Staff> staffList = staffController.getAllStaff();
        for (Staff s : staffList) {
            Object[] row = {
                    s.getUserID(),
                    s.getName(),
                    s.getGender(),
                    s.getNID(),
                    s.getAddress(),
                    s.getPhoneNumber(),
                    s.getEmail(),
                    s.getJoinAs()
            };
            tableModel.addRow(row);
        }
    }

    // Event Handling
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnRefresh) {
            loadStaffData();
            JOptionPane.showMessageDialog(this, "Staff data refreshed!", "Refresh", JOptionPane.INFORMATION_MESSAGE);
        } else if (e.getSource() == btnClose) {
            dispose();
        }
    }

    // Standalone Runner
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ViewAllStaffGUI().setVisible(true));
    }
}
