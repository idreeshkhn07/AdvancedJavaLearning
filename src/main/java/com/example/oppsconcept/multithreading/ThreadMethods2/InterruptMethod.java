package com.example.oppsconcept.multithreading.ThreadMethods2;

// Interrupt Method

public class InterruptMethod extends Thread{
    @Override
    public void run() {

        try {
            Thread.sleep(1000);
            System.out.println("Thread is running ....");
        } catch (InterruptedException e) {
            System.out.println("Thread Interrupted: " + e);
        }
    }

    public static void main(String[] args) {

        InterruptMethod t1 = new InterruptMethod();
        t1.start();

        //Interrup Stop at that moment of time
        t1.interrupt();

    }
}
