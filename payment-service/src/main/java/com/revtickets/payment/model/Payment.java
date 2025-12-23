package com.revtickets.payment.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String razorpayOrderId;
    private String razorpayPaymentId;
    private String razorpaySignature;
    
    private Double amount;
    private String currency; // usually "INR"
    private String status; // Created, Captured, Failed
    
    @Column(name = "user_id")
    private Long userId; // Link payment to user ID
    
    @Column(nullable = true)
    private String ticketId; // Link payment to ticket
    
    private LocalDateTime paymentDate;

    public Payment(String razorpayOrderId, String razorpayPaymentId, String razorpaySignature, Double amount, String status) {
        this.razorpayOrderId = razorpayOrderId;
        this.razorpayPaymentId = razorpayPaymentId;
        this.razorpaySignature = razorpaySignature;
        this.amount = amount;
        this.currency = "INR";
        this.status = status;
        this.paymentDate = LocalDateTime.now();
    }
}
