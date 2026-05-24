package com.sicau.test;
import java.util.Scanner;
public class test4 {
    public static void main(String[] args){
        //判断是否是回文数
        //获取用户输入的整数
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int num1 = num;
        //把这个数字给倒过来
        int reverse = 0 ;
        while(num != 0){
            int ge = num % 10;
            //把获取的个位放在最右边的
            reverse = reverse*10 + ge;
            //改变接收的数字
            num = num/ 10;
        }
        //判断是否是回文数
        if(num1 == reverse){
            System.out.println("True");
        }else{
            System.out.println("False");
        }
    }
}
