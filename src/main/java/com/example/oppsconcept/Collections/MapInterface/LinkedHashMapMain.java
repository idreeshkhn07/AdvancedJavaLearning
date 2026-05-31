package com.example.oppsconcept.Collections.MapInterface;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapMain {
    public static void main(String[] args) {
        LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap<>(11, 0.3f, true); // double linked list

        linkedHashMap.put("Orange", 10);
        linkedHashMap.put("Apple", 20);
        linkedHashMap.put("Banana", 13);

        linkedHashMap.get("Banana");
        linkedHashMap.get("Orange");

        for (Map.Entry<String, Integer> entry : linkedHashMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        // creating linkedHashMap from HashMap
        HashMap<String, Integer> hashMap = new HashMap<>();
        LinkedHashMap linkedHashMap1 = new LinkedHashMap<>(hashMap);


        hashMap.put("Shubham", 90);
        hashMap.put("Bob", 80);
        hashMap.put("Akshit", 92);

        Integer res = hashMap.getOrDefault("Shubham", 0);
        System.out.println(res);

        // if key is not available in the hashmap return will be default 0
        Integer res1 = hashMap.getOrDefault("Orange", 0);

        //if key is not in hashmap  handling edge cases
        hashMap.putIfAbsent("Shubham", 91);

        // Replacing the entry
        Integer replace = hashMap.put("Shubham", 92);
        System.out.println(hashMap);
        System.out.println(replace);

        System.out.println(res1);
    }
}


// caching --> cache eviction stratergy.
