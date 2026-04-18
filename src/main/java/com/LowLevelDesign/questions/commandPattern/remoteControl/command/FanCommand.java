package com.LowLevelDesign.questions.commandPattern.remoteControl.command;

import com.LowLevelDesign.questions.commandPattern.remoteControl.Fan;
import com.LowLevelDesign.questions.commandPattern.remoteControl.Light;

public class FanCommand implements Command{

    private Fan fan;

    public FanCommand(Fan fan){
        this.fan = fan;
    }

    @Override
    public void execute() {
        fan.on();
    }

    @Override
    public void undo() {
        fan.off();
    }
}
