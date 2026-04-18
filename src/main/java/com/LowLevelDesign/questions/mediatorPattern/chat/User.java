package com.LowLevelDesign.questions.mediatorPattern.chat;

class User extends Colleague {
    private String name;

    public User(String n, IMediator m) {
        super(m);
        name = n;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void send(String msg) {
        mediator.send(name, msg);
    }

    @Override
    public void sendPrivate(String to, String msg) {
        mediator.sendPrivate(name, to, msg);
    }

    @Override
    public void receive(String from, String msg) {
        System.out.println("    " + name + " got from " + from + ": " + msg);
    }
}
