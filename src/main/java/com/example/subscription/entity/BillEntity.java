package com.example.subscription.entity;

import com.example.subscription.enums.BillStatus;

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
public class BillEntity {

    @Id
    private String billId;

    private String userId;

    private Integer totalAmount;

    private BillStatus status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}