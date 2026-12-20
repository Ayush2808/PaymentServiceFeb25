package com.scaler.paymentservicefeb25.paymentgateway;

import org.springframework.stereotype.Service;

@Service
public class RazorpayPaymentGateway implements com.scaler.paymentservicefeb25.paymentgateway.PaymentGateway {
    @Override
    public String initiatePayment(Long orderId, String phoneNumber) {
        return null;
    }
}
