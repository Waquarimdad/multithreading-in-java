package com.wimdad.multithreading;

import java.util.LinkedList;
import java.util.Queue;

public class ProducerConsumer {
    int capacity;
    Queue<Integer> queue = new LinkedList<>();

    ProducerConsumer(int capacity) {
        this.capacity = capacity;
    }

    public synchronized void producer(int value) {
        while (queue.size() == capacity) {
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        queue.add(value);
        System.out.println("Produced: " + value);
        notifyAll();
    }

    public synchronized int consumer() {
        while (queue.isEmpty()) {
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        int value = queue.poll();
        System.out.println("Consumed:" + value);
        notifyAll();

        return value;
    }

    public static void main(String[] args) {
        ProducerConsumer producerConsumer = new ProducerConsumer(5);
        Thread t1 = new Thread(() -> {
            try {
                for (int i = 0; i < 5; i++) {
                    producerConsumer.producer(i);
                    Thread.sleep(100);
                }
            } catch (Exception e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread t2 = new Thread(() -> {
            try {
                for (int i = 0; i < 10; i++) {
                    producerConsumer.consumer();
                    Thread.sleep(150);
                }
            } catch (Exception e) {
                Thread.currentThread().interrupt();
            }
        });
        t1.start();
        t2.start();
    }
}
