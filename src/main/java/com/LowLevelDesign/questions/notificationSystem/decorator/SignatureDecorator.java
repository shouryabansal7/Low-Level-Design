package com.LowLevelDesign.questions.notificationSystem.decorator;

import com.LowLevelDesign.questions.notificationSystem.Notification;

public class SignatureDecorator extends NotificationDecorator{

    private String sign;

    public SignatureDecorator(Notification notification, String sign){
        super(notification);
        this.sign = sign;
    }

    @Override
    public String getContent() {
        return notification.getContent() + "\n-- " + sign + "\n\n";
    }
}
