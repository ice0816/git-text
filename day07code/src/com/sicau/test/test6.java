package com.sicau.test;

public class test6 {
    public static void main(String[] args){
        int [] arr = {11,22,33,44,55};
        System.out.println(getValue(arr,44));

    }
    public static boolean getValue(int [] arr,int value){
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] == value){
                System.out.println("该数存在");
                return true;
            }
        }
        return false;

    }
}
