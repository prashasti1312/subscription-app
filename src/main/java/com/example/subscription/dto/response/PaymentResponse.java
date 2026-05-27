package com.example.subscription.dto.response;

import com.example.subscription.enums.PaymentStatus;
import com.example.subscription.enums.SubscriptionType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentResponse {

    private String paymentId;

    private String userId;

    private SubscriptionType subscriptionType;

    private Integer amount;

    private PaymentStatus status;

    private LocalDateTime paidAt;
}