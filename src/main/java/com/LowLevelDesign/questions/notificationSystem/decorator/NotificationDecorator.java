package com.LowLevelDesign.questions.notificationSystem.decorator;

import com.LowLevelDesign.questions.notificationSystem.Notification;

public abstract class NotificationDecorator implements Notification{

    protected Notification notification;

    public NotificationDecorator(Notification notification){
        this.notification = notification;
    }
}
