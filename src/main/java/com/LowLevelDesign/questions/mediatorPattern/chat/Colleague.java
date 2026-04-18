package com.LowLevelDesign.questions.mediatorPattern.chat;

abstract class Colleague {
    protected IMediator mediator;

    public Colleague(IMediator m) {
        mediator = m;
        mediator.registerColleague(this);
    }

    public abstract String getName();
    public abstract void send(String msg);
    public abstract void sendPrivate(String to, String msg);
    public abstract void receive(String from, String msg);
}
