package com.LowLevelDesign.questions.paymentGateway;

import com.LowLevelDesign.questions.paymentGateway.gateway.PaymentGateway;

public class PaymentService {

    private PaymentGateway paymentGateway;
    private static PaymentService instance = null;

    public static PaymentService getInstance() {
        if (instance == null) {
            instance = new PaymentService();
        }
        return instance;
    }

    public void setPaymentGateway(PaymentGateway paymentGateway){
        this.paymentGateway = paymentGateway;
    }

    public boolean processPayment(PaymentRequest request) {
        if (paymentGateway == null) {
            System.out.println("[PaymentService] No payment gateway selected.");
            return false;
        }
        return paymentGateway.processPayment(request);
    }
}
