package com.LowLevelDesign.questions.tinderSystemDesign.notification;

public class UserNotificationObserver implements Observer{
    String userId;

    public UserNotificationObserver(String id) {
        userId = id;
    }
    public void update(String message) {
        System.out.println("Notification for user " + userId + ": " + message);
    }
}
