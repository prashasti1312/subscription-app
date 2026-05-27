package com.example.subscription.kafka.consumer;

import com.example.subscription.entity.SubscriptionEntity;
import com.example.subscription.enums.SubscriptionStatus;
import com.example.subscription.exception.ResourceNotFoundException;
import com.example.subscription.kafka.event.BillingEvent;
import com.example.subscription.repository.SubscriptionRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class BillingConsumer {

    private final SubscriptionRepository subscriptionRepository;

    @Transactional
    @KafkaListener(
            topics = "subscription-billing-topic",
            groupId = "billing-group")
    public void consume(BillingEvent event) {

        log.info("Received billing event : {}", event);

        SubscriptionEntity subscription = subscriptionRepository
                .findByUserId(event.getUserId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Subscription not found for userId: " + event.getUserId()));

        subscription.setSubscriptionStatus(SubscriptionStatus.DEACTIVE);
        subscription.setUpdatedAt(LocalDateTime.now());
        subscriptionRepository.save(subscription);

        log.info("Subscription deactivated for userId : {}", event.getUserId());
    }
}