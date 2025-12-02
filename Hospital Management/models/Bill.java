package models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Bill {
    private String billId;
    private String patientId;
    private String patientName;
    private String admissionDate;
    private String dischargeDate;
    private int totalStayDays;
    
    // Room charges
    private String roomNumber;
    private double roomRentPerDay;
    private double totalRoomRent;
    
    // Medical charges
    private double doctorFee;
    private double nurseFee;
    private double medicationFee;
    private double labTestFee;
    private double surgeryFee;
    
    // Additional charges
    private double utilitiesFee;
    private double mealsFee;
    private double laundryFee;
    private double ambulanceFee;
    private double miscellaneousFee;
    
    // Total
    private double subtotal;
    private double tax;
    private double discount;
    private double totalAmount;
    
    private String status;
    private String paymentMethod;
    private LocalDateTime createdAt;
    
    public Bill() {
        this.createdAt = LocalDateTime.now();
        this.status = "Unpaid";
    }
    
    public Bill(String billId, String patientId, String patientName, String admissionDate, 
                String dischargeDate, String roomNumber, double roomRentPerDay) {
        this();
        this.billId = billId;
        this.patientId = patientId;
        this.patientName = patientName;
        this.admissionDate = admissionDate;
        this.dischargeDate = dischargeDate;
        this.roomNumber = roomNumber;
        this.roomRentPerDay = roomRentPerDay;
        calculateStayDays();
        calculateTotalRoomRent();
    }
    
    public void calculateStayDays() {
        try {
            LocalDateTime admission = LocalDateTime.parse(admissionDate + "T00:00:00");
            LocalDateTime discharge = LocalDateTime.parse(dischargeDate + "T00:00:00");
            this.totalStayDays = (int) ChronoUnit.DAYS.between(admission, discharge);
            if (this.totalStayDays < 1) {
                this.totalStayDays = 1;
            }
        } catch (Exception e) {
            this.totalStayDays = 1;
        }
    }
    
    public void calculateTotalRoomRent() {
        this.totalRoomRent = roomRentPerDay * totalStayDays;
    }
    
    public void calculateTotal() {
        this.subtotal = totalRoomRent + doctorFee + nurseFee + medicationFee + 
                       labTestFee + surgeryFee + utilitiesFee + mealsFee + 
                       laundryFee + ambulanceFee + miscellaneousFee;
        this.totalAmount = subtotal + tax - discount;
    }
    
    // Getters and Setters
    public String getBillId() { return billId; }
    public void setBillId(String billId) { this.billId = billId; }
    
    public String getPatientId() { return patientId; }
    public void setPatientId(String patientId) { this.patientId = patientId; }
    
    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }
    
    public String getAdmissionDate() { return admissionDate; }
    public void setAdmissionDate(String admissionDate) { 
        this.admissionDate = admissionDate;
        calculateStayDays();
        calculateTotalRoomRent();
    }
    
    public String getDischargeDate() { return dischargeDate; }
    public void setDischargeDate(String dischargeDate) { 
        this.dischargeDate = dischargeDate;
        calculateStayDays();
        calculateTotalRoomRent();
    }
    
    public int getTotalStayDays() { return totalStayDays; }
    public void setTotalStayDays(int totalStayDays) { this.totalStayDays = totalStayDays; }
    
    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }
    
    public double getRoomRentPerDay() { return roomRentPerDay; }
    public void setRoomRentPerDay(double roomRentPerDay) { 
        this.roomRentPerDay = roomRentPerDay;
        calculateTotalRoomRent();
    }
    
    public double getTotalRoomRent() { return totalRoomRent; }
    public void setTotalRoomRent(double totalRoomRent) { this.totalRoomRent = totalRoomRent; }
    
    public double getDoctorFee() { return doctorFee; }
    public void setDoctorFee(double doctorFee) { this.doctorFee = doctorFee; }
    
    public double getNurseFee() { return nurseFee; }
    public void setNurseFee(double nurseFee) { this.nurseFee = nurseFee; }
    
    public double getMedicationFee() { return medicationFee; }
    public void setMedicationFee(double medicationFee) { this.medicationFee = medicationFee; }
    
    public double getLabTestFee() { return labTestFee; }
    public void setLabTestFee(double labTestFee) { this.labTestFee = labTestFee; }
    
    public double getSurgeryFee() { return surgeryFee; }
    public void setSurgeryFee(double surgeryFee) { this.surgeryFee = surgeryFee; }
    
    public double getUtilitiesFee() { return utilitiesFee; }
    public void setUtilitiesFee(double utilitiesFee) { this.utilitiesFee = utilitiesFee; }
    
    public double getMealsFee() { return mealsFee; }
    public void setMealsFee(double mealsFee) { this.mealsFee = mealsFee; }
    
    public double getLaundryFee() { return laundryFee; }
    public void setLaundryFee(double laundryFee) { this.laundryFee = laundryFee; }
    
    public double getAmbulanceFee() { return ambulanceFee; }
    public void setAmbulanceFee(double ambulanceFee) { this.ambulanceFee = ambulanceFee; }
    
    public double getMiscellaneousFee() { return miscellaneousFee; }
    public void setMiscellaneousFee(double miscellaneousFee) { this.miscellaneousFee = miscellaneousFee; }
    
    public double getSubtotal() { return subtotal; }
    public void setSubtotal(double subtotal) { this.subtotal = subtotal; }
    
    public double getTax() { return tax; }
    public void setTax(double tax) { this.tax = tax; }
    
    public double getDiscount() { return discount; }
    public void setDiscount(double discount) { this.discount = discount; }
    
    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public String toFileString() {
        return String.format("%s,%s,%s,%s,%s,%d,%s,%.2f,%.2f,%.2f,%.2f,%.2f,%.2f,%.2f,%.2f,%.2f,%.2f,%.2f,%.2f,%.2f,%.2f,%.2f,%.2f,%s,%s,%s",
            billId, patientId, patientName, admissionDate, dischargeDate, totalStayDays,
            roomNumber, roomRentPerDay, totalRoomRent, doctorFee, nurseFee, medicationFee,
            labTestFee, surgeryFee, utilitiesFee, mealsFee, laundryFee, ambulanceFee,
            miscellaneousFee, subtotal, tax, discount, totalAmount, status,
            paymentMethod != null ? paymentMethod : "", createdAt.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
        );
    }
    
    public static Bill fromFileString(String line) {
        String[] parts = line.split(",", -1);
        if (parts.length < 26) return null;
        
        Bill bill = new Bill();
        DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
        
        bill.billId = parts[0];
        bill.patientId = parts[1];
        bill.patientName = parts[2];
        bill.admissionDate = parts[3];
        bill.dischargeDate = parts[4];
        bill.totalStayDays = Integer.parseInt(parts[5]);
        bill.roomNumber = parts[6];
        bill.roomRentPerDay = Double.parseDouble(parts[7]);
        bill.totalRoomRent = Double.parseDouble(parts[8]);
        bill.doctorFee = Double.parseDouble(parts[9]);
        bill.nurseFee = Double.parseDouble(parts[10]);
        bill.medicationFee = Double.parseDouble(parts[11]);
        bill.labTestFee = Double.parseDouble(parts[12]);
        bill.surgeryFee = Double.parseDouble(parts[13]);
        bill.utilitiesFee = Double.parseDouble(parts[14]);
        bill.mealsFee = Double.parseDouble(parts[15]);
        bill.laundryFee = Double.parseDouble(parts[16]);
        bill.ambulanceFee = Double.parseDouble(parts[17]);
        bill.miscellaneousFee = Double.parseDouble(parts[18]);
        bill.subtotal = Double.parseDouble(parts[19]);
        bill.tax = Double.parseDouble(parts[20]);
        bill.discount = Double.parseDouble(parts[21]);
        bill.totalAmount = Double.parseDouble(parts[22]);
        bill.status = parts[23];
        bill.paymentMethod = parts[24].isEmpty() ? null : parts[24];
        bill.createdAt = LocalDateTime.parse(parts[25], formatter);
        
        return bill;
    }
    
    @Override
    public String toString() {
        return String.format("Bill %s - Patient: %s, Total: $%.2f, Status: %s",
            billId, patientName, totalAmount, status);
    }
}
