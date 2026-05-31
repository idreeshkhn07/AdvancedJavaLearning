package com.example.oppsconcept.Collections;

import java.util.ArrayList;
import java.util.List;

public class ComparableDemoMain {
    public static void main(String[] args) {
        List<Student> list = new ArrayList<>();
        list.add(new Student("Alice", 3.4));
        list.add(new Student("Bob", 2.2));
        list.add(new Student("Khalil", 3.6));
        list.add(new Student("Daniel", 3.7));
        list.sort(null);
        System.out.println(list);
    }
}
