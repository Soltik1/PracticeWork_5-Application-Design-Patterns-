package com.pak3.module05.prototype;

import java.util.ArrayList;
import java.util.List;

public class GameCharacter implements Cloneable {

    private int health;
    private int strength;
    private int agility;
    private int intelligence;

    private Weapon weapon;
    private Armor armor;
    private List<Skill> skills = new ArrayList<>();

    public GameCharacter(int health, int strength, int agility, int intelligence,
                         Weapon weapon, Armor armor) {
        this.health = health;
        this.strength = strength;
        this.agility = agility;
        this.intelligence = intelligence;
        this.weapon = weapon;
        this.armor = armor;
    }

    public void addSkill(Skill skill) {
        skills.add(skill);
    }

    @Override
    protected GameCharacter clone() throws CloneNotSupportedException {

        GameCharacter cloned = (GameCharacter) super.clone();

        cloned.weapon = weapon.clone();
        cloned.armor = armor.clone();

        cloned.skills = new ArrayList<>();
        for (Skill skill : skills) {
            cloned.skills.add(skill.clone());
        }

        return cloned;
    }

    @Override
    public String toString() {
        return "HP: " + health + ", Weapon: " + weapon +
                ", Armor: " + armor + ", Skills: " + skills;
    }
}