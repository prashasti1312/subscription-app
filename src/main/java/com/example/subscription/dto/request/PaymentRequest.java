package com.example.subscription.dto.request;

import com.example.subscription.enums.SubscriptionType;

import jakarta.validation.constraints.NotNull;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentRequest {

    @NotNull(message = "isPaymentDone is required")
    private Boolean isPaymentDone;

    @NotNull(message = "subscriptionType is required")
    private SubscriptionType subscriptionType;
}