package com.LowLevelDesign.questions.notificationSystem;

public class SimpleNotification implements Notification{
    private String text;

    public SimpleNotification(String text){
        this.text = text;
    }

    public String getContent(){
        return text;
    }
}
