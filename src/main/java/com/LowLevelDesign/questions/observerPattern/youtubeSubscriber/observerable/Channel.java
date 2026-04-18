package com.LowLevelDesign.questions.observerPattern.youtubeSubscriber.observerable;

import com.LowLevelDesign.questions.observerPattern.youtubeSubscriber.observer.Subscriber;

public interface Channel {
    public void subscribe(Subscriber subscriber);
    public void unsubscribe(Subscriber subscriber);
    public void notifySubscribers();
    public String getVideo();
    public void uploadVideo(String video);
}
