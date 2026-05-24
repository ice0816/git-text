package com.sicau.StringTest;

import java.util.Objects;

public class test1 {
    public static void main(String[] args){
        //A和B A旋转后能变成b
        String A = "abcde";
        String B = "edcb";
        StringBuilder sb = new StringBuilder();
        for(int i = A.length() - 1;i >= 0 ;i--){
            char temp = A.charAt(i);
            sb.append(temp);
        }
        String str = sb.toString();
        if(Objects.equals(str,B)){
            System.out.println("这俩旋转之后相等");
        }else{
            System.out.println("俺不中嘞");
        }
    }
}
