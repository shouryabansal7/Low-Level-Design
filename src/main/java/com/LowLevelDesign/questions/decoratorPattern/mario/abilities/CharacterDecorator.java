package com.LowLevelDesign.questions.decoratorPattern.mario.abilities;

import com.LowLevelDesign.questions.decoratorPattern.mario.Character;

public abstract class CharacterDecorator implements Character{

    Character character;

    public CharacterDecorator(Character c) {
        this.character = c;
    }
}
