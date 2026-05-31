package com.example.oppsconcept.Collections;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class CopyOnWriteArrayListMain {

    public static void main(String[] args) {
        CopyOnWriteArrayList<Integer> list = new CopyOnWriteArrayList<>();

        //  Copy on write means that whenever a write operation
        // like adding or removing an element
        // instead of directly modifying the existing list
        // a new copy of the list is created, and the modification is applied to that copy
        // This ensures that other threads reading the list while it's being modified and unaffected

        // Read Operation: Fast and direct, since they happen on a stable list without interference from modifications.
        // Write Operations: a new copy of the list is created for every modification.
        //                  The reference to the list is then updated so that subsequent reads use this new list.

        // notepad --> notepad-copy

        // read more because write less

        List<String> shoppingList = new CopyOnWriteArrayList<>();
        shoppingList.add("Milk");
        shoppingList.add("Bread");
        shoppingList.add("Potato");

        System.out.println("Initial list: " + shoppingList);

        for (String item : shoppingList) {
            System.out.println(item);
            // Try to modify the list while reading

            if (item.equals("Milk")) {
                shoppingList.add("Butter");
                System.out.println("Added butter while reading.");
            }

            // Modifying the list if bread while reading
            if (item.equals("Bread")) {
                shoppingList.add("Cheeze");
                System.out.println("Added cheeze while reading.");
            }
        }

        System.out.println("Updated Shopping list: " + shoppingList);
    }
}
