package com.example.oppsconcept.multithreading.Locks;

public class Main {

    public static void main(String[] args) {


        // Runnable Interface Example

        BankAccount sbi = new BankAccount();

        // Anonymous class of Runnable Interface
        /* Anonymous class when we want to implement Interface without creating its separate
        implementation class */

        Runnable task = new Runnable() {
            @Override
            public void run() {
                sbi.withdraw(50);
            }
        };
        Thread t1 = new Thread(task,"Thread 1");
        Thread t2 = new Thread(task, "Thread 2");
        t1.start();
        t2.start();
    }
}
