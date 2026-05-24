package com.sicau.test;
import java.util.Scanner;
public class 判断一个数是否为质数 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个整数");
        int num = sc.nextInt();
        //先求其平方根
        int sqrt = 0;
        for(int i = 1;i <= num;i++){
            sqrt = i;
            if(i * i >num){
                break;
            }
        }

        //为了简单化可以只检查到他的平方根
        //先创建一个最小的整数
        int a = 2;
        while(a < sqrt){
            if(num % a == 0){
                System.out.println("他不是质数");
                break;
            }
            a++;
        }
        if(a >= sqrt){
            System.out.println("他是质数");
        }
    }
}
