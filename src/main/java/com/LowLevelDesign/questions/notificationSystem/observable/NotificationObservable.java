package com.LowLevelDesign.questions.notificationSystem.observable;

import com.LowLevelDesign.questions.notificationSystem.Notification;
import com.LowLevelDesign.questions.notificationSystem.observer.Observer;

import java.util.ArrayList;
import java.util.List;

// Concrete Observable
public class NotificationObservable implements Observable {
    private List<Observer> observers = new ArrayList<>();
    private Notification currentNotification = null;

    public void addObserver(Observer obs) {
        observers.add(obs);
    }

    public void removeObserver(Observer obs) {
        observers.remove(obs);
    }

    public void notifyObservers() {
        for (Observer obs : observers) {
            obs.update();
        }
    }

    public void setNotification(Notification notification) {
        this.currentNotification = notification;
        notifyObservers();
    }

    public Notification getNotification() {
        return currentNotification;
    }

    public String getNotificationContent() {
        return currentNotification.getContent();
    }
}
