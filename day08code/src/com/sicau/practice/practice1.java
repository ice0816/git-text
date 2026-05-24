package com.sicau.practice;
import java.util.Scanner;
public class practice1 {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        System.out.println("请输入月份：");
        int month = sc.nextInt();
        System.out.println("请输入机票原价：");
        int price = sc.nextInt();
        System.out.println("请输入舱位 0 头等舱 1 经济舱：");
        int seat = sc.nextInt();
        if(month >=5 && month <=10){
            //旺季
            System.out.println(getPrice(price,seat));
        }else if((month <=12 && month >=11) || (month<=4 && month >=1)){
            //淡季
            if(seat ==0){
                price = (int)(price * 0.85);
            }else if(seat == 1){
                price = (int)(price * 0.65);
            }
        }else{
            System.out.println("输入的月份不是一个合法数据");
        }
        System.out.println(price);
    }
    public static int getPrice(int price,int seat) {
        if (seat == 0) {
            price = (int) (price * 0.9);
        } else if (seat == 1) {
            price = (int) (price * 0.75);
        }
        return price;
    }
}
