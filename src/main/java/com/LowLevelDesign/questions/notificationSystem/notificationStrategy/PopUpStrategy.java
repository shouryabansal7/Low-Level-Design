package com.LowLevelDesign.questions.notificationSystem.notificationStrategy;

public class PopUpStrategy implements NotificationStrategy {
    public void sendNotification(String content) {
        // Simulate the process of sending popup notification.
        System.out.println("Sending Popup Notification: \n" + content);
    }
}
