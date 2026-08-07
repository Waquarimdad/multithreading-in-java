package com.wimdad.multithreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class WorkerThread {
    public static void main(String[] args) {
        System.out.println("Starting...");

        Thread workerThread = new Thread(() -> {
            try {
                Thread.sleep(10000);
                System.out.println("comes back to life...");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        workerThread.start();

        System.out.println("Main continues...");

        for (int i = 0; i < 5; i++) {
            System.out.print(i + " ");
        }

        System.out.println();

        ExecutorService service = Executors.newFixedThreadPool(5);

        service.submit(() -> {
            for (int i = 0; i < 5; i++) {
                Thread t1 = new Thread(() -> {
                    System.out.println("inside executor service: " + Thread.currentThread().getName());
                });
                t1.start();
            }
        });

        service.shutdown();
    }
}
