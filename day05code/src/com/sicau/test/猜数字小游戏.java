package com.sicau.test;
import java.util.Random;
import java.util.Scanner;

public class 猜数字小游戏 {
    public static void main(String[] args){
        //创建对象
        Random r = new Random();
        //接收数据
        int num = r.nextInt(100) + 1;

        //生成任意数和任意数范围之间的数
        //先在两个数之间减去较小的那个数，使得这个范围是从零开始的
        //然后在生成的这个数的基础上加上较小的那个数
        Scanner sc =new Scanner(System.in);
        while(true){
            System.out.println("请输入你要猜的数字：");
            int guessnumber = sc.nextInt();
            if(guessnumber < num ){
                System.out.println("小了");
            }else if(guessnumber > num){
                System.out.println("大了");
            }else{
                System.out.println("猜中了");
                break;
            }
        }



    }
}
