package com.example.subscription.repository;

import com.example.subscription.entity.SubscriptionEntity;
import com.example.subscription.enums.SubscriptionStatus;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface SubscriptionRepository extends MongoRepository<SubscriptionEntity, String> {

    Optional<SubscriptionEntity> findByUserId(String userId);

    List<SubscriptionEntity> findBySubscriptionStatusAndNextDueDate(
            SubscriptionStatus subscriptionStatus,
            LocalDate nextDueDate);

    void deleteByUserId(String userId);
}