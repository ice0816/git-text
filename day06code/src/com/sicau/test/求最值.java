package com.sicau.test;

public class 求最值 {
    public static void main(String[] args){
        //定义数组
        int [] arr = {22,33,5,44,55};
        //临时认为第一个为最大值
        int max = arr[0];
        //遍历数组并进行比较
        for(int i = 0; i < arr.length;i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        System.out.println(max);
    }
}
