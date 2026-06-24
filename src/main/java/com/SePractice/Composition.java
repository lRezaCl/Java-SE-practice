package com.SePractice;

public class Composition {
    private ReferenceCircle referenceCircle;

    public Composition(ReferenceCircle referenceCircle) {
    this.referenceCircle = referenceCircle;
    }

    public ReferenceCircle getReferenceCircle() {
        return referenceCircle;
    }

}
