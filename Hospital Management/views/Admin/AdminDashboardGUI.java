package views.Admin;

import models.User;
import views.Auth.LoginGUI;
import views.Customer.AddCustomerGUI;
import views.Customer.DeleteCustomerGUI;
import views.Customer.UpdateCustomerGUI;
import views.Customer.ViewAllCustomerGUI;
import views.Staff.AddStaffGUI;
import views.Staff.DeleteStaffGUI;
import views.Staff.UpdateStaffGUI;
import views.Staff.ViewAllStaffGUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AdminDashboardGUI extends JFrame implements ActionListener {

    private User currentUser;

    // Admin buttons
    private JButton btnAddAdmin, btnUpdateAdmin, btnDeleteAdmin, btnViewAdmins;
    // Staff buttons
    private JButton btnAddStaff, btnUpdateStaff, btnDeleteStaff, btnViewStaff;
    // Customer buttons
    private JButton btnAddCustomer, btnUpdateCustomer, btnDeleteCustomer, btnViewCustomers;
    // Navigation
    private JButton btnChangePassword, btnLogout, btnExit;

    public AdminDashboardGUI() {
        this(new User("Admin", "", "admin@hospital.com", 1));
    }

    public AdminDashboardGUI(User user) {
        this.currentUser = user;
        initFrame();
        initUI();
    }

    private void initFrame() {
        setTitle("Admin Dashboard");
        setSize(700, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
    }

    private void initUI() {
        // Top Header
        String uId = (currentUser != null && currentUser.getUserID() != null) ? currentUser.getUserID() : "Admin";
        JLabel lblHeader = new JLabel("Admin Dashboard (Logged in: " + uId + ")", JLabel.CENTER);
        lblHeader.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));
        add(lblHeader, BorderLayout.NORTH);

        // Center: 3 simple columns
        JPanel centerPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        // 1. Admin Column
        JPanel pnlAdmin = new JPanel(new GridLayout(4, 1, 8, 8));
        pnlAdmin.setBorder(BorderFactory.createTitledBorder("Admin Management"));
        btnAddAdmin = new JButton("Add Admin");
        btnUpdateAdmin = new JButton("Update Admin");
        btnDeleteAdmin = new JButton("Delete Admin");
        btnViewAdmins = new JButton("View All Admins");
        btnAddAdmin.addActionListener(this);
        btnUpdateAdmin.addActionListener(this);
        btnDeleteAdmin.addActionListener(this);
        btnViewAdmins.addActionListener(this);
        pnlAdmin.add(btnAddAdmin);
        pnlAdmin.add(btnUpdateAdmin);
        pnlAdmin.add(btnDeleteAdmin);
        pnlAdmin.add(btnViewAdmins);

        // 2. Staff Column
        JPanel pnlStaff = new JPanel(new GridLayout(4, 1, 8, 8));
        pnlStaff.setBorder(BorderFactory.createTitledBorder("Staff Management"));
        btnAddStaff = new JButton("Add Staff");
        btnUpdateStaff = new JButton("Update Staff");
        btnDeleteStaff = new JButton("Delete Staff");
        btnViewStaff = new JButton("View All Staff");
        btnAddStaff.addActionListener(this);
        btnUpdateStaff.addActionListener(this);
        btnDeleteStaff.addActionListener(this);
        btnViewStaff.addActionListener(this);
        pnlStaff.add(btnAddStaff);
        pnlStaff.add(btnUpdateStaff);
        pnlStaff.add(btnDeleteStaff);
        pnlStaff.add(btnViewStaff);

        // 3. Customer Column
        JPanel pnlCustomer = new JPanel(new GridLayout(4, 1, 8, 8));
        pnlCustomer.setBorder(BorderFactory.createTitledBorder("Customer Management"));
        btnAddCustomer = new JButton("Add Customer");
        btnUpdateCustomer = new JButton("Update Customer");
        btnDeleteCustomer = new JButton("Delete Customer");
        btnViewCustomers = new JButton("View All Customers");
        btnAddCustomer.addActionListener(this);
        btnUpdateCustomer.addActionListener(this);
        btnDeleteCustomer.addActionListener(this);
        btnViewCustomers.addActionListener(this);
        pnlCustomer.add(btnAddCustomer);
        pnlCustomer.add(btnUpdateCustomer);
        pnlCustomer.add(btnDeleteCustomer);
        pnlCustomer.add(btnViewCustomers);

        centerPanel.add(pnlAdmin);
        centerPanel.add(pnlStaff);
        centerPanel.add(pnlCustomer);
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

        // Admin actions
        if (src == btnAddAdmin) {
            new AddAdminGUI().setVisible(true);
        } else if (src == btnUpdateAdmin) {
            new UpdateAdminGUI().setVisible(true);
        } else if (src == btnDeleteAdmin) {
            new DeleteAdminGUI().setVisible(true);
        } else if (src == btnViewAdmins) {
            new ViewAllAdminGUI().setVisible(true);
        }
        // Staff actions
        else if (src == btnAddStaff) {
            new AddStaffGUI().setVisible(true);
        } else if (src == btnUpdateStaff) {
            new UpdateStaffGUI().setVisible(true);
        } else if (src == btnDeleteStaff) {
            new DeleteStaffGUI().setVisible(true);
        } else if (src == btnViewStaff) {
            new ViewAllStaffGUI().setVisible(true);
        }
        // Customer actions
        else if (src == btnAddCustomer) {
            new AddCustomerGUI().setVisible(true);
        } else if (src == btnUpdateCustomer) {
            new UpdateCustomerGUI().setVisible(true);
        } else if (src == btnDeleteCustomer) {
            new DeleteCustomerGUI().setVisible(true);
        } else if (src == btnViewCustomers) {
            new ViewAllCustomerGUI().setVisible(true);
        }
        // System actions
        else if (src == btnChangePassword) {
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
        SwingUtilities.invokeLater(() -> new AdminDashboardGUI().setVisible(true));
    }
}
