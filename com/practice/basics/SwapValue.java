package com.practice.basics;
public class SwapValue {
    public static void main(String[] args) {
        //String[] strArray = {"test","atiq","ali","java","nasir","banana","car"};
        int a = 10;
        int b = 20;

        a = a + b;

        b = a - b;
        a = a - b;

        System.out.println(a +"-----"+b);
    }
}
