package com.SePractice;
import java.awt.*;

public class Inheritance extends ReferenceCircle{
    private Color color;

    public Inheritance(Color color, int radius,int plus) {
        super(radius,plus);
        this.color = color;
    }

    public Color getColor() {
        return color;
    }

    @Override
    public int getRadius() {
        int gRedius = super.getRadius();
        return (gRedius+10);
    }
}
