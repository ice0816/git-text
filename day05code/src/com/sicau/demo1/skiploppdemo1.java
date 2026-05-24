package com.sicau.demo1;

public class skiploppdemo1 {
    public static void main(String[] args){
        for(int i = 1 ; i <= 5; i++){
            if(i == 3 ){
                //continue语句：跳过当前循环，继续下一次循环
                continue;
            }
            System.out.println("小老虎在吃第"+i+"个包子");
        }
        for(int i = 1 ; i <= 5; i++){
            if(i == 3 ){
                //break语句：跳出当前循环
                break;
            }
            System.out.println("小老虎在吃第"+i+"个包子");
        }
    }
}
