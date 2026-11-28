package views.Room;

import controllers.CustomerController;
import controllers.RoomController;
import models.Customer;
import models.Room;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.List;

public class AdmitPatientGUI extends JFrame implements ActionListener {

    private JComboBox<String> cmbAvailableRooms;
    private JTextField txtPatientID;
    private JButton btnLookupPatient;
    private JTextField txtPatientName;
    private JTextField txtAdmissionDate;
    private JLabel lblRateDisplay;
    private JButton btnAdmit, btnClear;

    private RoomController roomController;
    private CustomerController customerController;
    private List<Room> availableRoomList;

    public AdmitPatientGUI() {
        this("");
    }

    public AdmitPatientGUI(String prefilledPatientId) {
        roomController = new RoomController();
        customerController = new CustomerController();
        initFrame();
        initUI();
        loadAvailableRooms();
        if (prefilledPatientId != null && !prefilledPatientId.trim().isEmpty()) {
            txtPatientID.setText(prefilledPatientId.trim());
            lookupPatient(prefilledPatientId.trim());
        }
    }

    private void initFrame() {
        setTitle("Admit Patient to Bed / Room");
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

        JLabel lblRoom = new JLabel("Available Bed/Room:");
        lblRoom.setBounds(40, 20, 130, 25);
        panel.add(lblRoom);

        cmbAvailableRooms = new JComboBox<>();
        cmbAvailableRooms.setBounds(180, 20, 240, 25);
        cmbAvailableRooms.addActionListener(e -> updateRateDisplay());
        panel.add(cmbAvailableRooms);

        JLabel lblPat = new JLabel("Patient User ID:");
        lblPat.setBounds(40, 60, 130, 25);
        panel.add(lblPat);

        txtPatientID = new JTextField();
        txtPatientID.setBounds(180, 60, 140, 25);
        panel.add(txtPatientID);

        btnLookupPatient = new JButton("Lookup");
        btnLookupPatient.setBounds(330, 60, 90, 25);
        btnLookupPatient.addActionListener(this);
        panel.add(btnLookupPatient);

        JLabel lblName = new JLabel("Patient Name:");
        lblName.setBounds(40, 100, 130, 25);
        panel.add(lblName);

        txtPatientName = new JTextField();
        txtPatientName.setBounds(180, 100, 240, 25);
        panel.add(txtPatientName);

        JLabel lblDate = new JLabel("Admission Date:");
        lblDate.setBounds(40, 140, 130, 25);
        panel.add(lblDate);

        txtAdmissionDate = new JTextField(LocalDate.now().toString());
        txtAdmissionDate.setBounds(180, 140, 240, 25);
        panel.add(txtAdmissionDate);

        JLabel lblRateTitle = new JLabel("Daily Bed Charge:");
        lblRateTitle.setBounds(40, 180, 130, 25);
        panel.add(lblRateTitle);

        lblRateDisplay = new JLabel("BDT 0.0 / day");
        lblRateDisplay.setFont(new Font("Arial", Font.BOLD, 13));
        lblRateDisplay.setBounds(180, 180, 240, 25);
        panel.add(lblRateDisplay);

        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel btnPanel = new JPanel();

        btnAdmit = new JButton("Admit Patient");
        btnAdmit.addActionListener(this);
        btnPanel.add(btnAdmit);

        btnClear = new JButton("Clear");
        btnClear.addActionListener(this);
        btnPanel.add(btnClear);

        return btnPanel;
    }

    private void loadAvailableRooms() {
        cmbAvailableRooms.removeAllItems();
        availableRoomList = roomController.getAvailableRooms();

        if (availableRoomList.isEmpty()) {
            cmbAvailableRooms.addItem("No available beds");
            btnAdmit.setEnabled(false);
        } else {
            for (Room r : availableRoomList) {
                cmbAvailableRooms.addItem(r.getRoomID() + " - " + r.getRoomType() + " (" + r.getDailyCharge() + " BDT)");
            }
            btnAdmit.setEnabled(true);
            updateRateDisplay();
        }
    }

    private void updateRateDisplay() {
        int idx = cmbAvailableRooms.getSelectedIndex();
        if (availableRoomList != null && idx >= 0 && idx < availableRoomList.size()) {
            Room r = availableRoomList.get(idx);
            lblRateDisplay.setText("BDT " + r.getDailyCharge() + " / day (" + r.getRoomType() + ")");
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnLookupPatient) {
            lookupPatient(txtPatientID.getText().trim());
        } else if (e.getSource() == btnAdmit) {
            handleAdmit();
        } else if (e.getSource() == btnClear) {
            resetForm();
        }
    }

    private void lookupPatient(String pId) {
        if (pId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a Patient User ID.", "Input Required", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Customer c = customerController.getCustomerById(pId);
        if (c != null) {
            txtPatientName.setText(c.getName());
            JOptionPane.showMessageDialog(this, "Patient verified: " + c.getName(), "Patient Found", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "No registered customer/patient found with ID: " + pId, "Not Found", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void handleAdmit() {
        int idx = cmbAvailableRooms.getSelectedIndex();
        if (availableRoomList == null || idx < 0 || idx >= availableRoomList.size()) {
            JOptionPane.showMessageDialog(this, "Please select an available bed.", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Room selectedRoom = availableRoomList.get(idx);
        String pId = txtPatientID.getText().trim();
        String pName = txtPatientName.getText().trim();
        String date = txtAdmissionDate.getText().trim();

        if (pId.isEmpty() || pName.isEmpty() || date.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in patient ID, name, and admission date.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        boolean ok = roomController.admitPatient(selectedRoom.getRoomID(), pId, pName, date);
        if (ok) {
            JOptionPane.showMessageDialog(this,
                    "Patient Admitted Successfully!\n\n" +
                            "Bed/Room: " + selectedRoom.getRoomID() + " (" + selectedRoom.getRoomType() + ")\n" +
                            "Patient: " + pName + " (" + pId + ")\n" +
                            "Date: " + date + "\n" +
                            "Daily Rate: BDT " + selectedRoom.getDailyCharge(),
                    "Admission Successful",
                    JOptionPane.INFORMATION_MESSAGE);
            resetForm();
            loadAvailableRooms();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to allocate room. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void resetForm() {
        txtPatientID.setText("");
        txtPatientName.setText("");
        txtAdmissionDate.setText(LocalDate.now().toString());
        loadAvailableRooms();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AdmitPatientGUI().setVisible(true));
    }
}
