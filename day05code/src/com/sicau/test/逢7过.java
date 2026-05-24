package com.sicau.test;
import java.util.Scanner;
public class 逢7过 {
    public static void main(String[] args){
        //逢7过游戏
        //先输入一个最大数的范围然后打印中间的数字
        //如果数字中包含7或者是7的倍数则跳过该数字
        Scanner sc = new Scanner(System.in);
        int max = sc.nextInt();
        int i = 1;
        while(i <= max){
            if(i % 7 == 0 || i % 10 == 7){
                i++;
                continue;
            }
            System.out.println(i);
            i++;
        }
    }
}
