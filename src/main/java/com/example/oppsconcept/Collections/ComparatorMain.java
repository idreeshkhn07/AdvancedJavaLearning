package com.example.oppsconcept.Collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;



 class StringLengthComparator implements Comparator<String> {
    @Override
    public int compare(String s1, String s2) {
        return s1.length() - s2.length();
    }
}

// For decending order
 class MyComparator implements Comparator<Integer> {
    @Override
    public int compare(Integer s1, Integer s2) {
        return s2 - s1;
    }
}

public class ComparatorMain {


    public static void main(String[] args) {



        List<Integer> list = new ArrayList<>();
        list.add(2);
        list.add(5);
        list.add(3);

        // Accending order
        list.sort(null);
        System.out.println(list);

        // Decending order
        list.sort(new MyComparator());
        System.out.println(list);


        // Example with Lambda Expression

        List<String> words3 = Arrays.asList("Banana", "Apple", "Date", "Strawberry");
        words3.sort((a, b) -> a.length() - b.length());
        System.out.println(words3);

        words3.sort((a, b) -> b.length() - a.length());
        System.out.println(words3);


        // Sorting the elements by their
        List<String> words = Arrays.asList("Banana", "Apple", "Date");

        List<String> words2 = Arrays.asList("Ok", "Bye", "GoodBye");


        words.sort(new StringLengthComparator());
        System.out.println(words);

        words2.sort(new StringLengthComparator());
        System.out.println(words2);
    }
}
