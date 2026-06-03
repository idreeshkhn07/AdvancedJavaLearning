package com.example.oppsconcept.JavaStreams;


import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.function.*;
import java.util.stream.Collectors;

public class Java8Basics {

    public static void main(String[] args) {


        // Streams

        // Java 8 --> minimal code, functional programming
        // Java 8 --> lambda expression, Streams, Date & Time API

        // lambda expression
        // lambda expression is an anonymous function ( no name, no return type, no access modifier )

        Thread t1 = new Thread(() -> {
            System.out.println("Hello");
        });

        MathOperation sumOfOperation = (a,b) -> a + b;
        MathOperation subtractOperation  = (a,b) -> a - b;
        int res = sumOfOperation.operate(1, 2);
        System.out.println(res);


        // ---------------- Predicate --------------- //

        // Predicate --> Functional Interface ( Boolean valued function )
        // To check condition if it is True or False
        Predicate<Integer> isEven = x -> x % 2 == 0;
        System.out.println(isEven.test(1));
        System.out.println(isEven.test(4));

        Predicate<String> isWordStartingWithA = x -> x.toLowerCase(Locale.ROOT) .startsWith("a");
//        System.out.println(isWordStartingWithA.test("ankit"));
//        System.out.println(isWordStartingWithA.test("Monish"));

        Predicate<String> isWordEndingWithT = x -> x.toLowerCase() .endsWith("t");
//        System.out.println(isWordEndingWithT.test("Ankit"));

        //Combining
        Predicate<String> and = isWordStartingWithA.and(isWordEndingWithT);
        System.out.println(and.test("ankit"));
        System.out.println(and.test("Monish"));




        // Java 8 --> Function.  ------///////
        // it is a functional interface ( Having one abstract method Apply)

        Function<Integer, Integer> doubleIt = x -> 2 * x;
        Function<Integer, Integer> tripleIt = x -> 3 * x;
        Integer res1 = doubleIt.andThen(tripleIt).apply(20); // same output
        Integer res2 = doubleIt.compose(tripleIt).apply(20); // same output
        System.out.println(res1);
        System.out.println(res2);


        Function<Integer, Integer> identity = Function.identity();
        Integer res3 = identity.apply(10);
        System.out.println(res3);



        // Consumers -------------------- ////

        Consumer<Integer> print = x -> System.out.println(x);
        print.accept(51);
        List<Integer> list = Arrays.asList(1,2,3,4);
        Consumer<List<Integer>> printList = x -> {
            for (int i : x) {
                System.out.println(i);
            }
        };
        printList.accept(list);



        //                  Supplier                 //

        Supplier<String> giveHelloWorld = () -> "Hello World!";
        System.out.println(giveHelloWorld.get());



        // ------  Combination Example of Predicate --> Function --> Consumer --> Supplier ----- //

        Predicate<Integer> predicate = x -> x % 2 == 0;
        Function<Integer, Integer> function = x -> x * x;
        Consumer<Integer> consumer = x -> System.out.println(x);
        Supplier<Integer> supplier = () -> 100;

        if(predicate.test(supplier.get())){
            consumer.accept(function.apply(supplier.get()));
        }


        // Methods take two arguments
        // BiPredicate, BiConsumer, BiFunction

        BiPredicate<Integer, Integer> isSumEven = (x, y) -> (x + y) % 2 == 0;
        System.out.println(isSumEven.test(5,5));

        BiConsumer<Integer, String> biConsumer = (x, y) -> {
            System.out.println(x);
            System.out.println(y);
        };

        BiFunction<String, String, Integer> biFunction = (x, y) -> (x + y).length();
        System.out.println(biFunction.apply("Idreesh", "Khan"));



        //              UnaryOperator, BinaryOperator         /////
        UnaryOperator<Integer> a = x -> 2 * x;
        BinaryOperator<Integer> b = (x, y) -> x * y;



        //             Method Reference     --> use method without invoking & in place of lambda expression

        List<String> students = Arrays.asList("Ram", "Shyam", "Ghanshyam");
        // With lambda expression
        students.forEach(x -> System.out.println(x));
        // With method reference
        students.forEach(System.out::println);


        // Constructor reference
        List<String> names = Arrays.asList("C", "B", "A");
        List<MobilePhone> mobilePhoneList = names.stream().map(MobilePhone::new).collect(Collectors.toList());
    }
}

class MobilePhone {
     String name;

     public MobilePhone(String name) {
         this.name = name;
     }
}

interface MathOperation {
    int operate(int a, int b);
}