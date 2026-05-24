package com.sicau.arrydemo1;

public class arraydemo2 {
    public static void main(String[] args){
        //通过索引来访问数组中的元素
        //1.获取数组里面的元素
        //格式：数组名[索引]
        int [] arr = new int[] {1,2,3,4,5};
        int number = arr[0];
        System.out.println(number);
        System.out.println(arr[1]);






        //2.将数据储存到数组里面
        //格式：数组名[索引] = 具体的值/变量
        arr[0] = 100;
        System.out.println(arr[0]);
    }
}
