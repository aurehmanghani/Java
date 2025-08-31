package com.practice.basics;
public class WordCount {
   public static void main(String[] args) {
        String words = "one two three four";
        int count = words.split(" ").length;
        System.out.println(count);
   } 
}
