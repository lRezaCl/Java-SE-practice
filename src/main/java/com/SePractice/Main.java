package com.SePractice;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) throws InterruptedException {
//        thread pool
        ExecutorService executor = Executors.newFixedThreadPool(5);
//        executor.execute(new thread1());
//        executor.execute(new thread1());
//
        for (int i = 0; i < 1; i++) {
            executor.execute(new thread1());
            executor.execute(new thread2());
            executor.execute(new thread2());

        }
    }
}