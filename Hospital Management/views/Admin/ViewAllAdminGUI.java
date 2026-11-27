package views.Admin;

import controllers.AdminController;
import models.Admin;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class ViewAllAdminGUI extends JFrame implements ActionListener {

    // UI Components
    private JTable table;
    private DefaultTableModel tableModel;
    private JButton btnRefresh;
    private JButton btnClose;

    // Controller
    private AdminController adminController;

    // Table Column Headers
    private static final String[] COLUMN_NAMES = {
            "User ID", "Full Name", "Gender", "NID", "Address", "Phone Number", "Email", "Join As"
    };

    public ViewAllAdminGUI() {
        adminController = new AdminController();
        initFrame();
        initUI();
        loadAdminData();
    }

    // Frame setup (Encapsulation)
    private void initFrame() {
        setTitle("View All Admins");
        setSize(850, 480);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
    }

    // Main UI Assembly
    private void initUI() {
        // Top Title
        JLabel lblTitle = new JLabel("Registered Admins", JLabel.CENTER);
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

    // Load data from AdminController into JTable
    private void loadAdminData() {
        // Clear existing table rows
        tableModel.setRowCount(0);

        List<Admin> adminList = adminController.getAllAdmins();
        for (Admin a : adminList) {
            Object[] row = {
                    a.getUserID(),
                    a.getName(),
                    a.getGender(),
                    a.getNID(),
                    a.getAddress(),
                    a.getPhoneNumber(),
                    a.getEmail(),
                    a.getJoinAs()
            };
            tableModel.addRow(row);
        }
    }

    // Polymorphic Event Handling
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnRefresh) {
            loadAdminData();
            JOptionPane.showMessageDialog(this, "Table data refreshed!", "Refresh", JOptionPane.INFORMATION_MESSAGE);
        } else if (e.getSource() == btnClose) {
            dispose();
        }
    }

    // Standalone Runner for Testing
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ViewAllAdminGUI().setVisible(true));
    }
}
