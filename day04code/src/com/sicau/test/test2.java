package com.sicau.test;
import java.util.Scanner;
public class test2 {
    public static void main(String[] args){
        //输入两个整数 表示这个范围
        //求这个发我内里面既能够被3整除，又能被5整除个数
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入第一个整数：");
        int a = sc.nextInt();
        System.out.println("请输入第二个整数：");
        int b = sc.nextInt();
        //判断a与b之间的大小关系
        //创建一个累加对象
        int sum = 0 ;
        if (a > b){
            for (int i = b ; i< a ; i++){
                if (i % 3 ==0 && i % 5 == 0){
                    sum++;
                }
            }

        }else{
            for(int i = a ; i <b;i++){
                if (i % 3 ==0 && i % 5 == 0){
                    sum++;
                }
            }
        }
        System.out.println(sum);

    }
}
