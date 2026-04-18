package com.LowLevelDesign.questions.observerPattern.youtubeSubscriber.observerable;

import com.LowLevelDesign.questions.observerPattern.youtubeSubscriber.observer.Subscriber;

import java.util.ArrayList;
import java.util.List;

public class VlogChannel implements Channel{
    public String name;
    private List<Subscriber> subscribers;
    private String latestVideo;

    public VlogChannel(String name){
        this.name = name;
        subscribers = new ArrayList<>();
    }

    @Override
    public void subscribe(Subscriber subscriber) {
     subscribers.add(subscriber);
    }

    @Override
    public void unsubscribe(Subscriber subscriber) {
        subscribers.remove(subscriber);
    }

    @Override
    public void notifySubscribers() {
        subscribers.forEach(Subscriber::update);
    }

    @Override
    public String getVideo() {
        return "\nCheckout our new Video : " + latestVideo + "\n";
    }

    public void uploadVideo(String title) {
        latestVideo = title;
        System.out.println("\n[" + name + " uploaded \"" + title + "\"]");
        notifySubscribers();
    }
}
