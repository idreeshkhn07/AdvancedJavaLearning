package com.example.oppsconcept.Collections;

import java.util.ArrayList;
import java.util.List;

class Student implements Comparable<Student> {

    private String name;
    private double gpa;

    public Student(String name, double gpa){
        this.name = name;
        this.gpa = gpa;
    }

    public String getName() {
        return name;
    }
    public double getGpa() {
        return gpa;
    }

    @Override
    public int compareTo(Student o) {
        return 0;
    }
}


public class ComparatorMain2 {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Alice", 3.4));
        students.add(new Student("Bob", 2.2));
        students.add(new Student("Khalil", 3.6));
        students.add(new Student("Daniel", 3.7));

        //Daniel -> Khalil
        // 3.7 -> 3.6

        students.sort((o1,o2) -> {
            if(o2.getGpa() - o1.getGpa() > 0){
                return 1;
            } else if(o2.getGpa() - o1.getGpa() < 0){
                return -1;
            }else {
                return 0;
            }
        });

        for (Student s : students) {
            System.out.println(s.getName() + ": " + s.getGpa());
        }
    }


}
