package com.sicau;

public class fordemo1 {
    static void main(String[] args) {
        //for 循环的格式
        // for(初始化条件;循环条件的判断;条件控制语句){
        // 循环语体
        // }
        int n = 0;
     for(int i = 1;i<=5 ; i++){
         n +=i;
     }
        System.out.println("1到5的和为："+n);
    }
}
