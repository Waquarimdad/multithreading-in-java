package com.wimdad.multithreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RunnableExample {
    public static void main(String[] args) {
       Thread thread = new Thread(() -> {
           System.out.println("inside runnable : " + Thread.currentThread().getName());
       });
       thread.start();
    }
}
