package com.SePractice;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) throws InterruptedException {
//      threa 1
        new Thread(() -> {new thread1().run();}).start();
        Thread name = new thread1();
        name.start();
        Thread name1 = new thread1();
        name1.start();
        Thread name2 = new thread1();
        name2.join();

        thread2 name2 = new thread2();
        name2.run();

    }
}