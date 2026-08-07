package com.wimdad.multithreading;

public class Counter {
    int count = 0;

    void increment() {
        int temp = count;

        try {
            Thread.sleep(1);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        synchronized (this) {
            count++;
        }
    }

    public void getCount() {
        System.out.println("Count: " + count);
    }

    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();
        Thread t1 = new Thread(counter::increment);
        Thread t2 = new Thread(counter::increment);
        t1.start();
        t2.start();

        t1.join();
        t2.join();

        counter.getCount();
    }
}
