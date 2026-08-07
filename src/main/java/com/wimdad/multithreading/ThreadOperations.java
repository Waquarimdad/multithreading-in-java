package com.wimdad.multithreading;

public class ThreadOperations {
    public static void main(String[] args) {
        Thread threadOne = new Thread(() -> {
            System.out.println("ThreadOne :" + Thread.currentThread().getName());
        });

        Thread threadTwo = new Thread(() -> {
            System.out.println("ThreadTwo :" + Thread.currentThread().getName());
        });

        threadTwo.setPriority(2);

        threadOne.start();
        threadTwo.start();
    }
}
