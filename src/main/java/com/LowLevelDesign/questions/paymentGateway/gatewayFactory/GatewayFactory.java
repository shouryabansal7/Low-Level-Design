package com.LowLevelDesign.questions.paymentGateway.gatewayFactory;

import com.LowLevelDesign.questions.paymentGateway.gateway.PaymentGateway;
import com.LowLevelDesign.questions.paymentGateway.gateway.PaymentGatewayProxy;
import com.LowLevelDesign.questions.paymentGateway.gateway.PaytmGateway;
import com.LowLevelDesign.questions.paymentGateway.gateway.RazorpayGateway;

public class GatewayFactory {
    private static final GatewayFactory instance = new GatewayFactory();

    private GatewayFactory() {}

    public static GatewayFactory getInstance() {
        return instance;
    }

    public PaymentGateway getGateway(GatewayType type) {
        if (type == GatewayType.PAYTM) {
            PaymentGateway paymentGateway = new PaytmGateway();
            return new PaymentGatewayProxy(paymentGateway, 3);
        } else {
            PaymentGateway paymentGateway = new RazorpayGateway();
            return new PaymentGatewayProxy(paymentGateway, 1);
        }
    }
}