package com.sicau.test;
import java.util.Random;
public class 随机求和 {
    public static void main(String[] args){
        //随机生成十个1-100的数字然后填入数组中
        //求和
        //求平均数
        //统计有多少个数字小于平均数
        //1.定义数组
        int [] arr = new int[10];
        //随机生成并填入数据
        //创建对象
        Random r = new Random();
        for(int i = 0 ; i < arr.length;i++){
           int num = r.nextInt(100) + 1;
           arr[i] = num;
            System.out.println(arr[i]);
        }
        //遍历求和
        int sum = 0 ;
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }
        System.out.println(sum);
        //求平均
        int ave = sum / arr.length;
        System.out.println(ave);
        //统计有多少小于平均数
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] < ave){
                count++;
            }
        }
        System.out.println(count);

    }
}
