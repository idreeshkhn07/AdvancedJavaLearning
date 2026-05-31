package com.example.oppsconcept.Collections.MapInterface;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class HashCodeAndEqualMethod {

    public static void main(String[] args) {
        HashMap<Person, String> map = new HashMap<>();
        Person p1 = new Person("Alice", 1);
        Person p2 = new Person("Bob", 2);
        Person p3 = new Person("Alice", 1);

        map.put(p1, "Engineer"); // hashcode1 --> index1
        map.put(p2, "Designer"); // hashcode2  --> index2
        map.put(p3, "Manager"); // hashcode1 --> index1 --> equals() Intern call --> replace


        System.out.println("Hashmap Size: "  + map.size());
        System.out.println("Value for p1: " + map.get(p1));
        System.out.println("Value of p3: " + map.get(p3));
        System.out.println(p1);



        // Example 2

        Map<String, Integer> map1 = new HashMap<>();
        map1.put("Shubham", 90); // Hashcode1 --> index1
        map1.put("Neha", 92); // Hashcode1 --> index2
        map1.put("Shubham", 99); // Hashcode1 --> index1 --> equals() method --> Replace by 99
    }

}

class Person {

    private String name;

    private int id;

    public Person(String name, int id){
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, id);
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj){
            return true;
        }
        if(obj == null){
            return false;
        }
        if(getClass() != obj.getClass()){
            return false;
        }
        Person other = (Person) obj;
        return id == other.getId() && Objects.equals(name, other.getName());
    }

    @Override
    public String toString() {
        return "id: " + id + ", name: " + name;
    }
}
