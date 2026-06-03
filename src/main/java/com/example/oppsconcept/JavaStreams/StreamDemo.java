package com.example.oppsconcept.JavaStreams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamDemo {
    public static void main(String[] args) {

        // feature introduced in Java 8
        // process collections of data in a functional and declarative manner
        // Simplify Data Processing
        // Embrace Functional Programming
        // Improve Readability and Maintainability
        // Enable Easy Parallelism

        // What is Stream?
        // A sequence of elements supporting functional and declarative programming

        // How to Use Streams ?
        // Source, intermediate operations & terminal operation

        // Take out the even numbers
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // Old way of taking out even number from list
        int count = 0;
        for (int i : numbers) {
            if (i % 2 == 0) {
                count++;
            }
        }
        System.out.println(count);

        // Now using Streams find out count of even number

        // Source, intermediate operations & terminal operation
        System.out.println(numbers.stream().filter(x -> x % 2 == 0).count());


        // CREATING STREAMS
        // 1. From Collection
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        Stream<Integer> stream = list.stream();

        //2. From Arrays
        String[] array = {"a", "b", "c", "d", "e", "f", "g", "h", "i", "j"};
        Stream<String> stream1 = Arrays.stream(array);

        // 3. Using Stream of()
        Stream<String> a = Stream.of("a", "b", "c");

        //4. Infinite streams
        Stream<Integer> generate = Stream.generate(() -> 1);
        // with limits
        List<Integer> collect = Stream.iterate(1, x -> x + 1).limit(100).collect(Collectors.toList());
        System.out.println(collect);



    }
}
