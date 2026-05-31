package com.example.oppsconcept.Collections.MapInterface;

import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCacheMain<K, V> extends LinkedHashMap<K, V> {

    private int capacity;

    // constructor
    public LRUCacheMain(int capacity) {
        super(capacity, 0.7f, true);
        this.capacity = capacity;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > capacity;
    }

    public static void main(String[] args) {

        // It will remove least recent so Bob will be removed as capacity is 3
        LRUCacheMain<String, Integer> studentMap = new LRUCacheMain<>(3);
        studentMap.put("Bob", 90);
        studentMap.put("Alice", 89);
        studentMap.put("Ram", 91);

        // Alice will be removed when we do, as we are getting bob here so Alice would be least recent.
//        studentMap.get("Bob");

        studentMap.put("Vipul", 93);

        // Bob is removed here cannot find bob if we do get here
        studentMap.get("Bob");


        System.out.println(studentMap);

    }
}
