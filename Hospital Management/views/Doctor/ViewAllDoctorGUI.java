package views.Doctor;

import controllers.DoctorController;
import models.Doctor;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class ViewAllDoctorGUI extends JFrame implements ActionListener {

    private JTable table;
    private DefaultTableModel tableModel;
    private JComboBox<String> cmbFilterDepartment;
    private JButton btnRefresh;
    private JButton btnClose;

    private DoctorController doctorController;

    private static final String[] COLUMN_NAMES = {
            "Doctor ID", "Doctor Name", "Gender", "Department", "Room No", "Visiting Hours", "Fee (BDT)", "Phone Number", "Email"
    };

    private static final String[] DEPARTMENTS_FILTER = {
            "All Departments", "Cardiology", "Orthopedics", "Pediatrics", "General Medicine", "Neurology", "ENT", "Dermatology"
    };

    public ViewAllDoctorGUI() {
        doctorController = new DoctorController();
        initFrame();
        initUI();
        loadDoctorData("All Departments");
    }

    private void initFrame() {
        setTitle("Doctor Directory & Schedules");
        setSize(900, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
    }

    private void initUI() {
        // Top Filter Panel
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        topPanel.add(new JLabel("Filter by Department:"));
        cmbFilterDepartment = new JComboBox<>(DEPARTMENTS_FILTER);
        cmbFilterDepartment.addActionListener(this);
        topPanel.add(cmbFilterDepartment);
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
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 12));
        btnRefresh = new JButton("Refresh");
        btnClose = new JButton("Close");

        btnRefresh.addActionListener(this);
        btnClose.addActionListener(this);

        btnPanel.add(btnRefresh);
        btnPanel.add(btnClose);
        add(btnPanel, BorderLayout.SOUTH);
    }

    private void loadDoctorData(String department) {
        tableModel.setRowCount(0);

        List<Doctor> docList = doctorController.getDoctorsByDepartment(department);
        for (Doctor d : docList) {
            Object[] row = {
                    d.getDoctorID(),
                    d.getName(),
                    d.getGender(),
                    d.getDepartment(),
                    d.getRoomNumber(),
                    d.getVisitingHours(),
                    d.getConsultationFee(),
                    d.getPhoneNumber(),
                    d.getEmail()
            };
            tableModel.addRow(row);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == cmbFilterDepartment) {
            String selectedDept = (String) cmbFilterDepartment.getSelectedItem();
            loadDoctorData(selectedDept);
        } else if (e.getSource() == btnRefresh) {
            String selectedDept = (String) cmbFilterDepartment.getSelectedItem();
            loadDoctorData(selectedDept);
            JOptionPane.showMessageDialog(this, "Doctor list refreshed!", "Refreshed", JOptionPane.INFORMATION_MESSAGE);
        } else if (e.getSource() == btnClose) {
            dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ViewAllDoctorGUI().setVisible(true));
    }
}
