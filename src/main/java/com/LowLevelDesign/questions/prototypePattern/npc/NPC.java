package com.LowLevelDesign.questions.prototypePattern.npc;

public class NPC implements Cloneable {
    public String name;
    public int health;
    public int attack;
    public int defense;

    public NPC(String name, int health, int attack, int defense) {
        // call database
        // complex calc
        this.name = name;
        this.health = health;
        this.attack = attack;
        this.defense = defense;
        System.out.println("Setting up template NPC '" + name + "'");
    }

    // copy‐ctor used by clone()
    public NPC(NPC other) {
        name = other.name;
        health = other.health;
        attack = other.attack;
        defense = other.defense;
        System.out.println("Cloning NPC '" + name + "'");
    }

    // the clone method required by Prototype
    public Cloneable clone() {
        return new NPC(this);
    }

    public void describe() {
        System.out.println("NPC " + name + " [HP=" + health + " ATK=" + attack
                + " DEF=" + defense + "]");
    }

    // setters to tweak the clone…
    public void setName(String n) {
        name = n;
    }
    public void setHealth(int h) {
        health = h;
    }
    public void setAttack(int a) {
        attack = a;
    }
    public void setDefense(int d){
        defense = d;
    }
}
