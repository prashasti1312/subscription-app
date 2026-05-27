package com.example.subscription.service;

import com.example.subscription.dto.request.CreateUserRequest;
import com.example.subscription.dto.request.PaymentRequest;
import com.example.subscription.dto.response.PaymentResponse;
import com.example.subscription.dto.response.SubscriptionResponse;
import com.example.subscription.dto.response.UserResponse;
import com.example.subscription.entity.PaymentEntity;
import com.example.subscription.entity.SubscriptionEntity;
import com.example.subscription.entity.UserEntity;
import com.example.subscription.enums.PaymentStatus;
import com.example.subscription.enums.SubscriptionStatus;
import com.example.subscription.exception.BadRequestException;
import com.example.subscription.exception.DuplicateResourceException;
import com.example.subscription.exception.ResourceNotFoundException;
import com.example.subscription.repository.PaymentRepository;
import com.example.subscription.repository.SubscriptionRepository;
import com.example.subscription.repository.UserRepository;
import com.example.subscription.util.DueDateUtil;
import com.example.subscription.util.SubscriptionAmountUtil;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SubscriptionService {

    private final UserRepository userRepository;

    private final SubscriptionRepository subscriptionRepository;

    private final PaymentRepository paymentRepository;


    @Transactional
    public UserResponse createUser(CreateUserRequest request) {

        if (userRepository.existsById(request.getUserId())) {
            throw new DuplicateResourceException("User ID already exists");
        }

        userRepository.findByUserPhone(request.getUserPhone())
                .ifPresent(existing -> {
                    throw new DuplicateResourceException(
                            "Phone number already linked with another user");
                });

        UserEntity user = UserEntity.builder()
                .userId(request.getUserId())
                .userName(request.getUserName())
                .userPhone(request.getUserPhone())
                .createdAt(LocalDateTime.now())
                .build();

        userRepository.save(user);

        return toUserResponse(user);
    }


    public UserResponse getUser(String userId) {

        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found for userId: " + userId));

        return toUserResponse(user);
    }


    public SubscriptionResponse getSubscription(String userId) {

        userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found for userId: " + userId));

        SubscriptionEntity subscription = subscriptionRepository
                .findByUserId(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "No subscription found for userId: " + userId));

        return toSubscriptionResponse(subscription);
    }


    @Transactional
    public PaymentResponse makePayment(String userId, PaymentRequest request) {

        userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found for userId: " + userId));

        if (!Boolean.TRUE.equals(request.getIsPaymentDone())) {
            throw new BadRequestException("Payment was not confirmed. Set isPaymentDone to true.");
        }

        int amount = SubscriptionAmountUtil.getAmount(request.getSubscriptionType());

        // Create payment record
        PaymentEntity payment = PaymentEntity.builder()
                .paymentId(UUID.randomUUID().toString())
                .userId(userId)
                .subscriptionType(request.getSubscriptionType())
                .amount(amount)
                .status(PaymentStatus.SUCCESS)
                .paidAt(LocalDateTime.now())
                .build();

        paymentRepository.save(payment);

        // Create or update subscription
        SubscriptionEntity subscription = subscriptionRepository
                .findByUserId(userId)
                .orElse(SubscriptionEntity.builder()
                        .subscriptionId("SUB_" + userId)
                        .userId(userId)
                        .createdAt(LocalDateTime.now())
                        .build());

        subscription.setSubscriptionType(request.getSubscriptionType());
        subscription.setSubscriptionAmount(amount);
        subscription.setSubscriptionStatus(SubscriptionStatus.ACTIVE);
        subscription.setNextDueDate(
                DueDateUtil.calculateNextDueDate(request.getSubscriptionType()));
        subscription.setUpdatedAt(LocalDateTime.now());

        subscriptionRepository.save(subscription);

        return toPaymentResponse(payment);
    }


    public PaymentResponse getLastPayment(String userId) {

        userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found for userId: " + userId));

        PaymentEntity payment = paymentRepository
                .findTopByUserIdOrderByPaidAtDesc(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "No payment found for userId: " + userId));

        return toPaymentResponse(payment);
    }


    @Transactional
    public String deactivateSubscription(String userId) {

        userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found for userId: " + userId));

        SubscriptionEntity subscription = subscriptionRepository
                .findByUserId(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "No subscription found for userId: " + userId));

        if (subscription.getSubscriptionStatus() == SubscriptionStatus.DEACTIVE) {
            throw new BadRequestException("Subscription is already deactivated.");
        }

        subscription.setSubscriptionStatus(SubscriptionStatus.DEACTIVE);
        subscription.setUpdatedAt(LocalDateTime.now());
        subscriptionRepository.save(subscription);

        return "Subscription deactivated successfully";
    }


    @Transactional
    public String deleteUser(String userId) {

        userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found for userId: " + userId));

        subscriptionRepository.deleteByUserId(userId);
        paymentRepository.deleteByUserId(userId);
        userRepository.deleteById(userId);

        return "User and all associated data deleted successfully";
    }


    // ─── Mappers ────────────────────────────────────────────────────────────

    private UserResponse toUserResponse(UserEntity user) {
        return UserResponse.builder()
                .userId(user.getUserId())
                .userName(user.getUserName())
                .userPhone(user.getUserPhone())
                .createdAt(user.getCreatedAt())
                .build();
    }

    private SubscriptionResponse toSubscriptionResponse(SubscriptionEntity s) {
        return SubscriptionResponse.builder()
                .subscriptionId(s.getSubscriptionId())
                .userId(s.getUserId())
                .subscriptionType(s.getSubscriptionType())
                .subscriptionAmount(s.getSubscriptionAmount())
                .subscriptionStatus(s.getSubscriptionStatus())
                .nextDueDate(s.getNextDueDate())
                .createdAt(s.getCreatedAt())
                .updatedAt(s.getUpdatedAt())
                .build();
    }

    private PaymentResponse toPaymentResponse(PaymentEntity p) {
        return PaymentResponse.builder()
                .paymentId(p.getPaymentId())
                .userId(p.getUserId())
                .subscriptionType(p.getSubscriptionType())
                .amount(p.getAmount())
                .status(p.getStatus())
                .paidAt(p.getPaidAt())
                .build();
    }
}