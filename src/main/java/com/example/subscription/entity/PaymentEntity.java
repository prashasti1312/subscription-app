package com.example.subscription.entity;

import com.example.subscription.enums.PaymentStatus;
import com.example.subscription.enums.SubscriptionType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "bills")
public class PaymentEntity {

    @Id
    private String paymentId;
    private String userId;
    private SubscriptionType subscriptionType;
    private Integer amount;
    private PaymentStatus status;
    private LocalDateTime paidAt;

}