package com.example.subscription.scheduler;

import com.example.subscription.entity.SubscriptionEntity;
import com.example.subscription.enums.SubscriptionStatus;
import com.example.subscription.kafka.event.BillingEvent;
import com.example.subscription.kafka.producer.BillingProducer;
import com.example.subscription.repository.SubscriptionRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class BillingScheduler {

        private final SubscriptionRepository subscriptionRepository;

        private final BillingProducer billingProducer;

        @Scheduled(cron = "0 28 15 * * *")
        public void generateBills() {

                log.info("Billing scheduler started");

                List<SubscriptionEntity> subscriptions = subscriptionRepository
                                .findBySubscriptionStatusAndNextDueDate(
                                                SubscriptionStatus.ACTIVE,
                                                LocalDate.now());

                for (SubscriptionEntity subscription : subscriptions) {

                        BillingEvent event = BillingEvent.builder()
                                        .userId(subscription.getUserId())
                                        .subscriptionId(
                                                        subscription.getSubscriptionId())
                                        .amount(
                                                        subscription.getSubscriptionAmount())
                                        .dueDate(
                                                        subscription.getNextDueDate())
                                        .build();

                        billingProducer.sendBillingEvent(event);

                        log.info(
                                        "Billing event sent for userId : {}",
                                        subscription.getUserId());
                }

                log.info("Billing scheduler completed");
        }
}