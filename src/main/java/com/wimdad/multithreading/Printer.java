package com.wimdad.multithreading;

public class Printer {
    static int count = 0;
    // Class level lock instead of method lock

    static synchronized  void increment() {
       count++;
    }

    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread((Printer::increment));
        Thread t2 = new Thread((Printer::increment));

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Count: " + count);
    }
}
