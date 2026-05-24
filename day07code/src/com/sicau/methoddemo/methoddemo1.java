package com.sicau.methoddemo;

public class methoddemo1 {
    public static void main(String[] args){
        //最简单的定义方法的格式
        //public static void 方法名(){
        //       方法的主体代码
        // }


        //方法的调用
        //方法名()；就可以直接进行调用



        //方法一定是先定义之后才能调用  并且方法是写在类里面  主方法外面！！！
        printGFInfo();
    }
    public static void printGFInfo(){
        System.out.println("肖妍妍");
        System.out.println("萌妹子");
        System.out.println("18岁");
    }
}
