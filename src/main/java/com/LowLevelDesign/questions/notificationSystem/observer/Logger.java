package com.LowLevelDesign.questions.notificationSystem.observer;

import com.LowLevelDesign.questions.notificationSystem.NotificationService;
import com.LowLevelDesign.questions.notificationSystem.observable.NotificationObservable;

public class Logger implements Observer{

    private NotificationObservable notificationObservable;

    public Logger() {
        this.notificationObservable = NotificationService.getInstance().getObservable();
        notificationObservable.addObserver(this);
    }

    public Logger(NotificationObservable notificationObservable){
        this.notificationObservable = notificationObservable;
        notificationObservable.addObserver(this);
    }

    @Override
    public void update() {
        System.out.println("Logging New Notification : \n" + notificationObservable.getNotificationContent());
    }
}
