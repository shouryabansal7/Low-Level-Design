package com.LowLevelDesign.questions.decoratorPattern.mario.abilities;

import com.LowLevelDesign.questions.decoratorPattern.mario.Character;

public class HeightUp extends CharacterDecorator {
    public HeightUp(Character c) {
        super(c);
    }

    public String getAbilities() {
        return character.getAbilities() + " with HeightUp";
    }
}

