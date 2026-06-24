package com.SePractice;

public class Main {
    public static void main(String[] args) {
        ReferenceCircle referenceCircle = new ReferenceCircle(10);
        referenceCircle.setRadius(100);

        Composition composition = new Composition(referenceCircle);
        System.out.println(composition.getReferenceCircle().getRadius());
    }
}