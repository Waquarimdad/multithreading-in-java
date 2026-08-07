package com.wimdad.multithreading;


import jakarta.annotation.security.RunAs;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadConceptUnderstand {
    public static void main(String[] args) {

        System.out.println(Thread.currentThread().getName());

        Thread thread = new Thread(() ->
                System.out.println("inside new thread: " + Thread.currentThread().getName()));

        thread.start();

        ExecutorService service = Executors.newFixedThreadPool(4);

        service.submit(() -> {
            for (int i = 0; i < 5; i++) {
                Thread t1 = new Thread(() -> {
                    System.out.println("inside executor service: " + Thread.currentThread().getName());
                });
                t1.start();
            }
        });
        Runnable runnable = () -> {
            System.out.println("inside runnable: " + Thread.currentThread().getName());
        };
        runnable.run();

        service.shutdown();
    }
}
