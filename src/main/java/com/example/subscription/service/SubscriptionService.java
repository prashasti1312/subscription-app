package com.example.subscription.service;

import com.example.subscription.dto.request.CreateSubscriptionRequest;
import com.example.subscription.dto.request.PaymentRequest;
import com.example.subscription.dto.request.UpdateSubscriptionRequest;
import com.example.subscription.entity.BillEntity;
import com.example.subscription.entity.SubscriptionEntity;
import com.example.subscription.entity.UserEntity;
import com.example.subscription.enums.BillStatus;
import com.example.subscription.enums.SubscriptionStatus;
import com.example.subscription.exception.BadRequestException;
import com.example.subscription.exception.DuplicateResourceException;
import com.example.subscription.exception.ResourceNotFoundException;
import com.example.subscription.repository.BillRepository;
import com.example.subscription.repository.SubscriptionRepository;
import com.example.subscription.repository.UserRepository;
import com.example.subscription.util.DueDateUtil;
import com.example.subscription.util.SubscriptionAmountUtil;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class SubscriptionService {

    private final UserRepository userRepository;

    private final SubscriptionRepository subscriptionRepository;

    private final BillRepository billRepository;


    @Transactional
    public String createSubscription(
            CreateSubscriptionRequest request) {

        if (userRepository.existsById(request.getUserId())) {
            throw new DuplicateResourceException("User ID already exists");
        }

        userRepository.findByUserPhone(
                        request.getUserPhone())
                .ifPresent(user -> {

                    if (!user.getUserId()
                            .equals(request.getUserId())) {

                        throw new DuplicateResourceException(
                                "Phone number already linked with another user");
                    }
                });

        UserEntity user = UserEntity.builder()
                .userId(request.getUserId())
                .userName(request.getUserName())
                .userPhone(request.getUserPhone())
                .createdAt(LocalDateTime.now())
                .build();

        userRepository.save(user);

        int amount =
                SubscriptionAmountUtil.getAmount(
                        request.getSubscriptionType());

        SubscriptionEntity subscription =
                SubscriptionEntity.builder()
                        .subscriptionId(
                                "SUB_" + request.getUserId())
                        .userId(request.getUserId())
                        .subscriptionType(
                                request.getSubscriptionType())
                        .subscriptionAmount(amount)
                        .subscriptionStatus(
                                SubscriptionStatus.ACTIVE)
                        .nextDueDate(
                                DueDateUtil.calculateNextDueDate(
                                        request.getSubscriptionType()))
                        .createdAt(LocalDateTime.now())
                        .updatedAt(LocalDateTime.now())
                        .build();

        subscriptionRepository.save(subscription);

        BillEntity bill = BillEntity.builder()
                .billId("BILL_" + request.getUserId())
                .userId(request.getUserId())
                .totalAmount(0)
                .status(BillStatus.COMPLETED)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        billRepository.save(bill);

        return "Subscription created successfully";
    }


    public SubscriptionEntity getSubscription(
            String userId) {

        SubscriptionEntity subscription =
                subscriptionRepository
                        .findByUserId(userId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Subscription not found"));

        if (subscription.getSubscriptionStatus()
                != SubscriptionStatus.ACTIVE) {

            throw new BadRequestException(
                    "Subscription is deactivated");
        }

        return subscription;
    }


    @Transactional
    public String updateSubscription(
            String userId,
            UpdateSubscriptionRequest request) {

        BillEntity bill =
                billRepository.findByUserId(userId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Bill not found"));

        if (bill.getTotalAmount() > 0) {

            throw new BadRequestException(
                    "Pending bill exists");
        }

        SubscriptionEntity subscription =
                subscriptionRepository
                        .findByUserId(userId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Subscription not found"));

        subscription.setSubscriptionType(
                request.getSubscriptionType());

        subscription.setSubscriptionAmount(
                SubscriptionAmountUtil.getAmount(
                        request.getSubscriptionType()));

        subscription.setNextDueDate(
                DueDateUtil.calculateNextDueDate(
                        request.getSubscriptionType()));
        subscription.setSubscriptionStatus(SubscriptionStatus.ACTIVE);
        subscription.setUpdatedAt(
                LocalDateTime.now());

        subscriptionRepository.save(subscription);

        return "Subscription updated successfully";
    }


    @Transactional
    public String deleteSubscription(String userId) {

        BillEntity bill = billRepository.findByUserId(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Subscription not found"));

        if (bill.getTotalAmount() > 0) {
            throw new BadRequestException("First pay bill");
        }

        SubscriptionEntity subscription =
                subscriptionRepository
                        .findByUserId(userId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Subscription not found"));

        subscription.setSubscriptionStatus(
                SubscriptionStatus.DEACTIVE);

        subscription.setUpdatedAt(
                LocalDateTime.now());

        subscriptionRepository.save(subscription);

        return "Subscription deactivated successfully";
    }

    public BillEntity getBill(String userId) {

        return billRepository
                .findByUserId(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Bill not found"));
    }


    @Transactional
    public String makePayment(
            String userId,
            PaymentRequest request) {

        BillEntity bill =
                billRepository
                        .findByUserId(userId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Bill not found"));

        if (Boolean.TRUE.equals(
                request.getIsPaymentDone())) {

            bill.setStatus(BillStatus.COMPLETED);

            bill.setTotalAmount(0);

            bill.setUpdatedAt(
                    LocalDateTime.now());

            billRepository.save(bill);
        }

        return "Payment successful";
    }
}