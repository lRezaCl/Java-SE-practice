package com.SePractice;

public class Association {
    private ReferenceCircle referenceCircle;

    public Association(ReferenceCircle referenceCircle) {
    this.referenceCircle = referenceCircle;
    }

    public int getReferenceCircle() {
        return this.referenceCircle.getRadius();
    }

}
