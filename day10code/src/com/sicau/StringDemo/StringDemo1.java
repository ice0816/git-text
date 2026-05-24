package com.sicau.StringDemo;
import java.util.Scanner;
public class StringDemo1 {
    public static void main(String[] args){
        System.out.println(reverse("abc"));

    }



    public static String reverse(String str){
        //反转字符串
        //键盘录入
        //遍历字符串然后开始交换位置
        String result = "";
        for(int i = str.length() -1 ;i >=0;i--){
          char cha = str.charAt(i);
            result = result + cha;
        }
        return result;
    }
}
