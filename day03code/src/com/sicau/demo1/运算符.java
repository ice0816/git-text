package com.sicau.demo1;

import java.util.Scanner;
public class 运算符 {
    public static void main(String[] args){
      Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个整数");
        int a = sc.nextInt();
        System.out.println("请输入第二个整数");
        int b = sc.nextInt();
        boolean res = a == 6 || b == 6 || (a+b) % 6 == 0;
        System.out.println(res);
      //三元运算符的表达式
      //关系表达式？表达式1：表达式2
      //如果前面的关系表达式为真则最终结果输出表达式1，反之则为表达式2

    }
}
