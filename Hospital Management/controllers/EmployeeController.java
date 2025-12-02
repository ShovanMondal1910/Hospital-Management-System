package controllers;

import models.Employee;
import java.util.ArrayList;
import java.util.List;

public class EmployeeController {
    private static final String EMPLOYEE_FILE = "controllers/data/Employees.txt";
    private static final String USER_FILE = "controllers/data/Users.txt";

    public EmployeeController() {
    }
    
    // Generate a unique Employee ID in format E-XXXXX
    public String generateEmployeeID() {
        try {
            List<String> lines = FileIO.readFile(EMPLOYEE_FILE);
            int maxID = 10000; // Starting ID (E-10000)
            
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length > 0) {
                    try {
                        // Extract numeric part from employee ID (format: E-XXXXX)
                        String idStr = data[0].replaceAll("[^0-9]", "");
                        if (!idStr.isEmpty()) {
                            int currentID = Integer.parseInt(idStr);
                            if (currentID > maxID) {
                                maxID = currentID;
                            }
                        }
                    } catch (NumberFormatException e) {
                        // Skip if ID format is not numeric
                        continue;
                    }
                }
            }
            
            // Generate next ID in format E-XXXXX (5 digits)
            return String.format("E-%05d", maxID + 128);
            
        } catch (Exception e) {
            // If file doesn't exist or error occurs, start with E-10000
            return "E-10000";
        }
    }
    
    // Check if Employee ID already exists
    public boolean isEmployeeIDExists(String employeeID) {
        try {
            List<String> lines = FileIO.readFile(EMPLOYEE_FILE);
            
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length > 0 && data[0].equals(employeeID)) {
                    return true;
                }
            }
            return false;

        } catch (Exception e) {
            return false;
        }
    }

    // INSERT - Add a new employee
    public synchronized boolean insertEmployee(Employee employee, String password) {
        try {
            // Check if employee ID already exists
            if (isEmployeeIDExists(employee.getuserID())) {
                System.err.println("Employee ID already exists: " + employee.getuserID());
                return false;
            }

            String employeeData = employee.getuserID() + "," +
                                employee.getName() + "," +
                                employee.getDateOfBirth() + "," +
                                employee.getGender() + "," +
                                employee.getBloodGroup() + "," +
                                employee.getNID() + "," +
                                employee.getEducation() + "," +
                                employee.getSpecialization() + "," +
                                employee.getAddress() + "," +
                                employee.getCounty() + "," +
                                employee.getPhoneNumber() + "," +
                                employee.getEmail() + "," +
                                employee.getFatherName() + "," +
                                employee.getFatherNID() + "," +
                                employee.getMotherName() + "," +
                                employee.getMotherNID() + "," +
                                employee.getMaritalStatus() + "," +
                                employee.getReligion() + "," +
                                employee.getJoinAs() + "," +
                                employee.getPhoto() + "," +
                                employee.getSignature();
            
            FileIO.appendToFile(EMPLOYEE_FILE, employeeData);

            String userData = employee.getuserID() + "," +
                            password + "," +
                            employee.getEmail() + "," +
                            "2";
            
            FileIO.appendToFile(USER_FILE, userData);

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // SEARCH - Find employee by ID
    public Employee searchEmployee(String userID) {
        try {
            List<String> lines = FileIO.readFile(EMPLOYEE_FILE);
            
            for (String line : lines) {
                String[] data = line.split(",");
                if (data.length > 0 && data[0].equals(userID)) {
                    Employee employee = new Employee();
                    return employee.fromEmployee(line);
                }
            }
            return null;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // UPDATE - Update existing employee
    public boolean updateEmployee(Employee employee) {
        try {
            List<String> employeeLines = FileIO.readFile(EMPLOYEE_FILE);
            boolean found = false;
            
            for (int i = 0; i < employeeLines.size(); i++) {
                String[] data = employeeLines.get(i).split(",");
                if (data.length > 0 && data[0].equals(employee.getuserID())) {
                    String updatedData = employee.getuserID() + "," +
                                       employee.getName() + "," +
                                       employee.getDateOfBirth() + "," +
                                       employee.getGender() + "," +
                                       employee.getBloodGroup() + "," +
                                       employee.getNID() + "," +
                                       employee.getEducation() + "," +
                                       employee.getSpecialization() + "," +
                                       employee.getAddress() + "," +
                                       employee.getCounty() + "," +
                                       employee.getPhoneNumber() + "," +
                                       employee.getEmail() + "," +
                                       employee.getFatherName() + "," +
                                       employee.getFatherNID() + "," +
                                       employee.getMotherName() + "," +
                                       employee.getMotherNID() + "," +
                                       employee.getMaritalStatus() + "," +
                                       employee.getReligion() + "," +
                                       employee.getJoinAs() + "," +
                                       employee.getPhoto() + "," +
                                       employee.getSignature();
                    
                    employeeLines.set(i, updatedData);
                    found = true;
                    break;
                }
            }
            
            if (found) {
                FileIO.writeFile(EMPLOYEE_FILE, employeeLines);
                
                List<String> userLines = FileIO.readFile(USER_FILE);
                for (int i = 0; i < userLines.size(); i++) {
                    String[] userData = userLines.get(i).split(",");
                    if (userData.length > 0 && userData[0].equals(employee.getuserID())) {
                        String updatedUser = userData[0] + "," +
                                           userData[1] + "," +
                                           employee.getEmail() + "," +
                                           userData[3];
                        userLines.set(i, updatedUser);
                        break;
                    }
                }
                FileIO.writeFile(USER_FILE, userLines);
            }
            
            return found;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // DELETE - Remove employee by ID
    public boolean deleteEmployee(String userID) {
        try {
            List<String> employeeLines = FileIO.readFile(EMPLOYEE_FILE);
            boolean removed = false;
            
            for (int i = 0; i < employeeLines.size(); i++) {
                String[] data = employeeLines.get(i).split(",");
                if (data.length > 0 && data[0].equals(userID)) {
                    employeeLines.remove(i);
                    removed = true;
                    break;
                }
            }
            
            if (removed) {
                FileIO.writeFile(EMPLOYEE_FILE, employeeLines);
                
                List<String> userLines = FileIO.readFile(USER_FILE);
                for (int i = 0; i < userLines.size(); i++) {
                    String[] userData = userLines.get(i).split(",");
                    if (userData.length > 0 && userData[0].equals(userID)) {
                        userLines.remove(i);
                        break;
                    }
                }
                FileIO.writeFile(USER_FILE, userLines);
            }
            
            return removed;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get all employees
    public List<Employee> getAllEmployees() {
        List<Employee> employees = new ArrayList<>();
        
        try {
            List<String> lines = FileIO.readFile(EMPLOYEE_FILE);
            
            for (String line : lines) {
                Employee employee = new Employee();
                employees.add(employee.fromEmployee(line));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return employees;
    }

    // Search employees by name (partial match)
    public List<Employee> searchEmployeesByName(String name) {
        List<Employee> employees = new ArrayList<>();
        
        try {
            List<String> lines = FileIO.readFile(EMPLOYEE_FILE);
            
            for (String line : lines) {
                String[] data = line.split(",");
                if (data.length > 1 && data[1].toLowerCase().contains(name.toLowerCase())) {
                    Employee employee = new Employee();
                    employees.add(employee.fromEmployee(line));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return employees;
    }
}
