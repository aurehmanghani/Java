package com.practice.streams;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class StreamFilter {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("atiq","ali","aamir","basit");
        
        List<String> filterList = names.stream()
                                .filter(name-> name.startsWith("b"))
                                .collect(Collectors.toList());
        System.out.println(filterList);
    }
}
