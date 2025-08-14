package com.tekstac.models;

public class Payment {
    private int paymentId;
    private int paymentAmount;
    private String paymentDesc;
    private String paymentDate;
    private String customerName;
    private String paymentStatus;
    private String paymentMode;

    public Payment() { }

    public Payment(int paymentId, int paymentAmount, String paymentDesc, String paymentDate,
                   String customerName, String paymentStatus, String paymentMode) {
        this.paymentId = paymentId;
        this.paymentAmount = paymentAmount;
        this.paymentDesc = paymentDesc;
        this.paymentDate = paymentDate;
        this.customerName = customerName;
        this.paymentStatus = paymentStatus;
        this.paymentMode = paymentMode;
    }

    // getters and setters
    public int getPaymentId() { return paymentId; }
    public void setPaymentId(int paymentId) { this.paymentId = paymentId; }
    public int getPaymentAmount() { return paymentAmount; }
    public void setPaymentAmount(int paymentAmount) { this.paymentAmount = paymentAmount; }
    public String getPaymentDesc() { return paymentDesc; }
    public void setPaymentDesc(String paymentDesc) { this.paymentDesc = paymentDesc; }
    public String getPaymentDate() { return paymentDate; }
    public void setPaymentDate(String paymentDate) { this.paymentDate = paymentDate; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }
    public String getPaymentMode() { return paymentMode; }
    public void setPaymentMode(String paymentMode) { this.paymentMode = paymentMode; }
}
