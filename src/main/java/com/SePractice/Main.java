package com.SePractice;

import java.awt.*;
public class Main {
    public static void main(String[] args) {
        ReferenceCircle C1 = new ReferenceCircle(10);
        ReferenceCircle C2 = new ReferenceCircle(C1);
        if (C1==C2) {
            System.out.println("C1 ==  C2");
        }
        else  {
            System.out.println("C1 ="+C1+" C2 ="+C2);
        }
    }
}