package com.example.subscription.util;

import com.example.subscription.enums.SubscriptionType;

import java.time.LocalDate;

public class DueDateUtil {

    public static LocalDate calculateNextDueDate(
            SubscriptionType subscriptionType) {

        LocalDate today = LocalDate.now();

        return switch (subscriptionType) {

            case DAILY ->
                    today.plusDays(1);

            case WEEKLY ->
                    today.plusWeeks(1);

            case QUARTERLY ->
                    today.plusMonths(3);

            case ANNUALLY ->
                    today.plusYears(1);
        };
    }
}