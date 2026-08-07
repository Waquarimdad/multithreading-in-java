package com.wimdad.multithreading;

public class MyDaemon {
    public static void main(String[] args) {
        Runnable runnable = () -> {
            System.out.println("Daemon thread is running...");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {}
        };

        Thread thread = new Thread(runnable);
        thread.setDaemon(true);
        thread.start();

        System.out.println("Main thread is ending here...");
    }
}
