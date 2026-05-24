package com.sicau.test;

public class text3 {
     public static void main(String[] args) {
         //珠穆朗玛峰的高度为8844.43米  就是等于8844430毫米
         //一张纸的厚度为0.1毫米  需要折叠多少次才能达到珠穆朗玛峰的顶端
         int height = 8844430;
         double thickness = 0.1;
         //初始化条件
         int count = 0 ;
         while(thickness <= height){
             thickness *= 2;
             count ++;
         }
         System.out.println("需要折叠"+count+"次");


    }
}
