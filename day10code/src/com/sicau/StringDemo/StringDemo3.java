package com.sicau.StringDemo;

public class StringDemo3 {
    public static void main(String[] args){
        //str.substring(start index , end index)
        //str.substring(start index)默认直接从所给的索引直接截取到末尾
        String phoneNumber = "19961298908";
        String num1 = phoneNumber.substring(0,3);
        String num2 = phoneNumber.substring(7);
        String result = num1 +"****" + num2;
        System.out.println(result);




        //创建对象
        StringBuilder sb = new StringBuilder();
        //添加对象
        sb.append("abc");
        //反转容器内的值
        sb.reverse();
        //将这个容器里面的值转化为字符串
        String str = sb.toString();
        System.out.println(sb);
        System.out.println(str);
    }
}
