package com.example.oppsconcept.Collections;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Vector;

public class VectorMain {
    public static void main(String[] args) {
        Vector<Integer> vector = new Vector<>(7);
        vector.add(1);
        vector.add(2);
        vector.add(3);
        vector.add(4);
        vector.add(5);
        vector.add(6);
        System.out.println(vector.capacity());

        LinkedList linkedList = new LinkedList();
        linkedList.add(1);
        linkedList.add(2);
        linkedList.add(3);

        Vector<Integer> vector2 = new Vector<>(linkedList);


        // Synchronized Thread in ArrayList but not thread safe, diff output when run
        // Thread safety issue, race condition

        ArrayList<Integer> list = new ArrayList<>();
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                list.add(i);
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                list.add(i);
            }
        });

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Size of list: "  + list.size());



        // Synchronized Thread in Vector
        // will give 2000 output

        Vector<Integer> list1 = new Vector<>();
        Thread t3 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                list1.add(i);
            }
        });

        Thread t4 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                list1.add(i);
            }
        });

        t3.start();
        t4.start();

        try {
            t3.join();
            t4.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Size of list: "  + list1.size());

    }
}
