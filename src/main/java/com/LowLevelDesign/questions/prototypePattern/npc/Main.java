package com.LowLevelDesign.questions.prototypePattern.npc;

public class Main {
    public static void main(String[] args) {
        // 1) build one "heavy" template
        Cloneable alien = new NPC("Alien", 30, 5, 2);

        // 2) quickly clone + tweak as many variants as you like:
        NPC alienCopied1 = (NPC)alien.clone();
        alienCopied1.describe();

        NPC alienCopied2 = (NPC)alien.clone();
        alienCopied2.setName("Powerful Alien");
        alienCopied2.setHealth(50);
        alienCopied2.describe();
    }
}