package com.SePractice;

public class Bird extends Animal {
    public Bird(String name) {
        super(name);
    }
    @Override
    public void move() {
        System.out.println("Bird flying");
    }

}
