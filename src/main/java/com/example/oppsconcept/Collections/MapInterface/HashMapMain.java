package com.example.oppsconcept.Collections.MapInterface;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapMain {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(3, "Donald");
        map.put(1, "Ashar");
        map.put(2, "Monish");


        System.out.println(map);

        String s = map.get(2);
        System.out.println(s);
        String s1 = map.get(69);
        System.out.println(s1);

        System.out.println(map.containsKey(2));
        System.out.println(map.containsValue("Donald"));

        Set<Integer> keys = map.keySet();
        for ( int i :  keys ) {
            System.out.println(map.get(i));
        }

        Set<Map.Entry<Integer, String>> entries = map.entrySet();

        for(Map.Entry<Integer, String> entry : entries){
            System.out.println(entry.getKey() + " : " + entry.getValue());
            // To uppercase
            entry.setValue(entry.getValue().toUpperCase());
            System.out.println(map);
        }
        System.out.println(map);

        map.remove(3);
        System.out.println(map);

        boolean res = map.remove(2, "Donald");
        System.out.println("Removed: " + res);
        System.out.println(map);
    }
}
