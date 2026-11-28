package views.Staff;

import models.User;
import views.Appointment.BookAppointmentGUI;
import views.Appointment.RescheduleAppointmentGUI;
import views.Appointment.ViewAllAppointmentsGUI;
import views.Auth.LoginGUI;
import views.Customer.AddCustomerGUI;
import views.Customer.DeleteCustomerGUI;
import views.Customer.UpdateCustomerGUI;
import views.Customer.ViewAllCustomerGUI;
import views.Doctor.ViewAllDoctorGUI;
import views.Room.AdmitPatientGUI;
import views.Room.DischargePatientGUI;
import views.Room.ManageRoomsGUI;
import views.Room.ViewAllRoomsGUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StaffDashboardGUI extends JFrame implements ActionListener {

    private User currentUser;

    // Left Column: Patient & Bed Allocation
    private JButton btnAddCustomer, btnUpdateCustomer, btnDeleteCustomer, btnViewCustomers;
    private JButton btnAdmitPatient, btnDischargePatient;

    // Right Column: Appointments, Doctors, and Rooms
    private JButton btnViewDoctors, btnBookAppointment, btnManageAppointments, btnRescheduleAppointment;
    private JButton btnViewRooms, btnManageRooms;

    // Bottom Navigation
    private JButton btnChangePassword, btnLogout, btnExit;

    public StaffDashboardGUI() {
        this(new User("Staff", "", "staff@hospital.com", 2));
    }

    public StaffDashboardGUI(User user) {
        this.currentUser = user;
        initFrame();
        initUI();
    }

    private void initFrame() {
        setTitle("Staff Dashboard");
        setSize(700, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
    }

    private void initUI() {
        // Top Header
        String uId = (currentUser != null && currentUser.getUserID() != null) ? currentUser.getUserID() : "Staff";
        JLabel lblHeader = new JLabel("Staff Dashboard (Logged in: " + uId + ")", JLabel.CENTER);
        lblHeader.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));
        add(lblHeader, BorderLayout.NORTH);

        // Center Panel: 2 Columns
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 15, 10));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // 1. Patient & Bed Allocation Column
        JPanel pnlPatientBeds = new JPanel(new GridLayout(6, 1, 8, 8));
        pnlPatientBeds.setBorder(BorderFactory.createTitledBorder("Patients & Bed Allocation"));

        btnAddCustomer = new JButton("Add Customer");
        btnUpdateCustomer = new JButton("Update Customer");
        btnDeleteCustomer = new JButton("Delete Customer");
        btnViewCustomers = new JButton("View All Customers");
        btnAdmitPatient = new JButton("Admit Patient to Bed");
        btnDischargePatient = new JButton("Discharge Patient");

        btnAddCustomer.addActionListener(this);
        btnUpdateCustomer.addActionListener(this);
        btnDeleteCustomer.addActionListener(this);
        btnViewCustomers.addActionListener(this);
        btnAdmitPatient.addActionListener(this);
        btnDischargePatient.addActionListener(this);

        pnlPatientBeds.add(btnAddCustomer);
        pnlPatientBeds.add(btnUpdateCustomer);
        pnlPatientBeds.add(btnDeleteCustomer);
        pnlPatientBeds.add(btnViewCustomers);
        pnlPatientBeds.add(btnAdmitPatient);
        pnlPatientBeds.add(btnDischargePatient);

        // 2. Doctors, Appointments & Rooms Column
        JPanel pnlAptDoctors = new JPanel(new GridLayout(6, 1, 8, 8));
        pnlAptDoctors.setBorder(BorderFactory.createTitledBorder("Appointments & Rooms"));

        btnViewDoctors = new JButton("View Doctors & Schedules");
        btnBookAppointment = new JButton("Book Patient Appointment");
        btnManageAppointments = new JButton("View All Appointments");
        btnRescheduleAppointment = new JButton("Reschedule Appointment");
        btnViewRooms = new JButton("View Room & Bed Status");
        btnManageRooms = new JButton("Configure Beds / Rooms");

        btnViewDoctors.addActionListener(this);
        btnBookAppointment.addActionListener(this);
        btnManageAppointments.addActionListener(this);
        btnRescheduleAppointment.addActionListener(this);
        btnViewRooms.addActionListener(this);
        btnManageRooms.addActionListener(this);

        pnlAptDoctors.add(btnViewDoctors);
        pnlAptDoctors.add(btnBookAppointment);
        pnlAptDoctors.add(btnManageAppointments);
        pnlAptDoctors.add(btnRescheduleAppointment);
        pnlAptDoctors.add(btnViewRooms);
        pnlAptDoctors.add(btnManageRooms);

        centerPanel.add(pnlPatientBeds);
        centerPanel.add(pnlAptDoctors);
        add(centerPanel, BorderLayout.CENTER);

        // Bottom Bar
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        btnChangePassword = new JButton("Change Password");
        btnLogout = new JButton("Logout");
        btnExit = new JButton("Exit");
        btnChangePassword.addActionListener(this);
        btnLogout.addActionListener(this);
        btnExit.addActionListener(this);
        bottomPanel.add(btnChangePassword);
        bottomPanel.add(btnLogout);
        bottomPanel.add(btnExit);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == btnAddCustomer) {
            new AddCustomerGUI().setVisible(true);
        } else if (src == btnUpdateCustomer) {
            new UpdateCustomerGUI().setVisible(true);
        } else if (src == btnDeleteCustomer) {
            new DeleteCustomerGUI().setVisible(true);
        } else if (src == btnViewCustomers) {
            new ViewAllCustomerGUI().setVisible(true);
        } else if (src == btnAdmitPatient) {
            new AdmitPatientGUI().setVisible(true);
        } else if (src == btnDischargePatient) {
            new DischargePatientGUI().setVisible(true);
        } else if (src == btnViewDoctors) {
            new ViewAllDoctorGUI().setVisible(true);
        } else if (src == btnBookAppointment) {
            new BookAppointmentGUI().setVisible(true);
        } else if (src == btnManageAppointments) {
            new ViewAllAppointmentsGUI().setVisible(true);
        } else if (src == btnRescheduleAppointment) {
            new RescheduleAppointmentGUI().setVisible(true);
        } else if (src == btnViewRooms) {
            new ViewAllRoomsGUI().setVisible(true);
        } else if (src == btnManageRooms) {
            new ManageRoomsGUI().setVisible(true);
        } else if (src == btnChangePassword) {
            String uId = (currentUser != null && currentUser.getUserID() != null) ? currentUser.getUserID() : "";
            new views.Auth.ChangePasswordGUI(uId).setVisible(true);
        } else if (src == btnLogout) {
            dispose();
            new LoginGUI().setVisible(true);
        } else if (src == btnExit) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StaffDashboardGUI().setVisible(true));
    }
}
