# Hospital Management System (Java Swing + File I/O)

A desktop-based Hospital Management System developed in Java using **Swing** for the Graphical User Interface (GUI) and **File I/O** for lightweight, persistent data storage without requiring an external database server.

---

## 📌 Project Overview

This system provides a modular, object-oriented platform for hospital administrative, staff, and customer/patient operations. It implements the **Model-View-Controller (MVC)** architectural pattern to separate business logic, data persistence, and graphical user interfaces.

The application features a secure, role-based login gateway that automatically directs users to their dedicated dashboard based on their access permissions:
- **Role 1 (Admin)** $\rightarrow$ Opens **`AdminDashboardGUI`**
- **Role 2 (Staff)** $\rightarrow$ Opens **`StaffDashboardGUI`**
- **Role 3 (Customer / Patient)** $\rightarrow$ Opens **`CustomerDashboardGUI`**

---

## 🚀 Key Features

### 1. Authentication & Role-Based Routing (`LoginGUI`)
- **Central Entry Gateway**: Authenticates users against `Users.txt` using either their **User ID** or **Email address** and password.
- **Dynamic Role Dispatcher**:
  - **Role 1 (Admin)**: Grants unrestricted administrative access across the entire hospital system.
  - **Role 2 (Staff)**: Opens the staff portal focused on patient registration, patient updates, and staff directories.
  - **Role 3 (Customer / Patient)**: Opens the patient care portal to view profile details, updates, and hospital care hotlines.
- **Interactive Security**: Toggleable "Show Password" checkbox, Enter-key submission binding, and safe logout flows.

### 2. Role-Specific Dashboards
- **Admin Dashboard (`AdminDashboardGUI`)**:
  - Organized into 3 modular sections: Admin Management, Staff Management, and Customer Management.
  - Quick action buttons to launch Add, Update, Delete, and View All screens for every entity.
  - Single-click Logout to return to `LoginGUI` and graceful Exit.
- **Staff Dashboard (`StaffDashboardGUI`)**:
  - Full control over patient/customer records (Add, Update, Delete, View All).
  - Quick access to the hospital staff directory and clinical care guidelines.
- **Customer Dashboard (`CustomerDashboardGUI`)**:
  - View detailed personal profile and patient category (Outpatient, Inpatient, Emergency, Regular).
  - Modify personal profile and view hospital helpdesk/emergency helpline contacts.

### 3. Entity Management Modules (Full CRUD)
- **Admin Management (`views/Admin/`)**:
  - `AddAdminGUI`: Registers new administrators with dual-file credential and profile persistence.
  - `UpdateAdminGUI`: Search by ID, locks ID to prevent key corruption, and updates profile without exposing passwords.
  - `DeleteAdminGUI`: Search and preview administrator profile with confirmation dialog before permanent deletion.
  - `ViewAllAdminGUI`: Non-editable `JTable` with real-time refresh.
- **Staff Management (`views/Staff/`)**:
  - `AddStaffGUI`: Registers staff members (Nurses, Pharmacists, Lab Technicians, Receptionists, Ward Boys).
  - `UpdateStaffGUI`: Modifies staff profile details while retaining original password securely.
  - `DeleteStaffGUI`: Search, preview, and delete staff member with dual-file synchronization.
  - `ViewAllStaffGUI`: Displays all registered staff members in a scrollable table with live reload.
- **Customer / Patient Management (`views/Customer/`)**:
  - `AddCustomerGUI`: Registers patients under categories: Regular, Outpatient, Inpatient, Emergency.
  - `UpdateCustomerGUI`: Searches and modifies patient contact details and categories.
  - `DeleteCustomerGUI`: Safely discharges/deletes patient records from both `Customers.txt` and `Users.txt`.
  - `ViewAllCustomerGUI`: Clean, scrollable table displaying all registered patients.
- **Doctor & Department Management (`views/Doctor/`)**:
  - `AddDoctorGUI`: Registers doctors linked to departments (Cardiology, Orthopedics, Pediatrics, General Medicine, Neurology, ENT, Dermatology), assigning visiting hours, room number, and consultation fee.
  - `UpdateDoctorGUI`: Modifies doctor profiles, schedules, room assignments, and consultation fees.
  - `DeleteDoctorGUI`: Safely removes doctor records from both `Doctors.txt` and `Users.txt`.
  - `ViewAllDoctorGUI`: Displays doctor schedules with an interactive **Filter by Department** dropdown.
- **Appointment Booking System (`views/Appointment/`)**:
  - `BookAppointmentGUI`: Allows staff and patients to schedule appointments with auto-generated IDs, doctor lookup, and time slot selection.
  - `RescheduleAppointmentGUI`: Search by appointment ID to adjust date and time slot while returning status to Pending.
  - `CancelAppointmentGUI`: Search by appointment ID with details preview and confirmation dialog to cancel bookings.
  - `ViewAllAppointmentsGUI`: Full appointment registry with **Filter by Status** (`Pending`, `Completed`, `Cancelled`) and quick status action controls.
- **Bed & Room / Cabin Allocation (`views/Room/`)**:
  - `AdmitPatientGUI`: Search or select from available Wards, Cabins, and ICU beds, lookup patient ID/name, view daily charge, and admit patient with auto-timestamping.
  - `DischargePatientGUI`: Select occupied rooms, inspect patient details, and discharge patient to instantly mark bed as Available.
  - `ManageRoomsGUI`: Add and configure new hospital rooms and beds (Ward, Cabin, ICU) and set initial maintenance status.
  - `DeleteRoomGUI`: Search room by ID, inspect occupancy details with safety prevention for occupied rooms, and permanently delete room.
  - `ViewAllRoomsGUI`: Full room/bed status table with **Filter by Status** (`All Statuses`, `Available`, `Occupied`, `Maintenance`), and direct action buttons for Admit, Discharge, Delete, and Toggle Maintenance.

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
  - `Doctor.java`: Inherits from `User` with department, room, schedule, and fee details (Role: 4).
  - `Appointment.java`: Encapsulates appointment booking, schedule, and status details.
  - `Room.java`: Encapsulates ward, cabin, and ICU bed management, status tracking, and patient admission details.
- **Controllers (`controllers/`)**:
  - `FileIO.java`: Static utility class utilizing modern Java Try-with-resources and UTF-8 encoding for safe file operations.
  - `UserIdGenerator.java`: Auto-generates unique, arbitrary 6-digit numeric User IDs.
  - `AuthController.java`: Verifies user credentials, resolves roles, and handles password management.
  - `AdminController.java`: Central business logic for admin operations.
  - `StaffController.java`: Central business logic for staff operations.
  - `CustomerController.java`: Central business logic for customer operations.
  - `DoctorController.java`: Central business logic for doctor operations and department filtering.
  - `AppointmentController.java`: Central business logic for booking, rescheduling, and status tracking.
  - `RoomController.java`: Central business logic for bed allocation, patient admission, discharge, and maintenance.
- **Views (`views/`)**:
  - `views/Auth/`: Login gateway (`LoginGUI`) and password management (`ChangePasswordGUI`).
  - `views/Admin/`: Dashboard and CRUD frames (`AdminDashboardGUI`, `AddAdminGUI`, `UpdateAdminGUI`, `DeleteAdminGUI`, `ViewAllAdminGUI`).
  - `views/Staff/`: Dashboard and CRUD frames (`StaffDashboardGUI`, `AddStaffGUI`, `UpdateStaffGUI`, `DeleteStaffGUI`, `ViewAllStaffGUI`).
  - `views/Customer/`: Dashboard and CRUD frames (`CustomerDashboardGUI`, `AddCustomerGUI`, `UpdateCustomerGUI`, `DeleteCustomerGUI`, `ViewAllCustomerGUI`).
  - `views/Doctor/`: CRUD frames (`AddDoctorGUI`, `UpdateDoctorGUI`, `DeleteDoctorGUI`, `ViewAllDoctorGUI`).
  - `views/Appointment/`: Appointment workflow frames (`BookAppointmentGUI`, `RescheduleAppointmentGUI`, `CancelAppointmentGUI`, `ViewAllAppointmentsGUI`).
  - `views/Room/`: Room & Bed allocation frames (`AdmitPatientGUI`, `DischargePatientGUI`, `ManageRoomsGUI`, `ViewAllRoomsGUI`).

---

## 📁 Project Directory Structure

```text
Hospital-Management-System/
│
├── README.md                                  # Project documentation
│
└── Hospital Management/
    ├── controllers/
    │   ├── AuthController.java                # Authentication logic & role resolution
    │   ├── UserIdGenerator.java               # Arbitrary 6-digit numeric User ID generator
    │   ├── AdminController.java               # Business logic & file orchestration for Admins
    │   ├── StaffController.java               # Business logic & file orchestration for Staff
    │   ├── CustomerController.java            # Business logic & file orchestration for Customers
    │   ├── DoctorController.java              # Business logic & filtering for Doctors
    │   ├── AppointmentController.java         # Booking, rescheduling & status orchestration
    │   ├── RoomController.java                # Bed allocation, admission, discharge & maintenance
    │   ├── FileIO.java                        # Try-with-resources safe file reader/writer
    │   └── data/
    │       ├── Admins.txt                     # Stores Admin profile records
    │       ├── Staffs.txt                     # Stores Staff profile records
    │       ├── Customers.txt                  # Stores Customer/Patient profile records
    │       ├── Doctors.txt                    # Stores Doctor profiles & schedules
    │       ├── Appointments.txt               # Stores Appointment booking records
    │       ├── Rooms.txt                      # Stores Ward, Cabin & ICU bed allocation records
    │       └── Users.txt                      # Stores User authentication credentials
    │
    ├── models/
    │   ├── User.java                          # Base model class (Parent)
    │   ├── Admin.java                         # Admin model class (Child of User, Role: 1)
    │   ├── Staff.java                         # Staff model class (Child of User, Role: 2)
    │   ├── Customer.java                      # Customer model class (Child of User, Role: 3)
    │   ├── Doctor.java                        # Doctor model class (Child of User, Role: 4)
    │   ├── Appointment.java                   # Appointment model class
    │   └── Room.java                          # Bed & Room model class
    │
    └── views/
        ├── Auth/
        │   ├── LoginGUI.java                  # Main application login screen with role routing
        │   └── ChangePasswordGUI.java         # Secure password change interface
        ├── Admin/
        │   ├── AdminDashboardGUI.java         # Central dashboard for administrators
        │   ├── AddAdminGUI.java               # GUI to register new administrators
        │   ├── UpdateAdminGUI.java            # GUI to search & update admin profiles
        │   ├── DeleteAdminGUI.java            # GUI to search & delete admin profiles
        │   └── ViewAllAdminGUI.java           # GUI table displaying all administrators
        ├── Staff/
        │   ├── StaffDashboardGUI.java         # Portal for hospital staff members
        │   ├── AddStaffGUI.java               # GUI to register new staff members
        │   ├── UpdateStaffGUI.java            # GUI to search & update staff profiles
        │   ├── DeleteStaffGUI.java            # GUI to search & delete staff profiles
        │   └── ViewAllStaffGUI.java           # GUI table displaying all staff members
        ├── Customer/
        │   ├── CustomerDashboardGUI.java      # Portal for patients / customers
        │   ├── AddCustomerGUI.java            # GUI to register new customers / patients
        │   ├── UpdateCustomerGUI.java         # GUI to search & update customer profiles
        │   ├── DeleteCustomerGUI.java         # GUI to search & delete customer profiles
        │   └── ViewAllCustomerGUI.java        # GUI table displaying all customers
        ├── Doctor/
        │   ├── AddDoctorGUI.java              # GUI to register new doctors with schedules
        │   ├── UpdateDoctorGUI.java           # GUI to update doctor details & fees
        │   ├── DeleteDoctorGUI.java           # GUI to search & delete doctor profiles
        │   └── ViewAllDoctorGUI.java          # GUI table with Department filter dropdown
        ├── Appointment/
        │   ├── BookAppointmentGUI.java        # GUI to book doctor appointments
        │   ├── RescheduleAppointmentGUI.java  # GUI to adjust appointment date & time
        │   ├── CancelAppointmentGUI.java      # GUI to cancel booked appointments
        │   └── ViewAllAppointmentsGUI.java    # GUI table with status filter & action buttons
        └── Room/
            ├── AdmitPatientGUI.java           # GUI to admit patient to available ward/cabin/ICU
            ├── DischargePatientGUI.java       # GUI to discharge patient & free up bed
            ├── ManageRoomsGUI.java            # GUI to configure rooms & initial maintenance
            ├── DeleteRoomGUI.java             # GUI to search & safely delete room/bed records
            └── ViewAllRoomsGUI.java           # GUI table with status filter & admit/discharge actions
```

---

## 🔑 Account Registration & Setup

The system starts with clean data files. You can register your initial accounts directly through the registration screens:
- **Admin Registration**: Run `AddAdminGUI` to create an administrator account (Role: 1).
- **Staff Registration**: Run `AddStaffGUI` to create staff accounts (Role: 2).
- **Customer Registration**: Run `AddCustomerGUI` to create patient/customer accounts (Role: 3).

Once created, accounts can immediately be used to log in via `LoginGUI`.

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

### 5. `Doctors.txt`
Stores doctor profiles, department affiliations, room numbers, and schedules:
```text
doctorID, name, gender, email, phoneNumber, department, roomNumber, visitingHours, consultationFee
```

### 6. `Appointments.txt`
Stores patient appointment bookings and consultation schedules:
```text
appointmentID, patientID, doctorID, doctorName, department, date, timeSlot, status
```

### 7. `Rooms.txt`
Stores hospital wards, cabins, and ICU beds, allocation tracking, patient occupancy, and rates:
```text
roomID, roomType, status, patientID, patientName, dailyCharge, admissionDate
```

---

## ⚙️ Requirements & How to Run

### Prerequisites
- **Java Development Kit (JDK)**: Version 8 or higher installed and added to your system `PATH`.

### Running with an IDE
1. Open the repository root folder in your IDE (Eclipse, IntelliJ IDEA, NetBeans, VS Code).
2. Right-click **`views/Auth/LoginGUI.java`** and select **Run**.

### Running from the Command Line

1. Navigate to the project folder:
   ```bash
   cd "Hospital Management"
   ```

2. Compile all source files:
   ```bash
   javac -d bin models/*.java controllers/*.java views/Auth/*.java views/Admin/*.java views/Staff/*.java views/Customer/*.java views/Doctor/*.java views/Appointment/*.java views/Room/*.java
   ```

3. Launch the Application:
   ```bash
   java -cp bin views.Auth.LoginGUI
   ```

4. Or launch individual Dashboards directly:
   - **Admin Dashboard**:
     ```bash
     java -cp bin views.Admin.AdminDashboardGUI
     ```
   - **Staff Dashboard**:
     ```bash
     java -cp bin views.Staff.StaffDashboardGUI
     ```
   - **Customer Dashboard**:
     ```bash
     java -cp bin views.Customer.CustomerDashboardGUI
     ```
   - **Doctor Management Views**:
     ```bash
     java -cp bin views.Doctor.AddDoctorGUI
     java -cp bin views.Doctor.UpdateDoctorGUI
     java -cp bin views.Doctor.DeleteDoctorGUI
     java -cp bin views.Doctor.ViewAllDoctorGUI
     ```
   - **Appointment Management Views**:
     ```bash
     java -cp bin views.Appointment.BookAppointmentGUI
     java -cp bin views.Appointment.RescheduleAppointmentGUI
     java -cp bin views.Appointment.CancelAppointmentGUI
     java -cp bin views.Appointment.ViewAllAppointmentsGUI
     ```
   - **Bed & Room Allocation Views**:
     ```bash
     java -cp bin views.Room.AdmitPatientGUI
     java -cp bin views.Room.DischargePatientGUI
     java -cp bin views.Room.ManageRoomsGUI
     java -cp bin views.Room.DeleteRoomGUI
     java -cp bin views.Room.ViewAllRoomsGUI
     ```
