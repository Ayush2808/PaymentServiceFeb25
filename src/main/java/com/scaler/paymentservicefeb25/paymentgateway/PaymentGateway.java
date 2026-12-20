package com.scaler.paymentservicefeb25.paymentgateway;

import com.stripe.exception.StripeException;

public interface PaymentGateway {
    String initiatePayment(Long orderId, String phoneNumber);
}