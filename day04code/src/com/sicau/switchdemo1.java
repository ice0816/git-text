package com.sicau;

import java.util.Scanner;

public class switchdemo1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String noodle = sc.nextLine();
        switch(noodle){
            case "兰州拉面":
                System.out.println("兰州拉面");
                break;
            case "北京拉面":
                System.out.println("北京拉面");
                break;
            default :
                System.out.println("吃泡面");
            //switch语句的格式：
            //    switch(表达式){
            //        case 常量值1：
            //            语句体1；
            //            break;
            //        case 常量值2：
            //            语句体2；
            //            break;
            //        ...
            //        default：
            //            语句体n+1；
            //            break;
            //    }
        }
    }
}
