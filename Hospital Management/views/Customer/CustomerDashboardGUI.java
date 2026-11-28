package views.Customer;

import controllers.CustomerController;
import models.Customer;
import models.User;
import views.Appointment.BookAppointmentGUI;
import views.Appointment.CancelAppointmentGUI;
import views.Appointment.RescheduleAppointmentGUI;
import views.Appointment.ViewAllAppointmentsGUI;
import views.Auth.LoginGUI;
import views.Doctor.ViewAllDoctorGUI;
import views.Room.ViewAllRoomsGUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CustomerDashboardGUI extends JFrame implements ActionListener {

    private User currentUser;
    private CustomerController customerController;

    private JButton btnViewProfile;
    private JButton btnUpdateProfile;
    private JButton btnViewDoctors;
    private JButton btnBookAppointment;
    private JButton btnViewMyAppointments;
    private JButton btnRescheduleAppointment;
    private JButton btnViewRooms;
    private JButton btnChangePassword, btnLogout, btnExit;

    public CustomerDashboardGUI() {
        this(new User("Customer", "", "patient@hospital.com", 3));
    }

    public CustomerDashboardGUI(User user) {
        this.currentUser = user;
        this.customerController = new CustomerController();
        initFrame();
        initUI();
    }

    private void initFrame() {
        setTitle("Customer Dashboard");
        setSize(560, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
    }

    private void initUI() {
        // Top Header
        String uId = (currentUser != null && currentUser.getUserID() != null) ? currentUser.getUserID() : "Customer";
        JLabel lblHeader = new JLabel("Customer Portal (Logged in: " + uId + ")", JLabel.CENTER);
        lblHeader.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));
        add(lblHeader, BorderLayout.NORTH);

        // Center Panel: Patient Services & Appointment management
        JPanel centerPanel = new JPanel(new GridLayout(7, 1, 10, 8));
        centerPanel.setBorder(BorderFactory.createTitledBorder("Patient Services & Appointments"));

        btnViewProfile = new JButton("View My Profile");
        btnUpdateProfile = new JButton("Update My Information");
        btnViewDoctors = new JButton("View Doctors & Schedules");
        btnBookAppointment = new JButton("Book Doctor Appointment");
        btnViewMyAppointments = new JButton("View All Appointments");
        btnRescheduleAppointment = new JButton("Reschedule Appointment");
        btnViewRooms = new JButton("View Room & Bed Availability");

        btnViewProfile.addActionListener(this);
        btnUpdateProfile.addActionListener(this);
        btnViewDoctors.addActionListener(this);
        btnBookAppointment.addActionListener(this);
        btnViewMyAppointments.addActionListener(this);
        btnRescheduleAppointment.addActionListener(this);
        btnViewRooms.addActionListener(this);

        centerPanel.add(btnViewProfile);
        centerPanel.add(btnUpdateProfile);
        centerPanel.add(btnViewDoctors);
        centerPanel.add(btnBookAppointment);
        centerPanel.add(btnViewMyAppointments);
        centerPanel.add(btnRescheduleAppointment);
        centerPanel.add(btnViewRooms);

        // Wrapper for padding
        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        centerPanel.setPreferredSize(new Dimension(420, 330));
        wrapper.add(centerPanel);
        add(wrapper, BorderLayout.CENTER);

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

        if (src == btnViewProfile) {
            handleViewProfile();
        } else if (src == btnUpdateProfile) {
            new UpdateCustomerGUI().setVisible(true);
        } else if (src == btnViewDoctors) {
            new ViewAllDoctorGUI().setVisible(true);
        } else if (src == btnBookAppointment) {
            String pId = (currentUser != null && currentUser.getUserID() != null) ? currentUser.getUserID() : "";
            new BookAppointmentGUI(pId).setVisible(true);
        } else if (src == btnViewMyAppointments) {
            new ViewAllAppointmentsGUI().setVisible(true);
        } else if (src == btnRescheduleAppointment) {
            new RescheduleAppointmentGUI().setVisible(true);
        } else if (src == btnViewRooms) {
            new ViewAllRoomsGUI().setVisible(true);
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

    private void handleViewProfile() {
        if (currentUser == null || currentUser.getUserID() == null) {
            JOptionPane.showMessageDialog(this, "No active user session found.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Customer c = customerController.getCustomerById(currentUser.getUserID());
        if (c != null) {
            String details = "User ID: " + c.getUserID() + "\n" +
                    "Full Name: " + c.getName() + "\n" +
                    "Gender: " + c.getGender() + "\n" +
                    "NID: " + c.getNID() + "\n" +
                    "Address: " + c.getAddress() + "\n" +
                    "Phone Number: " + c.getPhoneNumber() + "\n" +
                    "Email: " + c.getEmail() + "\n" +
                    "Customer Type: " + c.getCustomerType();
            JOptionPane.showMessageDialog(this, details, "My Profile", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this,
                    "User ID: " + currentUser.getUserID() + "\nEmail: " + currentUser.getEmail(),
                    "My Profile", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CustomerDashboardGUI().setVisible(true));
    }
}
