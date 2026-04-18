package com.LowLevelDesign.questions.tinderSystemDesign.chatRoom;

import lombok.Getter;
import lombok.Setter;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Message {

    String senderId;
    String content;
    long time;

    public String getSenderId() {
        return senderId;
    }

    public String getContent() {
        return content;
    }

    public long getTimestamp() {
        return time;
    }

    public Message(String sender, String msg) {
        senderId = sender;
        content = msg;
        time = System.currentTimeMillis();
    }

    public String getFormattedTime() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return sdf.format(new Date(time));
    }
}
