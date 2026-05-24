package com.sicau.test;
import java.util.Random;
public class 打乱数组 {
    public static void main(String[] args){
        //定义数组
        int [] arr = {1,2,3,4,5};
        //随机获取数组的索引   创建对象
        Random r = new Random();
        //遍历数组然后与随机索引的数据进行交换
        for(int i = 0; i < arr.length;i++){
            //先生成随机数
            int randomindex = r.nextInt(arr.length);
            //判断是否与i相同避免重复操作
            if(i == randomindex){
                continue;
            }else if(randomindex < i){
                continue;
            }else{
                int temp = arr[i];
                arr[i] = arr[randomindex];
                arr[randomindex] = temp;
            }
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
