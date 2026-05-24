package com.sicau.test;

public class test3 {
    public static void main(String[] args){
        double area1 = getArea(1.5,2.0);
        double area2 = getArea(2.2,3.0);
        if(area1 < area2){
            System.out.println("第二个长方形大");
        }else{
            System.out.println("第一个长方形大");
        }
    }
    public static double getArea(double length,double wideth){
        double area = length * wideth;
        return area;
    }
}
