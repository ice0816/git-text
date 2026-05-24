package com.sicau.arrydemo1;

public class arryatart {
    public static void main() {
        //数组初始化的格式
        //数据类型 [] 数组名 = new 数据类型[] {元素1 元素2 .......}
        int[] array1 = new int[]{1, 2, 3, 4, 5};
        //简化格式
        //数据类型 [] 数组名 = {   }
        int[] arr2 = {1, 2, 3, 4};
        String[] name = new String[]{"zhangsan", "lisi", "wangwu"};
        String[] name1 = {"zhangsan", "lisi", "wangwu"};
        System.out.println(name);
        //[: 这个表示是一个数组
        //D： 表示这个数据类型是double
        //@：是一个间隔符号  （固定格式）
        //后面的一串数字是十六进制  这些才是真正的地址值但习惯性将所有的合在一起叫地址值
    }
}
