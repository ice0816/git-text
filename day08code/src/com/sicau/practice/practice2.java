package com.sicau.practice;

public class practice2 {
    public static void main(String[] args){
        int count = 0;
        for(int i = 101; i <= 200;i++){
            boolean result = judge(i);
            if(result == true){
                count++;
                System.out.print(i + "  " );

            }


        }
        System.out.println("一共有" +count +"个素数");
    }
    public static boolean judge(int number){
        for(int i = 2;i <= (number / 2); i++){
            if(number % i == 0){
             return false;
            }
        }
        return true;
    }
}
