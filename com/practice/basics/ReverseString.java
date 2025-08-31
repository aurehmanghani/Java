package com.practice.basics;
public class ReverseString {
    public static void main(String[] args) {
        String str = "one two three four";
        String a = "";
        for(int i= 0; i < str.length(); i++){
            a = str.charAt(i) + a;
        }
        System.out.println(a);
    }
}
