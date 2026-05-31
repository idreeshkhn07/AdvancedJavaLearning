package com.example.oppsconcept.Collections.MapInterface;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

public class EnumMapDemo {

    public static void main(String[] args) {
        Map<Day, String> map = new EnumMap<>(Day.class);

        // array of size same as enum
        // no Hashing
        // ordinal/index is used
        // Faster than HashMap
        // Memory Efficient
        map.put(Day.TUESDAY, "Gym");
        map.put(Day.WEDNESDAY, "Cycling");
        System.out.println(map);
        System.out.println(Day.TUESDAY.ordinal());
        System.out.println(Day.SATURDAY.ordinal());
    }
}
enum Day {
    MONDAY, TUESDAY, WEDNESDAY, ThURSDAY, FRIDAY, SATURDAY, SUNDAY
}
