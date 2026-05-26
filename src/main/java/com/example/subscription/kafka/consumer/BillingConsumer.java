package com.example.subscription.kafka.consumer;

import com.example.subscription.entity.BillEntity;
import com.example.subscription.entity.SubscriptionEntity;
import com.example.subscription.enums.BillStatus;
import com.example.subscription.kafka.event.BillingEvent;
import com.example.subscription.repository.BillRepository;
import com.example.subscription.repository.SubscriptionRepository;
import com.example.subscription.util.DueDateUtil;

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

    private final BillRepository billRepository;
    private final SubscriptionRepository subscriptionRepository;

    @Transactional
    @KafkaListener(
            topics = "subscription-billing-topic",
            groupId = "billing-group")
    public void consume(BillingEvent event) {

        log.info("Received billing event : {}",event);

        
        BillEntity bill = billRepository
                .findByUserId(event.getUserId())
                .orElse(
                        BillEntity.builder()
                                .billId(
                                        "BILL_" +
                                                event.getUserId())
                                .userId(
                                        event.getUserId())
                                .totalAmount(0)
                                .status(
                                        BillStatus.COMPLETED)
                                .createdAt(
                                        LocalDateTime.now())
                                .build()
                );
        SubscriptionEntity subs=subscriptionRepository.findByUserId(event.getUserId()).orElseThrow(
                () -> new RuntimeException("Subscription not found"));
                
        subs.setNextDueDate(DueDateUtil.calculateNextDueDate(subs.getSubscriptionType()));
        subs.setUpdatedAt(LocalDateTime.now());
        subscriptionRepository.save(subs);

        bill.setTotalAmount(
                bill.getTotalAmount()
                        + event.getAmount());

        bill.setStatus(BillStatus.PENDING);

        bill.setUpdatedAt(LocalDateTime.now());

        billRepository.save(bill);

        log.info(
                "Bill updated successfully for userId : {}",
                event.getUserId());
    }
}