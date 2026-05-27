package com.example.subscription.util;

import com.example.subscription.enums.SubscriptionType;

public class SubscriptionAmountUtil {

    private SubscriptionAmountUtil() {}

    public static int getAmount(SubscriptionType type) {
        return switch (type) {
            case DAILY -> 10;
            case WEEKLY -> 50;
            case QUARTERLY -> 150;
            case ANNUALLY -> 500;
        };
    }
}