package com.SePractice;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
//   UpCasting
        Animal animal = new Dog();
        animal.move();
        Animal animal2 = new Bird("pretty");

        Animal animal3 = (Animal) animal2;
//   DownCasting
        Dog dog = (Dog) animal;
        dog.move();

        if (animal3 instanceof Bird) {
            Bird bird = (Bird) animal2;
            bird.move();
            System.out.println(bird.getName());
        }
    }
}