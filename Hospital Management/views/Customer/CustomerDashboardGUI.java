package views.Customer;

import controllers.CustomerController;
import models.Customer;
import models.User;
import views.Auth.LoginGUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CustomerDashboardGUI extends JFrame implements ActionListener {

    private User currentUser;
    private CustomerController customerController;

    private JButton btnViewProfile;
    private JButton btnUpdateProfile;
    private JButton btnViewPatients;
    private JButton btnChangePassword;
    private JButton btnLogout, btnExit;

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
        setSize(500, 350);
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

        // Center Panel: Simple Customer actions
        JPanel centerPanel = new JPanel(new GridLayout(3, 1, 10, 12));
        centerPanel.setBorder(BorderFactory.createTitledBorder("My Account"));

        btnViewProfile = new JButton("View My Profile");
        btnUpdateProfile = new JButton("Update My Information");
        btnViewPatients = new JButton("View Customer Directory");

        btnViewProfile.addActionListener(this);
        btnUpdateProfile.addActionListener(this);
        btnViewPatients.addActionListener(this);

        centerPanel.add(btnViewProfile);
        centerPanel.add(btnUpdateProfile);
        centerPanel.add(btnViewPatients);

        // Wrapper for padding
        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        centerPanel.setPreferredSize(new Dimension(360, 160));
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
        } else if (src == btnViewPatients) {
            new ViewAllCustomerGUI().setVisible(true);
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
