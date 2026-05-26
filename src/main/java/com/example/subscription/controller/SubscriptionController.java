package com.example.subscription.controller;

import com.example.subscription.dto.request.CreateSubscriptionRequest;
import com.example.subscription.dto.request.PaymentRequest;
import com.example.subscription.dto.request.UpdateSubscriptionRequest;
import com.example.subscription.entity.BillEntity;
import com.example.subscription.entity.SubscriptionEntity;
import com.example.subscription.service.SubscriptionService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/subscription")
@RequiredArgsConstructor
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    @PostMapping("/create")
    public ResponseEntity<String> createSubscription(
            @Valid @RequestBody
            CreateSubscriptionRequest request) {

        return ResponseEntity.ok(
                subscriptionService.createSubscription(request));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<SubscriptionEntity> getSubscription(
            @PathVariable String userId) {

        return ResponseEntity.ok(
                subscriptionService.getSubscription(userId));
    }

    @PatchMapping("/{userId}")
    public ResponseEntity<String> updateSubscription(
            @PathVariable String userId,

            @Valid @RequestBody
            UpdateSubscriptionRequest request) {

        return ResponseEntity.ok(
                subscriptionService
                        .updateSubscription(userId, request));
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<String> deleteSubscription(
            @PathVariable String userId) {

        return ResponseEntity.ok(
                subscriptionService
                        .deleteSubscription(userId));
    }

    @GetMapping("/bill/{userId}")
    public ResponseEntity<BillEntity> getBill(
            @PathVariable String userId) {

        return ResponseEntity.ok(
                subscriptionService.getBill(userId));
    }

    @PostMapping("/payment/{userId}")
    public ResponseEntity<String> makePayment(
            @PathVariable String userId,

            @Valid @RequestBody
            PaymentRequest request) {

        return ResponseEntity.ok(
                subscriptionService
                        .makePayment(userId, request));
    }
}