package controllers;

import models.Bill;
import models.Patient;
import models.Room;
import java.util.ArrayList;
import java.util.List;

public class BillingController {
    private static final String BILL_FILE = "controllers/data/bills.txt";
    
    public static String generateBillId() {
        List<String> lines = FileIO.readFile(BILL_FILE);
        int maxId = 0;
        
        for (String line : lines) {
            Bill bill = Bill.fromFileString(line);
            if (bill != null) {
                try {
                    int id = Integer.parseInt(bill.getBillId().replace("BILL", ""));
                    if (id > maxId) maxId = id;
                } catch (NumberFormatException e) {
                    // Skip invalid IDs
                }
            }
        }
        
        return "BILL" + String.format("%04d", maxId + 1);
    }
    
    public static boolean saveBill(Bill bill) {
        return FileIO.appendToFile(BILL_FILE, bill.toFileString());
    }
    
    public static boolean updateBill(Bill updatedBill) {
        List<String> lines = FileIO.readFile(BILL_FILE);
        List<String> updatedLines = new ArrayList<>();
        boolean found = false;
        
        for (String line : lines) {
            Bill bill = Bill.fromFileString(line);
            if (bill != null && bill.getBillId().equals(updatedBill.getBillId())) {
                updatedLines.add(updatedBill.toFileString());
                found = true;
            } else {
                updatedLines.add(line);
            }
        }
        
        if (found) {
            return FileIO.writeFile(BILL_FILE, updatedLines);
        }
        return false;
    }
    
    public static Bill getBillById(String billId) {
        List<String> lines = FileIO.readFile(BILL_FILE);
        
        for (String line : lines) {
            Bill bill = Bill.fromFileString(line);
            if (bill != null && bill.getBillId().equals(billId)) {
                return bill;
            }
        }
        return null;
    }
    
    public static List<Bill> getBillsByPatientId(String patientId) {
        List<Bill> bills = new ArrayList<>();
        List<String> lines = FileIO.readFile(BILL_FILE);
        
        for (String line : lines) {
            Bill bill = Bill.fromFileString(line);
            if (bill != null && bill.getPatientId().equals(patientId)) {
                bills.add(bill);
            }
        }
        return bills;
    }
    
    public static List<Bill> getAllBills() {
        List<Bill> bills = new ArrayList<>();
        List<String> lines = FileIO.readFile(BILL_FILE);
        
        for (String line : lines) {
            Bill bill = Bill.fromFileString(line);
            if (bill != null) {
                bills.add(bill);
            }
        }
        return bills;
    }
    
    public static Bill generateBillForPatient(String patientId, String dischargeDate) {
        PatientController patientController = new PatientController();
        Patient patient = patientController.searchPatient(patientId);
        if (patient == null) return null;
        
        String roomNumber = patient.getRoomWardNumber();
        RoomController roomController = new RoomController();
        Room room = roomController.getRoomByNumber(roomNumber);
        
        double roomRentPerDay = (room != null) ? room.getPricePerDay() : 100.0;
        
        Bill bill = new Bill(
            generateBillId(),
            patient.getPatientId(),
            patient.getName(),
            patient.getAdmissionDate(),
            dischargeDate,
            roomNumber,
            roomRentPerDay
        );
        
        return bill;
    }
    
    public static boolean deleteBill(String billId) {
        List<String> lines = FileIO.readFile(BILL_FILE);
        List<String> updatedLines = new ArrayList<>();
        boolean found = false;
        
        for (String line : lines) {
            Bill bill = Bill.fromFileString(line);
            if (bill != null && bill.getBillId().equals(billId)) {
                found = true;
            } else {
                updatedLines.add(line);
            }
        }
        
        if (found) {
            return FileIO.writeFile(BILL_FILE, updatedLines);
        }
        return false;
    }
}
