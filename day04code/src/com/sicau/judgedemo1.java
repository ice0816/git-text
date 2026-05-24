package com.sicau;
import java.util.Scanner;
public class judgedemo1 {
    public static void main(String[] args){
        //if(关系表达式){语句体，若关系表达式为真则执行语句体，反之则不执行}
        Scanner sc = new Scanner(System.in);
        int money = sc.nextInt();
//        if(a > 2){
//            System.out.println("可以的小伙子");
//        }
        if(money >= 100){
            System.out.println("吃网红餐厅");
        }else{
            System.out.println("吃沙县小吃");
        }
    }


}
