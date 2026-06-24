package com.SePractice;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
//      Generics
        Generics<Integer> number = new Generics<Integer>(10,5);
        System.out.println((number.getLastName()+number.getFirstName()));

        Generics<String> string = new Generics<String>("Reza","Shahrajabian");
        System.out.println((string.getFirstName().concat(string.getLastName())));
    }
}