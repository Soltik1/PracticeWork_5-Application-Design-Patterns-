package com.pak3.module05.prototype;

public class Weapon implements Cloneable {

    private String name;
    private int damage;

    public Weapon(String name, int damage) {
        this.name = name;
        this.damage = damage;
    }

    @Override
    protected Weapon clone() throws CloneNotSupportedException {
        return (Weapon) super.clone();
    }

    @Override
    public String toString() {
        return name + " (Damage: " + damage + ")";
    }
}