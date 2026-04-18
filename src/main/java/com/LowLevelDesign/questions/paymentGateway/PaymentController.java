package com.LowLevelDesign.questions.paymentGateway;

import com.LowLevelDesign.questions.paymentGateway.gateway.PaymentGateway;
import com.LowLevelDesign.questions.paymentGateway.gatewayFactory.GatewayFactory;
import com.LowLevelDesign.questions.paymentGateway.gatewayFactory.GatewayType;

public class PaymentController {
    private static final PaymentController instance = new PaymentController();

    private PaymentController() {}

    public static PaymentController getInstance() {
        return instance;
    }

    public boolean handlePayment(GatewayType type, PaymentRequest req) {
        PaymentGateway paymentGateway = GatewayFactory.getInstance().getGateway(type);
        PaymentService.getInstance().setPaymentGateway(paymentGateway);
        return PaymentService.getInstance().processPayment(req);
    }
}
