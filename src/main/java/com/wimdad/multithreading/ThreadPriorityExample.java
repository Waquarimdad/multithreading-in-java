package com.wimdad.multithreading;

public class ThreadPriorityExample {
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            System.out.println(Thread.currentThread().getName()
                    + " Priority: "
                    + Thread.currentThread().getPriority());
        }, "Thread-1");

        Thread t2 = new Thread(() -> {
            System.out.println(Thread.currentThread().getName()
                    + " Priority: "
                    + Thread.currentThread().getPriority());
        }, "Thread-2");

        t1.setPriority(Thread.MIN_PRIORITY);
        t2.setPriority(Thread.MAX_PRIORITY);

        t1.start();
        t2.start();
    }
}
