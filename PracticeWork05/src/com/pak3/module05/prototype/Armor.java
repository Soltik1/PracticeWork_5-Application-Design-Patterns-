package com.pak3.module05.prototype;

public class Armor implements Cloneable {

    private String name;
    private int defense;

    public Armor(String name, int defense) {
        this.name = name;
        this.defense = defense;
    }

    @Override
    protected Armor clone() throws CloneNotSupportedException {
        return (Armor) super.clone();
    }

    @Override
    public String toString() {
        return name + " (Defense: " + defense + ")";
    }
}