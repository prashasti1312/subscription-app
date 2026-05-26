package com.example.subscription.dto.response;

import com.example.subscription.enums.SubscriptionStatus;
import com.example.subscription.enums.SubscriptionType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SubscriptionResponse {

    private String subscriptionId;

    private String userId;

    private SubscriptionType subscriptionType;

    private Integer subscriptionAmount;

    private SubscriptionStatus subscriptionStatus;

    private LocalDate nextDueDate;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}