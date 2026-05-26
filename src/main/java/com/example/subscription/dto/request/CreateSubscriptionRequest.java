package com.example.subscription.dto.request;

import com.example.subscription.enums.SubscriptionType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateSubscriptionRequest {

    @NotBlank(message = "userId is required")
    @Size(
            min = 6,
            message = "userId must be at least 6 characters")
    private String userId;

    @NotBlank(message = "userName is required")
    private String userName;

    @NotBlank(message = "phoneNumber is required")
    @Pattern(
            regexp = "^[0-9]{10}$",
            message = "Phone number must be exactly 10 digits")
    private String userPhone;

    @NotNull(message = "subscriptionType is required")
    private SubscriptionType subscriptionType;
}