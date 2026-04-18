package com.LowLevelDesign.questions.observerPattern.walmart.observable;

import com.LowLevelDesign.questions.observerPattern.walmart.observers.NotificationAlertObserver;

public interface StockObservable {

    public void add(NotificationAlertObserver observer);
    public void remove(NotificationAlertObserver observer);
    public  void notifySubscribers();
    public void setStockCount(int newStockAdded);
    public int getStockCount();
}
