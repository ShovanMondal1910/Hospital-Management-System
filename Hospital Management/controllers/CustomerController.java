package controllers;

import models.Customer;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class CustomerController {

    private String customerFilePath = "Hospital Management/controllers/data/Customers.txt";
    private String userFilePath = "Hospital Management/controllers/data/Users.txt";

    public CustomerController() {
        // Adjust paths if executed directly from inside the "Hospital Management" directory
        if (!new File("Hospital Management").exists()) {
            customerFilePath = "controllers/data/Customers.txt";
            userFilePath = "controllers/data/Users.txt";
        }
    }

    // Add a new Customer to both Users.txt (Role: 3) and Customers.txt
    public boolean addCustomer(Customer customer) {
        if (customer == null) {
            return false;
        }

        // Store user authentication data in Users.txt (format: userID, password, email, role=3)
        boolean userSaved = FileIO.appendToFile(userFilePath, customer.toStringUser());

        // Store customer profile data in Customers.txt (format: userID, name, gender, nid, address, phone, email, customerType)
        boolean customerSaved = FileIO.appendToFile(customerFilePath, customer.toStringCustomer());

        return userSaved && customerSaved;
    }

    // Find and load Customer details by User ID
    public Customer getCustomerById(String userID) {
        if (userID == null || userID.trim().isEmpty()) {
            return null;
        }

        List<String> customerLines = FileIO.readFile(customerFilePath);
        for (String line : customerLines) {
            Customer customer = parseCustomerLine(line);
            if (customer != null && customer.getUserID().equalsIgnoreCase(userID.trim())) {
                attachPassword(customer);
                return customer;
            }
        }
        return null;
    }

    // Get all Customer records from Customers.txt
    public List<Customer> getAllCustomers() {
        List<Customer> list = new ArrayList<>();
        List<String> customerLines = FileIO.readFile(customerFilePath);

        for (String line : customerLines) {
            Customer customer = parseCustomerLine(line);
            if (customer != null) {
                list.add(customer);
            }
        }
        return list;
    }

    // Update existing Customer record in both Customers.txt and Users.txt
    // Preserves existing password in Users.txt (password cannot be changed here)
    public boolean updateCustomer(Customer updatedCustomer) {
        if (updatedCustomer == null || updatedCustomer.getUserID() == null) {
            return false;
        }

        String targetId = updatedCustomer.getUserID().trim();

        // 1. Update Customers.txt
        List<String> customerLines = FileIO.readFile(customerFilePath);
        boolean customerFound = false;
        for (int i = 0; i < customerLines.size(); i++) {
            Customer customer = parseCustomerLine(customerLines.get(i));
            if (customer != null && customer.getUserID().equalsIgnoreCase(targetId)) {
                customerLines.set(i, updatedCustomer.toStringCustomer());
                customerFound = true;
                break;
            }
        }

        // 2. Update Users.txt (Preserve original password)
        List<String> userLines = FileIO.readFile(userFilePath);
        boolean userFound = false;
        for (int i = 0; i < userLines.size(); i++) {
            String line = userLines.get(i);
            String uId = "";
            String existingPassword = "";

            if (line.contains("User ID:")) {
                uId = extractValue(line, "User ID:");
                existingPassword = extractValue(line, "Password:");
            } else {
                String[] parts = line.split(",");
                if (parts.length > 0) uId = parts[0].trim();
                if (parts.length > 1) existingPassword = parts[1].trim();
            }

            if (uId.equalsIgnoreCase(targetId)) {
                updatedCustomer.setPassword(existingPassword); // Retain original password
                userLines.set(i, updatedCustomer.toStringUser());
                userFound = true;
                break;
            }
        }

        if (customerFound && userFound) {
            return FileIO.writeFile(customerFilePath, customerLines) && FileIO.writeFile(userFilePath, userLines);
        }

        return false;
    }

    // Delete a Customer record from both Customers.txt and Users.txt
    public boolean deleteCustomer(String userID) {
        if (userID == null || userID.trim().isEmpty()) {
            return false;
        }

        String targetId = userID.trim();

        // 1. Remove from Customers.txt
        List<String> customerLines = FileIO.readFile(customerFilePath);
        boolean customerFound = false;
        List<String> updatedCustomerLines = new ArrayList<>();
        for (String line : customerLines) {
            Customer c = parseCustomerLine(line);
            if (c != null && c.getUserID().equalsIgnoreCase(targetId)) {
                customerFound = true;
            } else {
                updatedCustomerLines.add(line);
            }
        }

        // 2. Remove from Users.txt
        List<String> userLines = FileIO.readFile(userFilePath);
        boolean userFound = false;
        List<String> updatedUserLines = new ArrayList<>();
        for (String line : userLines) {
            String uId = "";
            if (line.contains("User ID:")) {
                uId = extractValue(line, "User ID:");
            } else {
                String[] parts = line.split(",");
                if (parts.length > 0) uId = parts[0].trim();
            }

            if (uId.equalsIgnoreCase(targetId)) {
                userFound = true;
            } else {
                updatedUserLines.add(line);
            }
        }

        if (customerFound || userFound) {
            boolean custFileUpdated = FileIO.writeFile(customerFilePath, updatedCustomerLines);
            boolean userFileUpdated = FileIO.writeFile(userFilePath, updatedUserLines);
            return custFileUpdated && userFileUpdated;
        }

        return false;
    }

    // Parse a line from Customers.txt supporting commas inside Address
    private Customer parseCustomerLine(String line) {
        if (line == null || line.trim().isEmpty()) {
            return null;
        }

        if (line.contains("User ID:")) {
            String userID = extractValue(line, "User ID:");
            String name = extractValue(line, "Name:");
            String gender = extractValue(line, "Gender:");
            String nid = extractValue(line, "NID:");
            String address = extractValue(line, "Address:");
            String phone = extractValue(line, "Phone Number:");
            String email = extractValue(line, "Email:");
            String customerType = extractValue(line, "Customer Type:");
            if (customerType.isEmpty()) {
                customerType = extractValue(line, "Join As:");
            }
            return new Customer(userID, name, gender, nid, address, phone, email, customerType);
        } else {
            String[] parts = line.split(",");
            if (parts.length >= 8) {
                // Fixed positions from the start
                String userID = parts[0].trim();
                String name = parts[1].trim();
                String gender = parts[2].trim();
                String nid = parts[3].trim();

                // Fixed positions from the end
                String customerType = parts[parts.length - 1].trim();
                String email = parts[parts.length - 2].trim();
                String phone = parts[parts.length - 3].trim();

                // All elements between index 4 and (length - 4) belong to Address
                StringBuilder addressBuilder = new StringBuilder();
                for (int i = 4; i <= parts.length - 4; i++) {
                    if (addressBuilder.length() > 0) {
                        addressBuilder.append(", ");
                    }
                    addressBuilder.append(parts[i].trim());
                }
                String address = addressBuilder.toString();

                return new Customer(userID, name, gender, nid, address, phone, email, customerType);
            }
        }
        return null;
    }

    // Attach password from Users.txt to a Customer object
    private void attachPassword(Customer customer) {
        List<String> userLines = FileIO.readFile(userFilePath);
        for (String line : userLines) {
            String uId = "";
            String pass = "";

            if (line.contains("User ID:")) {
                uId = extractValue(line, "User ID:");
                pass = extractValue(line, "Password:");
            } else {
                String[] parts = line.split(",");
                if (parts.length > 0) uId = parts[0].trim();
                if (parts.length > 1) pass = parts[1].trim();
            }

            if (uId.equalsIgnoreCase(customer.getUserID())) {
                customer.setPassword(pass);
                break;
            }
        }
    }

    // Helper to extract a value following a specific label
    private String extractValue(String line, String label) {
        int startIndex = line.indexOf(label);
        if (startIndex == -1) {
            return "";
        }
        startIndex += label.length();

        int endIndex = line.indexOf(", ", startIndex);
        if (endIndex == -1) {
            endIndex = line.length();
        }

        return line.substring(startIndex, endIndex).trim();
    }
}
