package com.SePractice;

import java.awt.*;
import java.util.Objects;

public class ReferenceCircle {
    private int radius;


    public ReferenceCircle(int radius) {
        this.radius = radius;
    }
    public ReferenceCircle(ReferenceCircle referenceCircle) {
        this.radius = referenceCircle.radius;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ReferenceCircle that = (ReferenceCircle) o;
        return radius == that.radius;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(radius);
    }
}
