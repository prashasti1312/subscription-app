package com.example.subscription.kafka.producer;

import com.example.subscription.kafka.event.BillingEvent;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class BillingProducer {

    private static final String TOPIC =
            "subscription-billing-topic";

    private final KafkaTemplate<String, BillingEvent>
            kafkaTemplate;

    public void sendBillingEvent(
            BillingEvent event) {

        kafkaTemplate.send(
                TOPIC,
                event.getUserId(),
                event);

        log.info(
                "Billing event published : {}",
                event);
    }
}