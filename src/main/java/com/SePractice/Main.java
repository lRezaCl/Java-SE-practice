package com.SePractice;

public class Main {
    public static void main(String[] args) {
        ReferenceCircle referenceCircle = new ReferenceCircle(10);
        referenceCircle.setRadius(100);

        Aggregation aggregation = new Aggregation(referenceCircle);
        System.out.println(aggregation.getReferenceCircle().getRadius());
    }
}