package com.LowLevelDesign.questions.observerPattern.youtubeSubscriber;

import com.LowLevelDesign.questions.observerPattern.youtubeSubscriber.observer.NormalSubscriber;
import com.LowLevelDesign.questions.observerPattern.youtubeSubscriber.observer.Subscriber;
import com.LowLevelDesign.questions.observerPattern.youtubeSubscriber.observerable.Channel;
import com.LowLevelDesign.questions.observerPattern.youtubeSubscriber.observerable.VlogChannel;

public class Main {
    public static void main(String[] args) {
        // Create a channel and subscribers
        Channel channel = new VlogChannel("CoderArmy");

        Subscriber subs1 = new NormalSubscriber("Varun", channel);
        Subscriber subs2 = new NormalSubscriber("Tarun", channel);

        // Varun and Tarun subscribe to CoderArmy
        channel.subscribe(subs1);
        channel.subscribe(subs2);

        // Upload a video: both Varun and Tarun are notified
        channel.uploadVideo("Observer Pattern Tutorial");

        // Varun unsubscribes; Tarun remains subscribed
        channel.unsubscribe(subs1);

        // Upload another video: only Tarun is notified
        channel.uploadVideo("Decorator Pattern Tutorial");
    }
}
