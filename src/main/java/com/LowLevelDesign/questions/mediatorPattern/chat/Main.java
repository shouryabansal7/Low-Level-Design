package com.LowLevelDesign.questions.mediatorPattern.chat;

public class Main {
    public static void main(String[] args) {
        ChatMediator chatRoom = new ChatMediator();

        User user1 = new User("Rohan", chatRoom);
        User user2 = new User("Neha", chatRoom);
        User user3 = new User("Mohan", chatRoom);

        // Rohan mutes Mohan
        chatRoom.mute("Rohan", "Mohan");

        // broadcast from Rohan
        user1.send("Hello Everyone!");

        // private from Mohan to Neha
        user3.sendPrivate("Neha", "Hey Neha!");
    }
}