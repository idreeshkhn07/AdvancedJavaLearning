package com.example.oppsconcept.multithreading.ThreadMethods2;

public class SetPriority extends Thread {

    public SetPriority(String name){
        super(name);
    }

    @Override
    public void run() {
        for (int i = 0; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName() + " - Priority " + Thread.currentThread().getPriority() + "  count : = " + i );
            try{
                Thread.sleep(100);
            } catch (Exception e){

            }
        }
    }

    public static void main(String[] args) {

        SetPriority l = new SetPriority("Low Priority");
        SetPriority m = new SetPriority("Medium Priority");
        SetPriority h = new SetPriority("High Priority");
        l.setPriority(Thread.MIN_PRIORITY);
        l.setPriority(Thread.NORM_PRIORITY);
        l.setPriority(Thread.MAX_PRIORITY);
        l.start();
        m.start();
        h.start();
    }
}
