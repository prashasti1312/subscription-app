package com.example.subscription.dto.response;

import com.example.subscription.enums.BillStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BillResponse {

    private String billId;

    private String userId;

    private Integer totalAmount;

    private BillStatus status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}