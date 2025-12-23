package com.revtickets.payment.controller;

import com.revtickets.payment.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/payment")
public class PaymentController {
    
    @Autowired
    private PaymentService paymentService;
    
    @Value("${razorpay.key}")
    private String razorpayKey;
    
    @PostMapping("/create-order")
    public ResponseEntity<?> createOrder(@RequestBody Map<String, Object> data) {
        try {
            Integer amount = (Integer) data.get("amount");
            Map<String, Object> response = paymentService.createOrder(amount);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(Map.of("error", "Failed to create order: " + e.getMessage()));
        }
    }
    
    @PostMapping("/verify")
    public ResponseEntity<?> verifyPayment(@RequestBody Map<String, String> data) {
        try {
            String orderId = data.get("razorpay_order_id");
            String paymentId = data.get("razorpay_payment_id");
            String signature = data.get("razorpay_signature");
            
            Map<String, Object> response = paymentService.verifyPayment(orderId, paymentId, signature);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("status", "failed", "message", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(Map.of("error", "Payment verification failed: " + e.getMessage()));
        }
    }
    
    @GetMapping("/key")
    public ResponseEntity<?> getKey() {
        return ResponseEntity.ok(Map.of("keyId", razorpayKey));
    }
    
    @PostMapping("/success")
    public ResponseEntity<?> paymentSuccess(@RequestBody Map<String, Object> data) {
        try {
            String paymentId = (String) data.get("paymentId");
            String orderId = (String) data.get("orderId");
            Double amount = ((Number) data.get("amount")).doubleValue();
            
            paymentService.processPaymentSuccess(paymentId, orderId, amount);
            
            return ResponseEntity.ok(Map.of("message", "Payment updated successfully"));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(Map.of("error", "Failed to update payment: " + e.getMessage()));
        }
    }

    @GetMapping("/by-razorpay/{paymentId}")
    public ResponseEntity<?> getPaymentByRazorpayId(@PathVariable String paymentId) {
        return ResponseEntity.ok(paymentService.getPaymentByRazorpayId(paymentId));
    }
}
