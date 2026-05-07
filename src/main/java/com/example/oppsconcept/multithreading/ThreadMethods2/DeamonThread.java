package com.example.oppsconcept.multithreading.ThreadMethods2;

public class DeamonThread extends Thread {

    @Override
    public void run() {
        System.out.println("Hello World");
    }

    public static void main(String[] args) {
        DeamonThread mythread = new DeamonThread();
        mythread.setDaemon(true);

        DeamonThread t1 = new DeamonThread();
        t1.start();

        System.out.println("Main Done");
    }
}
