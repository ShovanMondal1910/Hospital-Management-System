# Hospital Management System (Java Swing + File I/O)

A desktop-based Hospital Management System developed in Java using **Swing** for the Graphical User Interface (GUI) and **File I/O** for lightweight, persistent data storage without requiring an external database server.

---

## 📌 Project Overview

This system provides a modular, object-oriented platform for hospital administrative, staff, and customer/patient operations. It implements the **Model-View-Controller (MVC)** architectural pattern to separate business logic, data persistence, and graphical user interfaces.

---

## 🚀 Key Features

### 1. Admin Management
- **Add Admin (`AddAdminGUI`)**:
  - Registers new administrative accounts with credentials and personal profiles.
  - Automatically splits and stores authentication data in `Users.txt` (Role: 1) and full profile details in `Admins.txt`.
- **Update Admin (`UpdateAdminGUI`)**:
  - Searches for existing administrators by `User ID`.
  - Automatically loads and locks the User ID to prevent key corruption.
  - Allows editing personal and contact information while preserving the existing password securely in `Users.txt`.
- **Delete Admin (`DeleteAdminGUI`)**:
  - Searches and previews administrator details before deletion.
  - Confirmation prompt prevents accidental data removal.
  - Synchronously purges records from both `Admins.txt` and `Users.txt`.
- **View All Admins (`ViewAllAdminGUI`)**:
  - Displays all registered administrators in a structured, non-editable `JTable`.
  - One-click **Refresh** button to reload real-time data from disk.

### 2. Staff Management
- **Add Staff (`AddStaffGUI`)**:
  - Registers new hospital staff members (Nurses, Pharmacists, Lab Technicians, Receptionists, Ward Boys).
  - Stores authentication data in `Users.txt` (Role: 2) and staff profile details in `Staffs.txt`.
- **Update Staff (`UpdateStaffGUI`)**:
  - Searches for existing staff members by `User ID`.
  - Enables modifying profile details while keeping authentication passwords protected.
- **Delete Staff (`DeleteStaffGUI`)**:
  - Searches and previews staff member details before deletion.
  - Confirmation prompt prevents accidental deletion.
  - Synchronously purges records from both `Staffs.txt` and `Users.txt`.
- **View All Staff (`ViewAllStaffGUI`)**:
  - Displays all registered staff members in a scrollable, non-editable `JTable` with live refresh.

### 3. Customer / Patient Management
- **Add Customer (`AddCustomerGUI`)**:
  - Registers new hospital customers and patients (Regular, Outpatient, Inpatient, Emergency).
  - Automatically stores authentication data in `Users.txt` (Role: 3) and full patient profile details in `Customers.txt`.
- **Update Customer (`UpdateCustomerGUI`)**:
  - Searches for existing customers by `User ID`.
  - Locks User ID upon retrieval and allows modifying contact details, address, and patient category.
  - Preserves existing authentication passwords securely in `Users.txt` without exposing them.
- **Delete Customer (`DeleteCustomerGUI`)**:
  - Searches and previews customer profile details before deletion.
  - Confirmation dialog prevents accidental data loss.
  - Safely deletes records from both `Customers.txt` and `Users.txt`.
- **View All Customers (`ViewAllCustomerGUI`)**:
  - Displays all registered customers in a clean, non-editable `JTable` with live data reload.

### 4. Robust File Storage & Parsing
- **Zero Database Requirement**: All records persist locally inside plain text files (`Users.txt`, `Admins.txt`, `Staffs.txt`, and `Customers.txt`).
- **Resilient Delimiter Parsing**: Custom reverse-anchored parsing handles multi-part addresses and commas gracefully without column shifting.
- **Auto Directory Management**: Checks and creates missing parent directories automatically.

---

## 🏗️ Architecture & OOP Concepts

The project is structured according to the **Model-View-Controller (MVC)** pattern:

- **Models (`models/`)**:
  - `User.java`: Base class encapsulating shared credentials (`userID`, `password`, `email`, `role`).
  - `Admin.java`: Inherits from `User` with administrative details (Role: 1).
  - `Staff.java`: Inherits from `User` with staff profile details (Role: 2).
  - `Customer.java`: Inherits from `User` with customer/patient profile details (Role: 3).
- **Controllers (`controllers/`)**:
  - `FileIO.java`: Static utility class utilizing modern Java Try-with-resources and UTF-8 encoding for safe file operations.
  - `AdminController.java`: Central business logic for admin operations.
  - `StaffController.java`: Central business logic for staff operations.
  - `CustomerController.java`: Central business logic for customer operations.
- **Views (`views/`)**:
  - `views/Admin/`: GUI frames (`AddAdminGUI`, `UpdateAdminGUI`, `DeleteAdminGUI`, `ViewAllAdminGUI`).
  - `views/Staff/`: GUI frames (`AddStaffGUI`, `UpdateStaffGUI`, `DeleteStaffGUI`, `ViewAllStaffGUI`).
  - `views/Customer/`: GUI frames (`AddCustomerGUI`, `UpdateCustomerGUI`, `DeleteCustomerGUI`, `ViewAllCustomerGUI`).

---

## 📁 Project Directory Structure

```text
Hospital-Management-System/
│
├── README.md                                  # Project documentation
│
└── Hospital Management/
    ├── controllers/
    │   ├── AdminController.java               # Business logic & file orchestration for Admins
    │   ├── StaffController.java               # Business logic & file orchestration for Staff
    │   ├── CustomerController.java            # Business logic & file orchestration for Customers
    │   ├── FileIO.java                        # Try-with-resources safe file reader/writer
    │   └── data/
    │       ├── Admins.txt                     # Stores Admin profile records
    │       ├── Staffs.txt                     # Stores Staff profile records
    │       ├── Customers.txt                  # Stores Customer/Patient profile records
    │       └── Users.txt                      # Stores User authentication credentials
    │
    ├── models/
    │   ├── User.java                          # Base model class (Parent)
    │   ├── Admin.java                         # Admin model class (Child of User, Role: 1)
    │   ├── Staff.java                         # Staff model class (Child of User, Role: 2)
    │   └── Customer.java                      # Customer model class (Child of User, Role: 3)
    │
    └── views/
        ├── Admin/
        │   ├── AddAdminGUI.java               # GUI to register new administrators
        │   ├── UpdateAdminGUI.java            # GUI to search & update admin profiles
        │   ├── DeleteAdminGUI.java            # GUI to search & delete admin profiles
        │   └── ViewAllAdminGUI.java           # GUI table displaying all administrators
        ├── Staff/
        │   ├── AddStaffGUI.java               # GUI to register new staff members
        │   ├── UpdateStaffGUI.java            # GUI to search & update staff profiles
        │   ├── DeleteStaffGUI.java            # GUI to search & delete staff profiles
        │   └── ViewAllStaffGUI.java           # GUI table displaying all staff members
        └── Customer/
            ├── AddCustomerGUI.java            # GUI to register new customers / patients
            ├── UpdateCustomerGUI.java         # GUI to search & update customer profiles
            ├── DeleteCustomerGUI.java         # GUI to search & delete customer profiles
            └── ViewAllCustomerGUI.java        # GUI table displaying all customers
```

---

## 💾 Data Storage Formats

Records are stored in comma-separated values (CSV) format inside `controllers/data/`:

### 1. `Users.txt`
Stores authentication credentials and role IDs (`Role 1` = Admin, `Role 2` = Staff, `Role 3` = Customer):
```text
userID, password, email, role
```

### 2. `Admins.txt`
Stores administrator profiles:
```text
userID, name, gender, NID, address, phoneNumber, email, joinAs
```

### 3. `Staffs.txt`
Stores staff profiles:
```text
userID, name, gender, NID, address, phoneNumber, email, joinAs
```

### 4. `Customers.txt`
Stores customer/patient profiles:
```text
userID, name, gender, NID, address, phoneNumber, email, customerType
```

---

## ⚙️ Requirements & How to Run

### Prerequisites
- **Java Development Kit (JDK)**: Version 8 or higher installed and added to your system `PATH`.

### Running with an IDE
1. Open the repository root folder in your IDE (Eclipse, IntelliJ IDEA, NetBeans, VS Code).
2. Right-click any GUI class in `views/Admin/`, `views/Staff/`, or `views/Customer/` and select **Run**.

### Running from the Command Line

1. Navigate to the project folder:
   ```bash
   cd "Hospital Management"
   ```

2. Compile all source files:
   ```bash
   javac -d bin models/*.java controllers/*.java views/Admin/*.java views/Staff/*.java views/Customer/*.java
   ```

3. Run GUI screens:
   - **Customer Module**:
     ```bash
     java -cp bin views.Customer.AddCustomerGUI
     java -cp bin views.Customer.UpdateCustomerGUI
     java -cp bin views.Customer.DeleteCustomerGUI
     java -cp bin views.Customer.ViewAllCustomerGUI
     ```
   - **Staff Module**:
     ```bash
     java -cp bin views.Staff.AddStaffGUI
     java -cp bin views.Staff.UpdateStaffGUI
     java -cp bin views.Staff.DeleteStaffGUI
     java -cp bin views.Staff.ViewAllStaffGUI
     ```
   - **Admin Module**:
     ```bash
     java -cp bin views.Admin.AddAdminGUI
     java -cp bin views.Admin.UpdateAdminGUI
     java -cp bin views.Admin.DeleteAdminGUI
     java -cp bin views.Admin.ViewAllAdminGUI
     ```
