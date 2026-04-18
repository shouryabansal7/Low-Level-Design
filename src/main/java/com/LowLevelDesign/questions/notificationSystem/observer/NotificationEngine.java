package com.LowLevelDesign.questions.notificationSystem.observer;

import com.LowLevelDesign.questions.notificationSystem.NotificationService;
import com.LowLevelDesign.questions.notificationSystem.notificationStrategy.NotificationStrategy;
import com.LowLevelDesign.questions.notificationSystem.observable.NotificationObservable;

import java.util.ArrayList;
import java.util.List;

public class NotificationEngine implements Observer{

    private NotificationObservable notificationObservable;
    private List<NotificationStrategy> notificationStrategies = new ArrayList<>();

    public NotificationEngine() {
        this.notificationObservable = NotificationService.getInstance().getObservable();
        notificationObservable.addObserver(this);
    }

    public NotificationEngine(NotificationObservable observable) {
        this.notificationObservable = observable;
    }

    public void addNotificationStrategy(NotificationStrategy ns) {
        this.notificationStrategies.add(ns);
    }

    @Override
    public void update() {
        String notificationContent = notificationObservable.getNotificationContent();
        for (NotificationStrategy strategy : notificationStrategies) {
            strategy.sendNotification(notificationContent);
        }
    }
}
