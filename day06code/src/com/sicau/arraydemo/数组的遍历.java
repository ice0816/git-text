package com.sicau.arraydemo;

public class 数组的遍历 {
    public static void main(String[] args){
        //数组的遍历不仅仅是打印  而是取出数组中数据的过程
        //数组名.lenth可以直接获取数组的长度，从而得到索引
        int [] arr = {1,2,3,4,5};
        for(int i = 0;i < arr.length;i++){
            System.out.println(arr[i]);
        }
    }
}
