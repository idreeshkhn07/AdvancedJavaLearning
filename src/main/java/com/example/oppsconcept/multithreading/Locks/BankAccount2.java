package com.example.oppsconcept.multithreading.Locks;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BankAccount2 {

    private int balance = 100;

    private final Lock lock = new ReentrantLock();

    public void withdraw (int amount){
        System.out.println(Thread.currentThread().getName() + " Withdrawing ");
        if(lock.tryLock());
    }
}
