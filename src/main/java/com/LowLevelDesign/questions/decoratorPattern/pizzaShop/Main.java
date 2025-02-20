package com.LowLevelDesign.questions.decoratorPattern.pizzaShop;

import com.LowLevelDesign.questions.decoratorPattern.pizzaShop.pizza.BasePizza;
import com.LowLevelDesign.questions.decoratorPattern.pizzaShop.pizza.MargharitaPizza;
import com.LowLevelDesign.questions.decoratorPattern.pizzaShop.toppings.Onion;
import com.LowLevelDesign.questions.walmart.observerPattern.observable.IphoneObservableImpl;
import com.LowLevelDesign.questions.walmart.observerPattern.observable.StockObservable;
import com.LowLevelDesign.questions.walmart.observerPattern.observers.EmailAlertObserverImpl;
import com.LowLevelDesign.questions.walmart.observerPattern.observers.MobileAlertObserverImpl;
import com.LowLevelDesign.questions.walmart.observerPattern.observers.NotificationAlertObserver;

public class Main {
    public static void main(String[] args) {

        BasePizza order = new Onion(new MargharitaPizza());
        String desc= order.getDescription();
        int cost = order.cost();

        System.out.println(desc + " price is - " + cost);

    }
}
