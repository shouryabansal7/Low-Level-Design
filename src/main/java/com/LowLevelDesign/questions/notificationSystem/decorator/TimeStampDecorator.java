package com.LowLevelDesign.questions.notificationSystem.decorator;

import com.LowLevelDesign.questions.notificationSystem.Notification;

public class TimeStampDecorator extends NotificationDecorator{

    public TimeStampDecorator(Notification notification){
        super(notification);
    }

    @Override
    public String getContent() {
        return "[2025-04-13 14:22:00] " + notification.getContent();
    }
}
