package com.example.subscription.controller;

import com.example.subscription.dto.request.CreateUserRequest;
import com.example.subscription.dto.request.PaymentRequest;
import com.example.subscription.dto.response.PaymentResponse;
import com.example.subscription.dto.response.SubscriptionResponse;
import com.example.subscription.dto.response.UserResponse;
import com.example.subscription.service.SubscriptionService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class SubscriptionController {

    private final SubscriptionService subscriptionService;


    @PostMapping("/user")
    public ResponseEntity<UserResponse> createUser(
            @Valid @RequestBody CreateUserRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(subscriptionService.createUser(request));
    }


    @GetMapping("/user/{userId}")
    public ResponseEntity<UserResponse> getUser(
            @PathVariable String userId) {

        return ResponseEntity.ok(subscriptionService.getUser(userId));
    }


    @DeleteMapping("/user/{userId}")
    public ResponseEntity<String> deleteUser(
            @PathVariable String userId) {

        return ResponseEntity.ok(subscriptionService.deleteUser(userId));
    }


    @GetMapping("/subscription/{userId}")
    public ResponseEntity<SubscriptionResponse> getSubscription(
            @PathVariable String userId) {

        return ResponseEntity.ok(subscriptionService.getSubscription(userId));
    }


    @PatchMapping("/subscription/{userId}/deactivate")
    public ResponseEntity<String> deactivateSubscription(
            @PathVariable String userId) {

        return ResponseEntity.ok(subscriptionService.deactivateSubscription(userId));
    }


    @PostMapping("/payment/{userId}")
    public ResponseEntity<PaymentResponse> makePayment(
            @PathVariable String userId,
            @Valid @RequestBody PaymentRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(subscriptionService.makePayment(userId, request));
    }

    
    @GetMapping("/payment/{userId}")
    public ResponseEntity<PaymentResponse> getLastPayment(
            @PathVariable String userId) {

        return ResponseEntity.ok(subscriptionService.getLastPayment(userId));
    }
}