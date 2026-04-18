package com.LowLevelDesign.questions.snakeAndLadder.notification;

public class NotificationLogger implements Observer {
    public void update(String msg) {
        System.out.println("[NOTIFICATION] " + msg);
    }
}
