package com.example.oppsconcept.JavaStreams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class TerminalOps {
    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);

        // 1. Collect
        list.stream().skip(1).collect(Collectors.toList());
        list.stream().skip(1).toList();

        // 2. forEach
        list.stream().forEach((x -> System.out.println(x)));

        // 3. reduce :combines elements to produce a single result
        Optional<Integer> optionalInteger = list.stream().reduce((x, y) -> x + y);

        // With method reference
        Optional<Integer> reduce = list.stream().reduce(Integer::sum);
        // Optional is bucket if it will have value or not
        System.out.println(optionalInteger.get());

        // 4. Count

        // 5. AnyMatch, AllMatch, noneMatch

        boolean b = list.stream().anyMatch(x -> x % 2 == 0);
        System.out.println(b);
        boolean b1 = list.stream().allMatch(x -> x > 0);
        System.out.println(b1);
        boolean b2 = list.stream().noneMatch(x -> x < 0);
        System.out.println(b2);

        // 6. findFirst, findAny
        Integer i = list.stream().findFirst().get();
        System.out.println(i);
        Integer i1 = list.stream().findAny().get();
        System.out.println(i1);

        // 7.  toArray()

        Object[] array = Stream.of(1, 2, 3).toArray();

        // 8. min and max
        System.out.println("max:" + Stream.of(2,44,69).max(Comparator.naturalOrder()));
        System.out.println("min:" + Stream.of(2,44,69).min(Comparator.naturalOrder()));

        // with lambda expression
        System.out.println("max:" + Stream.of(2,44,69).max((o1, o2) -> o2 - o1));


        // 9. forEachOrdered

        List<Integer> numbers0 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        System.out.println("Using forEach with parallel stream");
        numbers0.parallelStream().forEach(System.out::println);
        // using forEachOrdered OUTPUT will be sequential
        System.out.println("Using forEachOrdered with parallel stream");
        numbers0.parallelStream().forEachOrdered(System.out::println);




        // Example : Filtering and Collecting Names
        List<String> names = Arrays.asList("Anna", "Bob", "Charlie", "David");
        System.out.println(names.stream().filter(x -> x.length() > 3).toList());


        // Example : Squaring and Sorting Numbers
        List<Integer> numbers = Arrays.asList(5,3,4,9,6,7,1);
        System.out.println(numbers.stream().map(x -> x * x).sorted().toList());

        // Example : Summing Values
        List<Integer> integers = Arrays.asList(1,3,4,5,7,11,10);
        System.out.println(integers.stream().reduce(Integer::sum).get());

        // Example : Counting Occurrences of Character
        String sentence = "Hello World";
        System.out.println(sentence.chars().filter(x -> x == 'l').count());

        // Example

        Stream<String> stream = names.stream();
        stream.forEach(System.out::println);
//        List<String> list1 = stream.map(String::toUpperCase).toList(); // exception

        // stateful & stateless operation



    }
}
