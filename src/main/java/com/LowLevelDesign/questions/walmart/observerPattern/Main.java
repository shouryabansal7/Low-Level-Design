package com.LowLevelDesign.questions.walmart.observerPattern;

import com.LowLevelDesign.questions.walmart.observerPattern.observable.IphoneObservableImpl;
import com.LowLevelDesign.questions.walmart.observerPattern.observable.StockObservable;
import com.LowLevelDesign.questions.walmart.observerPattern.observers.EmailAlertObserverImpl;
import com.LowLevelDesign.questions.walmart.observerPattern.observers.MobileAlertObserverImpl;
import com.LowLevelDesign.questions.walmart.observerPattern.observers.NotificationAlertObserver;

public class Main {
    public static void main(String[] args) {

        StockObservable iphoneStockObservable=new IphoneObservableImpl();

        NotificationAlertObserver observer1=new EmailAlertObserverImpl("abc@gmail.com", iphoneStockObservable);
        NotificationAlertObserver observer2=new EmailAlertObserverImpl("xyz@gmail.com", iphoneStockObservable);
        NotificationAlertObserver observer3=new MobileAlertObserverImpl("abc_username", iphoneStockObservable);

        iphoneStockObservable.add(observer1);
        iphoneStockObservable.add(observer2);
        iphoneStockObservable.add(observer3);

        iphoneStockObservable.setStockCount(10);

    }
}
