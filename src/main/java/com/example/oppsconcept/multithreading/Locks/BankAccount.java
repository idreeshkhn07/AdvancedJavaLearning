package com.example.oppsconcept.multithreading.Locks;

public class BankAccount {

    private int balance = 100;

    public void withdraw (int amount){
        System.out.println(Thread.currentThread().getName() + " Attempting to withdraw " + amount);
        if( balance >= amount){
            System.out.println(Thread.currentThread().getName() + " Processing to withdraw ");
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            balance -= amount;
            System.out.println(Thread.currentThread().getName() + "Completed withdraw. Remaining Balance : " + balance);
        }else {
            System.out.println(Thread.currentThread().getName() + "Insufficient Balance");
        }
    }
}
