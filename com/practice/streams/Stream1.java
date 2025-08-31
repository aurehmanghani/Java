package com.practice.streams;
import java.util.ArrayList;
import java.util.List;

public class Stream1{
    public static void main(String[] args){
        System.out.println("hell world");

        List<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);

        System.out.println(numbers.get(0));

        for(Integer number :numbers){
            System.out.println(number);
        }

        numbers.forEach(num -> System.out.println(num));

        Person p = new Person();
        

    }
}