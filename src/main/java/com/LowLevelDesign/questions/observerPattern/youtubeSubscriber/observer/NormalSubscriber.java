package com.LowLevelDesign.questions.observerPattern.youtubeSubscriber.observer;

import com.LowLevelDesign.questions.observerPattern.youtubeSubscriber.observerable.Channel;

public class NormalSubscriber implements Subscriber{
    public String name;
    public Channel channel;

    public NormalSubscriber(String name, Channel channel){
        this.channel = channel;
        this.name = name;
    }

    @Override
    public void update() {
        System.out.println("Hey " + name + "," + channel.getVideo());
    }
}
