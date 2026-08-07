package com.wimdad.multithreading;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SynchronizedBlock {
    static int count = 0;

    void increment() {
        synchronized (this) {
            count++;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        SynchronizedBlock block = new SynchronizedBlock();
        Thread t1 = new Thread(block::increment);
        Thread t2 = new Thread(block::increment);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Count is " + count);
    }
}
