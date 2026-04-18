package com.LowLevelDesign.questions.mediatorPattern.chat;

interface IMediator {
    void registerColleague(Colleague c);
    void send(String from, String msg);
    void sendPrivate(String from, String to, String msg);
}
