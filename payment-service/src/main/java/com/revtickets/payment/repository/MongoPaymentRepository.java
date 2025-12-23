package com.revtickets.payment.repository;

import com.revtickets.payment.model.MongoPayment;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface MongoPaymentRepository extends MongoRepository<MongoPayment, String> {
    Optional<MongoPayment> findByOrderId(String orderId);
}
