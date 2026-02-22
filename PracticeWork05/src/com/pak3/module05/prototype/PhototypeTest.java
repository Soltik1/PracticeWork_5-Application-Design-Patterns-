package com.pak3.module05.prototype;

public class PhototypeTest {

    public static void main(String[] args) throws CloneNotSupportedException {

        Weapon sword = new Weapon("Sword", 50);
        Armor armor = new Armor("Steel Armor", 30);

        GameCharacter warrior = new GameCharacter(100, 20, 10, 5, sword, armor);
        warrior.addSkill(new Skill("Slash"));

        GameCharacter clone = warrior.clone();
        clone.addSkill(new Skill("Power Strike"));

        System.out.println("Original: " + warrior);
        System.out.println("Clone: " + clone);
    }
}