package com.revtickets.payment.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Document(collection = "payments")
@org.springframework.data.annotation.TypeAlias("com.revtickets.model.MongoPayment")
@Data
@NoArgsConstructor
public class MongoPayment {
    @Id
    private String id;
    
    private String orderId; // Razorpay Order ID
    private String paymentId; // Razorpay Payment ID
    private Double amount;
    private String status;
    private LocalDateTime timestamp;
}
