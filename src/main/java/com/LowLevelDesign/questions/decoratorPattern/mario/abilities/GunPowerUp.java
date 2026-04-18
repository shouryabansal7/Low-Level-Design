package com.LowLevelDesign.questions.decoratorPattern.mario.abilities;

import com.LowLevelDesign.questions.decoratorPattern.mario.Character;

public class GunPowerUp extends CharacterDecorator {
    public GunPowerUp(Character c) {
        super(c);
    }

    public String getAbilities() {
        return character.getAbilities() + " with Gun";
    }
}

