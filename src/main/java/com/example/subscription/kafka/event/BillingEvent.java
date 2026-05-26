package com.example.subscription.kafka.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BillingEvent {    
    private String userId;
    private String subscriptionId;
    private Integer amount;
    private LocalDate dueDate;
}