package com.sicau;

import java.util.Scanner;
public class compare {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入第一个和尚的身高：");
        int height1 = sc.nextInt();
        System.out.println("请输入第二个和尚的身高：");
        int height2 = sc.nextInt();
        System.out.println("请输入第三个和尚的身高：");
        int height3 = sc.nextInt();
        int cop1 = height1 > height2 ? height1 : height2;
        int cop2 = cop1 > height3 ? cop1 : height3;
        System.out.println(cop2);


    }
}
