package com.SePractice;

import java.awt.*;
import java.util.Objects;

public class ReferenceCircle {
    int radius;


    public ReferenceCircle(int radius) {
    }
    public ReferenceCircle(ReferenceCircle referenceCircle) {
        this.radius = referenceCircle.radius;
    }
}
