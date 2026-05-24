package com.sicau.methoddemo;

public class MethodDemo2 {
   public static void main(String[] args){
       //带参数的方法定义和调用格式

       //public static void 方法名(参数1，参数2.....){
       //      方法体
       // }
       //方法的参数和类型在后面调用方法的时候给定的数据必须与方法中的参数类型和数量一直  否则会报错
       getSum(5,6);


   }

   public static void getSum(int num1,int num2){
       int result = num1 + num2;
       System.out.println(result);
   }
}
