package com.example.subscription.util;

import com.example.subscription.enums.SubscriptionType;

public class SubscriptionAmountUtil {

    /*
     * HARDCODED PRICES
     */
    public static Integer getAmount(
            SubscriptionType subscriptionType) {

        return switch (subscriptionType) {

            case DAILY -> 10;

            case WEEKLY -> 50;

            case QUARTERLY -> 500;

            case ANNUALLY -> 2000;
        };
    }
}