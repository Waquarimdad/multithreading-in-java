package com.wimdad.multithreading;

public class MyThread {
    public static void main(String[] args) {
        Runnable runnable = () -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("inside threadOne iteration  " + i + " : " + Thread.currentThread().getName());
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        };

        Thread threadTwo = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("inside threadTwo iteration " + i + " : " + Thread.currentThread().getName());
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        Thread threadOne = new Thread(runnable);
        threadOne.start();
        threadTwo.start();
    }
}
