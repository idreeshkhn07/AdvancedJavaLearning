package com.example.oppsconcept.Collections.MapInterface;

import java.lang.ref.WeakReference;

public class GarbageCollectorMain {

    public static void main(String[] args) {
        WeakReference<Phone> phoneWeakRefrence = new WeakReference<>(new Phone("Apple", "16 Pro max"));

        System.out.println(phoneWeakRefrence.get());
        //for notes purpose we are using garbage collection
        System.gc();
        try {
            Thread.sleep(10000);
        }catch (Exception ignored){

        }
        System.out.println(phoneWeakRefrence.get());
    }

    static class Phone {

        String brand;

        String model;

        public Phone(String brand, String model) {
            this.brand = brand;
            this.model = model;
        }

        @Override
        public String toString() {
            return "Phone{" +
                    "brand='" + brand + '\'' +
                    ", model='" + model + '\'' +
                    '}';
        }
    }
}
