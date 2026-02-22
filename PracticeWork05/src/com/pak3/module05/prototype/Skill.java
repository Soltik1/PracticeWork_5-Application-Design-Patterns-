package com.pak3.module05.prototype;

public class Skill implements Cloneable {

    private String name;

    public Skill(String name) {
        this.name = name;
    }

    @Override
    protected Skill clone() throws CloneNotSupportedException {
        return (Skill) super.clone();
    }

    @Override
    public String toString() {
        return name;
    }
}