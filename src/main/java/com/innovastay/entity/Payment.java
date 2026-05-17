package com.innovastay.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Payment")
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "paymentId")
    private Integer paymentId;

    @ManyToOne
    @JoinColumn(name = "bookingId", nullable = false) // ✅ match SQL column name
    private Booking booking;

    @Column(nullable = false)
    private double amount;

    @Column(nullable = false)
    private String method;

    @Column(nullable = false)
    private String status = "Pending";

    public void markSuccess() { this.status = "Success"; }
    public void markFailed() { this.status = "Failed"; }

    // Getters and setters
    public Integer getPaymentId() { return paymentId; }
    public void setPaymentId(Integer paymentId) { this.paymentId = paymentId; }

    public Booking getBooking() { return booking; }
    public void setBooking(Booking booking) { this.booking = booking; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getMethod() { return method; }
    public void setMethod(String method) { this.method = method; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
