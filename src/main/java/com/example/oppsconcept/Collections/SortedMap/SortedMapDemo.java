package com.example.oppsconcept.Collections.SortedMap;

import java.util.NavigableMap;
import java.util.SortedMap;
import java.util.TreeMap;

public class SortedMapDemo {
    public static void main(String[] args) {

        // SortedMap sort the on the basis of keys
        // assending order
        SortedMap<Integer, String > map = new TreeMap<>((a,b) -> b - a);
        map.put(91, "Vivek");
        map.put( 99, "Shubham");
        map.put( 78, "Mohit");
        map.put(77, "Aditya");

        // Log(n)
        map.get(77);
        map.containsKey(91);


//
//        System.out.println(map.firstKey());
//        System.out.println(map.lastKey());
//        System.out.println(map.headMap(91)); // exclude key
//        System.out.println(map.tailMap(91)); // include the key

        NavigableMap<Integer,String> navigableMap = new TreeMap<>();
        navigableMap.put(5, "Five");
        navigableMap.put(1, "One");
        navigableMap.put(3, "Three");
        navigableMap.put(7, "Seven");
        System.out.println(navigableMap);
        System.out.println(navigableMap.lowerKey(4));
        System.out.println(navigableMap.ceilingKey(3));
        System.out.println(navigableMap.higherEntry(2));
        System.out.println(navigableMap.descendingMap());

    }
}
