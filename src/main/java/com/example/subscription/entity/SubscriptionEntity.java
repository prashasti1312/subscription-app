package com.example.subscription.entity;

import com.example.subscription.enums.SubscriptionStatus;
import com.example.subscription.enums.SubscriptionType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "subscriptions")
public class SubscriptionEntity {

    @Id
    private String subscriptionId;

    private String userId;

    private SubscriptionType subscriptionType;

    private SubscriptionStatus subscriptionStatus;

    private Integer subscriptionAmount;

    private LocalDate nextDueDate;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}