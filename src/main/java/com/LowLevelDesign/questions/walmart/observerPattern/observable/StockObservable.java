package com.LowLevelDesign.questions.walmart.observerPattern.observable;

import com.LowLevelDesign.questions.walmart.observerPattern.observers.NotificationAlertObserver;

public interface StockObservable {

    public void add(NotificationAlertObserver observer);
    public void remove(NotificationAlertObserver observer);
    public  void notifySubscribers();
    public void setStockCount(int newStockAdded);
    public int getStockCount();
}
