package com.example.subscription.repository;

import com.example.subscription.entity.PaymentEntity;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PaymentRepository extends MongoRepository<PaymentEntity, String> {

    Optional<PaymentEntity> findTopByUserIdOrderByPaidAtDesc(String userId);

    void deleteByUserId(String userId);
}