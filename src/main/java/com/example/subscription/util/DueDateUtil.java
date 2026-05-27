package com.example.subscription.util;

import com.example.subscription.enums.SubscriptionType;

import java.time.LocalDate;

public class DueDateUtil {

    private DueDateUtil() {}

    public static LocalDate calculateNextDueDate(SubscriptionType type) {
        return switch (type) {
            case DAILY -> LocalDate.now().plusDays(1);
            case WEEKLY -> LocalDate.now().plusWeeks(1);
            case QUARTERLY -> LocalDate.now().plusMonths(3);
            case ANNUALLY -> LocalDate.now().plusYears(1);
        };
    }
}