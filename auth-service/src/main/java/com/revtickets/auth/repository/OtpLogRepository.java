package com.revtickets.auth.repository;

import com.revtickets.auth.model.OtpLog;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OtpLogRepository extends MongoRepository<OtpLog, String> {
    List<OtpLog> findByEmail(String email);
}
