package com.example.oppsconcept.Collections;

import java.util.Arrays;
import java.util.LinkedList;

public class LinkedListMain{
    public static void main(String[] args) {
        LinkedList<Integer> linkedList = new LinkedList();
        linkedList.add(1);
        linkedList.add(2);
        linkedList.add(3);
        linkedList.get(2); // O(n)
        linkedList.addFirst(0); // O(1)
        linkedList.getFirst(); // O(1)
        linkedList.removeFirst();
        linkedList.removeLast();
        System.out.println(linkedList);

        linkedList.removeIf(x ->  x  % 2 == 0);
        System.out.println(linkedList);


        LinkedList<String> linkedList1 = new LinkedList<>(Arrays.asList("Cat", "Dog", "Elephant"));
        LinkedList<String> animalsToRemove =  new LinkedList<>(Arrays.asList("Dog", "Lion"));
        System.out.println(linkedList1);
        System.out.println(animalsToRemove);

    }

}