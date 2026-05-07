package com.example.oppsconcept.multithreading.ThreadMethods2;

public class YieldMethod extends Thread {

    //Both Thread will get chance
    @Override
    public void run() {
        for (int i = 0; i < 5; i ++) {
            System.out.println(Thread.currentThread().getName() + " Is Running ");
            Thread.yield();
        }
    }

    public static void main(String[] args) {

        YieldMethod t1 = new YieldMethod();
        YieldMethod t2 = new YieldMethod();

        t1.start();
        t2.start();
    }
}
