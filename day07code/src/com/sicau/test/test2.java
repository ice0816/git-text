package com.sicau.test;

public class test2 {
    public static void main(String[] args){
        int sum1 = getSum(1,2,3);
        int sum2 = getSum(1,2,3);
        int sum3 = getSum(1,2,3);
        int sum4 = getSum(1,2,3);
        System.out.println(sum1 + sum2 + sum3 + sum4);
    }
    public static int getSum(int a,int b, int c){
        int sum = a + b + c;
        return sum;

    }
}
