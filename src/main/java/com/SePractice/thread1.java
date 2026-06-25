package com.SePractice;

public class thread1 extends Thread {
    public void run() {
        System.out.println("Thread1 run");
        for (int i = 0; i < 5; i++) {
            System.out.println(i);
        }
    }
}
