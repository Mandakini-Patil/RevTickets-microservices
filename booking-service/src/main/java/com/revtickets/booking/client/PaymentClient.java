package com.revtickets.booking.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "payment-service")
public interface PaymentClient {

    @GetMapping("/api/payment/by-razorpay/{paymentId}")
    Object getPaymentByRazorpayId(@PathVariable("paymentId") String paymentId);
    
    // Placeholder for process payment if needed
    // @PostMapping("/api/payments")
    // PaymentDto processPayment(@RequestBody PaymentDto paymentDto);
}
