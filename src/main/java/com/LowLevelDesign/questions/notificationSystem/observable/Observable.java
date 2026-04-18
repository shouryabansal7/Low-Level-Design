package com.LowLevelDesign.questions.notificationSystem.observable;

import com.LowLevelDesign.questions.notificationSystem.observer.Observer;

public interface Observable {
    void addObserver(Observer observer);
    void removeObserver(Observer observer);
    void notifyObservers();
}
