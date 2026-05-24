package com.sicau.test;

public class test4 {
    public static void main(String[] args){
    //定义数组
        int [] arr = {11,22,33,44,55};
        //调用方法遍历数组
        printArr(arr);
    }
    public static void printArr(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

}
