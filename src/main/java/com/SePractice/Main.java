package com.SePractice;

import java.awt.*;
public class Main {
    public static void main(String[] args) {
        ReferenceCircle C1 = new ReferenceCircle(100);
        ReferenceCircle C2 = new ReferenceCircle(C1);

        if (C1.equals(C2)) {
            System.out.println("C1 ==  C2");
            System.out.println(C1.radius);
            System.out.println(C2.radius);
        }
        else  {
            System.out.println("C1 ="+C1+" C2 ="+C2);
        }
    }
}