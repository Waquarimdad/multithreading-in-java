package com.wimdad.multithreading;

public class ThreadScheduler {
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            while (true) {
                System.out.println("A");
            }
        });
        Thread t2 = new Thread(() -> {
            while (true) {
                System.out.println("B");
            }
        });

        t1.start();
        t2.start();
    }
}
