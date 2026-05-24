package com.sicau.test;

public class 遍历扩大 {
    public static void main(String[] args){
        //定义一个数组  然后遍历数组 若这个数字是奇数则扩大两倍
        //这个数是偶数则缩小为原来的二分之一
        //1.定义数组
        int [] arr = new int[] {1,2,3,4,5,6,7,8,9,10};
        //2.遍历数组
        for(int i = 0;i < arr.length;i++){
            //3.判断奇偶性
            if(arr[i] % 2 ==0){
                arr[i] = arr[i]/2;
            }else{
                arr[i] = arr[i] * 2;
            }
            System.out.println(arr[i]);
        }

    }
}
