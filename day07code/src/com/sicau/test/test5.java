package com.sicau.test;

public class test5 {
    public static void main(String[] args){
        int [] arr = new int[] {1,22,61,45,31};
        compare(arr);
    }
    public static void compare(int [] arr){
        int temp = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] > temp){
                temp = arr[i];
            }
        }
        System.out.println(temp);
    }
}
