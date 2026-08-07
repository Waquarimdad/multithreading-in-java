package com.wimdad.multithreading;

import javax.swing.plaf.basic.BasicLabelUI;

public class BankAccount {
    static int balance = 1000;

    public synchronized void withdraw(int amount) {
        balance = balance - amount;
    }

    public static void main(String[] args) throws InterruptedException {
        BankAccount bankAccount = new BankAccount();
        Thread t1 = new Thread(() -> {
            bankAccount.withdraw(500);
        });

        Thread t2 = new Thread(() -> {
            bankAccount.withdraw(700);
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final Balance: " + balance);
    }
}
