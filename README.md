# Hospital Management System (Java Swing + File I/O)

A desktop-based Hospital Management System developed in Java using **Swing** for the Graphical User Interface (GUI) and **File I/O** for lightweight, persistent data storage without requiring an external database server.

---

## 📌 Project Overview

This system provides a modular, object-oriented platform for hospital administrative operations. It implements the **Model-View-Controller (MVC)** architectural pattern to separate business logic, data persistence, and graphical user interfaces.

---

## 🚀 Key Features

### 1. Admin Management
- **Add Admin (`AddAdminGUI`)**:
  - Registers new administrative accounts with credentials and personal profiles.
  - Automatically splits and stores authentication data in `Users.txt` and full profile details in `Admins.txt`.
- **Update Admin (`UpdateAdminGUI`)**:
  - Searches for existing administrators by `User ID`.
  - Automatically loads and locks the User ID to prevent key corruption.
  - Allows editing personal and contact information while preserving the existing password securely in `Users.txt`.
- **View All Admins (`ViewAllAdminGUI`)**:
  - Displays all registered administrators in a structured, non-editable `JTable`.
  - One-click **Refresh** button to reload real-time data from disk.

### 2. Robust File Storage & Parsing
- **Zero Database Requirement**: All records persist locally inside plain text files (`Users.txt` and `Admins.txt`).
- **Resilient Delimiter Parsing**: Custom reverse-anchored parsing handles multi-part addresses and commas gracefully without column shifting.
- **Auto Directory Management**: Checks and creates missing parent directories automatically.

---

## 🏗️ Architecture & OOP Concepts

The project is structured according to the **Model-View-Controller (MVC)** pattern:

- **Models (`models/`)**:
  - `User.java`: Base class encapsulating shared credentials (`userID`, `password`, `email`, `role`).
  - `Admin.java`: Inherits from `User` and extends it with administrative details (`name`, `gender`, `NID`, `address`, `phoneNumber`, `joinAs`).
- **Controllers (`controllers/`)**:
  - `FileIO.java`: Static utility class utilizing modern Java Try-with-resources and UTF-8 encoding for safe file read/write/append operations.
  - `AdminController.java`: Central business logic for adding, searching, updating, and fetching administrator records.
- **Views (`views/`)**:
  - `views/Admin/`: Swing-based GUI frames (`AddAdminGUI`, `UpdateAdminGUI`, `ViewAllAdminGUI`) implementing event-driven programming via `ActionListener`.

### Core OOP Principles Applied:
- **Encapsulation**: Component declarations and model properties are marked `private` or `protected` with controlled accessor methods.
- **Inheritance**: `Admin extends User` and all GUI frames extend `javax.swing.JFrame`.
- **Polymorphism**: `implements ActionListener` overrides `actionPerformed(ActionEvent e)` to handle user interactions dynamically.
- **Abstraction**: High-level orchestrators (`initFrame()`, `initUI()`) hide low-level layout and positioning mechanics.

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
    │   ├── FileIO.java                        # Try-with-resources safe file reader/writer
    │   └── data/
    │       ├── Admins.txt                     # Stores Admin profile records
    │       └── Users.txt                      # Stores User authentication credentials
    │
    ├── models/
    │   ├── User.java                          # Base model class (Parent)
    │   └── Admin.java                         # Admin model class (Child of User)
    │
    └── views/
        ├── Admin/
        │   ├── AddAdminGUI.java               # GUI form to register new administrators
        │   ├── UpdateAdminGUI.java            # GUI form to search & update admin profiles
        │   └── ViewAllAdminGUI.java           # GUI table displaying all administrators
        └── Customer/
            └── AddCustomer.java               # Customer/Patient module template
```

---

## 💾 Data Storage Formats

Records are stored in comma-separated values (CSV) format inside the `controllers/data/` folder:

### 1. `Users.txt`
Stores authentication credentials and role IDs:
```text
userID, password, email, role
```

### 2. `Admins.txt`
Stores complete administrator profiles:
```text
userID, name, gender, NID, address, phoneNumber, email, joinAs
```
---
## ⚙️ Requirements & How to Run

### Prerequisites
- **Java Development Kit (JDK)**: Version 8 or higher installed and added to your system `PATH`.

### Running with an IDE (Eclipse, IntelliJ IDEA, NetBeans, VS Code)
1. Open the repository root folder in your IDE.
2. Ensure `Hospital Management` is recognized as the source directory (or contains the source packages).
3. Right-click any GUI class (e.g., `AddAdminGUI.java`, `UpdateAdminGUI.java`, or `ViewAllAdminGUI.java`) and select **Run**.

### Running from the Command Line

1. Open a terminal / command prompt in the root directory:
   ```bash
   cd "Hospital Management"
   ```

2. Compile all source files:
   ```bash
   javac -d bin models/*.java controllers/*.java views/Admin/*.java
   ```

3. Run any of the GUI screens:
   - **Add Admin Screen**:
     ```bash
     java -cp bin views.Admin.AddAdminGUI
     ```
   - **Update Admin Screen**:
     ```bash
     java -cp bin views.Admin.UpdateAdminGUI
     ```
   - **View All Admins Screen**:
     ```bash
     java -cp bin views.Admin.ViewAllAdminGUI
     ```
