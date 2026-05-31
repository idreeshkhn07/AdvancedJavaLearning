package com.example.oppsconcept.Collections.MapInterface;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class ImmutableMapDemo {
    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();
        map.put("Apple", 1);
        map.put("Banana", 2);
        Map<String, Integer> map2 = Collections.unmodifiableMap(map);
        System.out.println(map2);
       // map2.put("Apple", 3); throws exception
        Map<String, Integer> map3 = Map.of("Apple", 1, "Banana", 2);
        map3.put("Akshit", 5);
    }
}
