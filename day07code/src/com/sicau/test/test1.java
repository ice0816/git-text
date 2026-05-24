package com.sicau.test;

public class test1 {
    public static void main(String[] args){
        //定义一个方法求圆的面积
        getArea(1.5);
    }
    public static void getArea(double radius){
        double area = radius  * radius * 3.14;
        System.out.println(area);
    }
}
