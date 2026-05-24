package com.sicau.test;

public class 交换数据 {
        public static void main(String[] args){
            //先定义数组
            int [] arr = new int[] {1,2,3,4,5};
            //将首尾的数据进行交换
            for(int i = 0,j = arr.length - 1;i < j;i++,j--){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i]);
            }
        }
}
