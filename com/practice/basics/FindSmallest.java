package com.practice.basics;
public class FindSmallest {
    public static void main(String[] args) {
        int[] arr = {122,42,55,22,5563,22,133,22};

        int firstIndex = arr[0];
        for(int a : arr){
            if(firstIndex > a){
                firstIndex = a;
            }
        }
        System.out.println(firstIndex);
    }
}
