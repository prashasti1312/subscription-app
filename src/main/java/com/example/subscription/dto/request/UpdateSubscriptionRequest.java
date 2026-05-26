package com.example.subscription.dto.request;

import com.example.subscription.enums.SubscriptionType;

import jakarta.validation.constraints.NotNull;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateSubscriptionRequest {

    @NotNull(message = "subscriptionType is required")
    private SubscriptionType subscriptionType;
}