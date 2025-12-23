package com.revtickets.payment.service;

import com.revtickets.payment.model.MongoPayment;
import com.revtickets.payment.model.Payment;
import com.revtickets.payment.repository.MongoPaymentRepository;
import com.revtickets.payment.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

@Service
public class PaymentService {
    
    @Autowired
    private PaymentRepository paymentRepository;
    
    @Autowired
    private MongoPaymentRepository mongoPaymentRepository;
    
    public Map<String, Object> createOrder(Integer amount) {
        String orderId = "order_" + System.currentTimeMillis();
        
        // Store payment record in MySQL
        Payment payment = new Payment();
        payment.setRazorpayOrderId(orderId);
        payment.setAmount(amount.doubleValue());
        payment.setCurrency("INR");
        payment.setStatus("CREATED");
        payment.setPaymentDate(LocalDateTime.now());
        paymentRepository.save(payment);
        
        // Also save to MongoDB for tracking
        MongoPayment mongoPayment = new MongoPayment();
        mongoPayment.setOrderId(orderId);
        mongoPayment.setPaymentId(null);
        mongoPayment.setAmount(amount.doubleValue());
        mongoPayment.setStatus("CREATED");
        mongoPayment.setTimestamp(LocalDateTime.now());
        mongoPaymentRepository.save(mongoPayment);
        
        return Map.of(
            "orderId", orderId,
            "amount", amount * 100,
            "currency", "INR",
            "keyId", "rzp_test_mock" // In prod this should come from properties
        );
    }
    
    public Map<String, Object> verifyPayment(String orderId, String paymentId, String signature) {
        Payment payment = paymentRepository.findByRazorpayOrderId(orderId).orElse(null);
        
        if (payment != null) {
            payment.setRazorpayPaymentId(paymentId);
            payment.setRazorpaySignature(signature);
            payment.setStatus("CAPTURED");
            paymentRepository.save(payment);
            
            // Update MongoDB payment record
            MongoPayment mongoPayment = mongoPaymentRepository.findByOrderId(orderId).orElse(null);
            
            if (mongoPayment != null) {
                mongoPayment.setPaymentId(paymentId);
                mongoPayment.setStatus("CAPTURED");
                mongoPayment.setTimestamp(LocalDateTime.now());
                mongoPaymentRepository.save(mongoPayment);
            }
            
            return Map.of(
                "status", "success",
                "message", "Payment verified successfully",
                "paymentId", paymentId,
                "orderId", orderId
            );
        } else {
            throw new RuntimeException("Order not found");
        }
    }
    
    public void processPaymentSuccess(String paymentId, String orderId, Double amount) {
        Payment payment = paymentRepository.findByRazorpayPaymentId(paymentId)
            .orElse(paymentRepository.findByRazorpayOrderId(orderId).orElse(null));
            
        if (payment != null) {
            payment.setRazorpayPaymentId(paymentId);
            payment.setAmount(amount);
            payment.setStatus("SUCCESS");
            paymentRepository.save(payment);
        }
        
        MongoPayment mongoPayment = mongoPaymentRepository.findByOrderId(orderId).orElse(null);
        if (mongoPayment == null) {
             // If order was created client-side or not found, create a new record
             mongoPayment = new MongoPayment();
             mongoPayment.setOrderId(orderId);
             mongoPayment.setTimestamp(LocalDateTime.now());
        }
        
        mongoPayment.setPaymentId(paymentId);
        mongoPayment.setAmount(amount);
        mongoPayment.setStatus("SUCCESS");
        mongoPaymentRepository.save(mongoPayment);
    }

    public Payment getPaymentByRazorpayId(String id) {
        return paymentRepository.findByRazorpayPaymentId(id)
            .orElse(paymentRepository.findByRazorpayOrderId(id).orElse(null));
    }
}
