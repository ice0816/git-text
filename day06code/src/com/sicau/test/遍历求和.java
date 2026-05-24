package com.sicau.test;

public class 遍历求和 {
    static void main() {
        //1.先定义一个数组
        int [] arr = {1,2,3,4,5};
        //初始化一个变量 存储累加值
        int total = 0;
        //遍历数组然后求和
        for (int i = 0; i < arr.length; i++) {
            total += arr[i];
        }
        System.out.println(total);
    }
}
