package com.sicau.test;
import java.util.Scanner;
public class 求平方根 {
    public static void main(String[] args){
        //键盘录入一个大于2的整数，求他的整数平方根，小数部分被省略
        //保留他的整数部分
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int i = 1;
        while(i * i <= num){
            if(i * i == num){
                System.out.println("平方根为："+i);
                break;
            }
            i++;
        }
        if(i * i > num){
            System.out.println("平方根为："+(i-1));
        }

    }
}
