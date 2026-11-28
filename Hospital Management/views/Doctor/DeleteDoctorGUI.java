package views.Doctor;

import controllers.DoctorController;
import models.Doctor;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DeleteDoctorGUI extends JFrame implements ActionListener {

    private JTextField txtDoctorID;
    private JButton btnSearch;
    private JTextField txtEmail;
    private JTextField txtName;
    private JTextField txtGender;
    private JTextField txtPhone;
    private JTextField txtDepartment;
    private JTextField txtRoom;
    private JTextField txtHours;
    private JTextField txtFee;
    private JButton btnDelete, btnClear;

    private String loadedDoctorID = null;
    private DoctorController doctorController;

    public DeleteDoctorGUI() {
        doctorController = new DoctorController();
        initFrame();
        initUI();
    }

    private void initFrame() {
        setTitle("Delete Doctor");
        setSize(450, 480);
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

        JLabel lblID = new JLabel("Doctor ID:");
        lblID.setBounds(40, 15, 110, 25);
        panel.add(lblID);

        txtDoctorID = new JTextField();
        txtDoctorID.setBounds(160, 15, 140, 25);
        panel.add(txtDoctorID);

        btnSearch = new JButton("Search");
        btnSearch.setBounds(310, 15, 80, 25);
        btnSearch.addActionListener(this);
        panel.add(btnSearch);

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(40, 50, 110, 25);
        panel.add(lblEmail);
        txtEmail = new JTextField();
        txtEmail.setBounds(160, 50, 230, 25);
        txtEmail.setEditable(false);
        panel.add(txtEmail);

        JLabel lblName = new JLabel("Doctor Name:");
        lblName.setBounds(40, 85, 110, 25);
        panel.add(lblName);
        txtName = new JTextField();
        txtName.setBounds(160, 85, 230, 25);
        txtName.setEditable(false);
        panel.add(txtName);

        JLabel lblGender = new JLabel("Gender:");
        lblGender.setBounds(40, 120, 110, 25);
        panel.add(lblGender);
        txtGender = new JTextField();
        txtGender.setBounds(160, 120, 230, 25);
        txtGender.setEditable(false);
        panel.add(txtGender);

        JLabel lblPhone = new JLabel("Phone Number:");
        lblPhone.setBounds(40, 155, 110, 25);
        panel.add(lblPhone);
        txtPhone = new JTextField();
        txtPhone.setBounds(160, 155, 230, 25);
        txtPhone.setEditable(false);
        panel.add(txtPhone);

        JLabel lblDept = new JLabel("Department:");
        lblDept.setBounds(40, 190, 110, 25);
        panel.add(lblDept);
        txtDepartment = new JTextField();
        txtDepartment.setBounds(160, 190, 230, 25);
        txtDepartment.setEditable(false);
        panel.add(txtDepartment);

        JLabel lblRoom = new JLabel("Room Number:");
        lblRoom.setBounds(40, 225, 110, 25);
        panel.add(lblRoom);
        txtRoom = new JTextField();
        txtRoom.setBounds(160, 225, 230, 25);
        txtRoom.setEditable(false);
        panel.add(txtRoom);

        JLabel lblHours = new JLabel("Visiting Hours:");
        lblHours.setBounds(40, 260, 110, 25);
        panel.add(lblHours);
        txtHours = new JTextField();
        txtHours.setBounds(160, 260, 230, 25);
        txtHours.setEditable(false);
        panel.add(txtHours);

        JLabel lblFee = new JLabel("Consultation Fee:");
        lblFee.setBounds(40, 295, 110, 25);
        panel.add(lblFee);
        txtFee = new JTextField();
        txtFee.setBounds(160, 295, 230, 25);
        txtFee.setEditable(false);
        panel.add(txtFee);

        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel btnPanel = new JPanel();

        btnDelete = new JButton("Delete Doctor");
        btnDelete.setEnabled(false);
        btnDelete.addActionListener(this);
        btnPanel.add(btnDelete);

        btnClear = new JButton("Clear");
        btnClear.addActionListener(this);
        btnPanel.add(btnClear);

        return btnPanel;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSearch) {
            handleSearchDoctor();
        } else if (e.getSource() == btnDelete) {
            handleDeleteDoctor();
        } else if (e.getSource() == btnClear) {
            resetForm();
        }
    }

    private void handleSearchDoctor() {
        String docId = txtDoctorID.getText().trim();
        if (docId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a Doctor ID to search.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Doctor doc = doctorController.getDoctorById(docId);
        if (doc != null) {
            loadedDoctorID = doc.getDoctorID();
            txtEmail.setText(doc.getEmail());
            txtName.setText(doc.getName());
            txtGender.setText(doc.getGender());
            txtPhone.setText(doc.getPhoneNumber());
            txtDepartment.setText(doc.getDepartment());
            txtRoom.setText(doc.getRoomNumber());
            txtHours.setText(doc.getVisitingHours());
            txtFee.setText(String.valueOf(doc.getConsultationFee()));

            txtDoctorID.setEditable(false);
            btnDelete.setEnabled(true);
            JOptionPane.showMessageDialog(this, "Doctor record found! Click Delete to proceed.", "Found", JOptionPane.INFORMATION_MESSAGE);
        } else {
            resetForm();
            JOptionPane.showMessageDialog(this, "No Doctor found with ID: " + docId, "Not Found", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleDeleteDoctor() {
        if (loadedDoctorID == null || loadedDoctorID.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please search and load a Doctor record first.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to permanently delete Doctor ID: " + loadedDoctorID + " (" + txtName.getText() + ")?",
                "Confirm Deletion",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (choice == JOptionPane.YES_OPTION) {
            boolean deleted = doctorController.deleteDoctor(loadedDoctorID);
            if (deleted) {
                JOptionPane.showMessageDialog(this, "Doctor deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                resetForm();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete Doctor record.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void resetForm() {
        loadedDoctorID = null;
        txtDoctorID.setText("");
        txtDoctorID.setEditable(true);
        txtEmail.setText("");
        txtName.setText("");
        txtGender.setText("");
        txtPhone.setText("");
        txtDepartment.setText("");
        txtRoom.setText("");
        txtHours.setText("");
        txtFee.setText("");
        btnDelete.setEnabled(false);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DeleteDoctorGUI().setVisible(true));
    }
}
