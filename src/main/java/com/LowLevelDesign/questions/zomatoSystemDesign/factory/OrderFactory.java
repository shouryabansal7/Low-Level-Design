package com.LowLevelDesign.questions.zomatoSystemDesign.factory;

import com.LowLevelDesign.questions.zomatoSystemDesign.models.*;
import com.LowLevelDesign.questions.zomatoSystemDesign.paymentStrategy.PaymentStrategy;

import java.util.List;

public interface OrderFactory {
    Order createOrder(User user, Cart cart, Restaurant restaurant, List<MenuItem> menuItems,
                      PaymentStrategy paymentStrategy, double totalCost, String orderType);
}
