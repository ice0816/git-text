package com.sicau.practice;
import java.util.Scanner;
public class practice4 {
    public static void main(String[] args){
        int [] score = new int[6];
        Scanner sc=new Scanner(System.in);
        for (int i = 0; i < 6; i++) {
            System.out.println("请输评委的打分");
            score[i] = sc.nextInt();
        }


    }
}
