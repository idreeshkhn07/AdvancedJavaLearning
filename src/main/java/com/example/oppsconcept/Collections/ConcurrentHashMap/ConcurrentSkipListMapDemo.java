package com.example.oppsconcept.Collections.ConcurrentHashMap;

import java.util.concurrent.ConcurrentSkipListMap;

public class ConcurrentSkipListMapDemo  {

    public static void main(String[] args) {

        ConcurrentSkipListMap<String, Integer> map = new ConcurrentSkipListMap<>();
        map.put("Apple", 2);
        // Check what all methods are under map.put
        // Use Case is in multithreaded environment.

    }
}
