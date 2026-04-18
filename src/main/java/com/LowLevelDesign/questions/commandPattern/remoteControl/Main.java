package com.LowLevelDesign.questions.commandPattern.remoteControl;

import com.LowLevelDesign.questions.commandPattern.remoteControl.command.FanCommand;
import com.LowLevelDesign.questions.commandPattern.remoteControl.command.LightCommand;

public class Main {
    public static void main(String[] args) {

        Light livingRoomLight = new Light();
        Fan dinningRoomFan = new Fan();

        RemoteController remote = new RemoteController();

        remote.setCommand(0, new LightCommand(livingRoomLight));
        remote.setCommand(1, new FanCommand(dinningRoomFan));


        remote.pressButton(0);
        remote.pressButton(1);

        remote.pressButton(1);

        remote.pressButton(0);

    }
}
