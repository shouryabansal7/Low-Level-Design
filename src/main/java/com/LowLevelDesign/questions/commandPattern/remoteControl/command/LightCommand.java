package com.LowLevelDesign.questions.commandPattern.remoteControl.command;

import com.LowLevelDesign.questions.commandPattern.remoteControl.Light;

public class LightCommand implements Command{

    private Light light;

    public LightCommand(Light l){
        this.light = l;
    }

    @Override
    public void execute() {
        light.on();
    }

    @Override
    public void undo() {
        light.off();
    }
}
