package com.example.oppsconcept.Collections;

import java.util.LinkedList;
import java.util.Stack;

public class StakMain {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);
        System.out.println(stack);
        //pop/remove of stack remove
        Integer removeElement = stack.pop();
        System.out.println(removeElement);
        System.out.println(stack);

        //to view what is in top
        Integer peek = stack.peek();
        System.out.println(peek);
        System.out.println(stack);

        Boolean isEmpty = stack.isEmpty();
        System.out.println(isEmpty);

        // searching it will search  index from top
        // 1 based index
        // 5
        // 4
        // 3
        // 2
        // 1
        Integer search = stack.search(3);
        System.out.println(search);

        // Using linked list as stack

        LinkedList<Integer> linkedList = new LinkedList<>();
        linkedList.addLast(1);
        linkedList.addLast(2);
        linkedList.addLast(3);
        linkedList.getLast(); //peak
        linkedList.removeLast(); // pop



    }
}
