package com.LowLevelDesign.questions.notificationSystem;

import com.LowLevelDesign.questions.notificationSystem.decorator.SignatureDecorator;
import com.LowLevelDesign.questions.notificationSystem.decorator.TimeStampDecorator;
import com.LowLevelDesign.questions.notificationSystem.notificationStrategy.EmailStrategy;
import com.LowLevelDesign.questions.notificationSystem.notificationStrategy.PopUpStrategy;
import com.LowLevelDesign.questions.notificationSystem.notificationStrategy.SMSStrategy;
import com.LowLevelDesign.questions.notificationSystem.observer.Logger;
import com.LowLevelDesign.questions.notificationSystem.observer.NotificationEngine;

public class Main {
    public static void main(String[] args) {

        // Create NotificationService.
        NotificationService notificationService = NotificationService.getInstance();

        Logger logger = new Logger();
        NotificationEngine notificationEngine = new NotificationEngine();

        notificationEngine.addNotificationStrategy(new EmailStrategy("random.person@gmail.com"));
        notificationEngine.addNotificationStrategy(new SMSStrategy("+91 9876543210"));
        notificationEngine.addNotificationStrategy(new PopUpStrategy());

        Notification notification = new SimpleNotification("Your order has been shipped!");
        notification = new TimeStampDecorator(notification);
        notification = new SignatureDecorator(notification, "Customer Care");

        notificationService.sendNotification(notification);
    }
}
