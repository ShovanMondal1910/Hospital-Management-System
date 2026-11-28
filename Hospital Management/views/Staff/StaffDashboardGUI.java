package views.Staff;

import models.User;
import views.Auth.LoginGUI;
import views.Customer.AddCustomerGUI;
import views.Customer.DeleteCustomerGUI;
import views.Customer.UpdateCustomerGUI;
import views.Customer.ViewAllCustomerGUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StaffDashboardGUI extends JFrame implements ActionListener {

    private User currentUser;

    // Buttons
    private JButton btnAddCustomer, btnUpdateCustomer, btnDeleteCustomer, btnViewCustomers;
    private JButton btnViewStaff;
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
        setSize(500, 380);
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

        // Center Panel: Simple Customer/Patient operations
        JPanel centerPanel = new JPanel(new GridLayout(5, 1, 10, 10));
        centerPanel.setBorder(BorderFactory.createTitledBorder("Customer / Patient Operations"));

        btnAddCustomer = new JButton("Add Customer");
        btnUpdateCustomer = new JButton("Update Customer");
        btnDeleteCustomer = new JButton("Delete Customer");
        btnViewCustomers = new JButton("View All Customers");
        btnViewStaff = new JButton("View Staff List");

        btnAddCustomer.addActionListener(this);
        btnUpdateCustomer.addActionListener(this);
        btnDeleteCustomer.addActionListener(this);
        btnViewCustomers.addActionListener(this);
        btnViewStaff.addActionListener(this);

        centerPanel.add(btnAddCustomer);
        centerPanel.add(btnUpdateCustomer);
        centerPanel.add(btnDeleteCustomer);
        centerPanel.add(btnViewCustomers);
        centerPanel.add(btnViewStaff);

        // Wrapper for padding
        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        centerPanel.setPreferredSize(new Dimension(380, 220));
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

        if (src == btnAddCustomer) {
            new AddCustomerGUI().setVisible(true);
        } else if (src == btnUpdateCustomer) {
            new UpdateCustomerGUI().setVisible(true);
        } else if (src == btnDeleteCustomer) {
            new DeleteCustomerGUI().setVisible(true);
        } else if (src == btnViewCustomers) {
            new ViewAllCustomerGUI().setVisible(true);
        } else if (src == btnViewStaff) {
            new ViewAllStaffGUI().setVisible(true);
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
