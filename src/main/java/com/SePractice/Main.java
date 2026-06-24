package com.SePractice;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        ReferenceCircle referenceCircle = new ReferenceCircle(10,50);
        Inheritance inhertance = new Inheritance(Color.RED,referenceCircle.getRadius(),referenceCircle.getPluse());

        System.out.println(inhertance.getRadius());
        System.out.println(inhertance.getColor());
        System.out.println(inhertance.getPluse());
    }
}