package com.practice.basics;
public class StrToArray {
    public static void main(String[] args) {
        String abc = "this is test string";
        String[] arr = abc.split(" ");
        char[] arr1 = abc.toCharArray();

        System.out.println(arr[0]);
        System.out.println(arr1[2]);
    }
}
