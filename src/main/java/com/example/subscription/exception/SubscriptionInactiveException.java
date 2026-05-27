package com.example.subscription.exception;

public class SubscriptionInactiveException extends RuntimeException{
    public SubscriptionInactiveException(String message) {
        super(message);
    }    
}
