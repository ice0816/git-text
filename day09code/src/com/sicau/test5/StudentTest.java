package com.sicau.test5;

import java.util.Objects;

public class StudentTest {
    public static void main(String[] args){
//        要求 2：添加完毕之后，遍历所有学生信息。
//        要求 3：通过 id 删除学生信息
//        如果存在，则删除，如果不存在，则提示删除失败。
//        要求 4：删除完毕之后，遍历所有学生信息。
//        要求 5：查询数组 id 为 “heima002” 的学生，如果存在，则将他的年龄 + 1 岁
        //创建数组
        Student [] arr = new Student[3];
        Student stu1 = new Student("heima01","张三",20);
        Student stu2 = new Student("heima02","李四",21);
        Student stu3 = new Student("heima03","王五",22);
        //将对象添加进入这个数组
        arr[0] = stu1;
        arr[1] = stu2;
        arr[2] = stu3;
        Student stu4 = new Student("heima04","赵六",23);
        //要求 1：再次添加一个学生对象，并在添加的时候进行学号的唯一性判断
        //判断学号是否存在
        boolean flag = contain(arr,stu4.getId());
        if(flag){
            //有重复元素  所以提示不能添加
            System.out.println("学号重复  请修改后添加");
        }else{
            //看数组是否已经被装满
            if(Count(arr) > 0){//未装满
               stu4.addStudent(arr);
            }else{//已经装满
                arr = stu4.creatNewArray(arr);
            }

        }
        //要求 3：通过 id 删除学生信息
        //判断id是否存在
       boolean falg1 = contain(arr,stu4.getId());
        if(falg1){//存在 然后得到这个学生的索引删除他
            int index = getIndex(arr,stu4.getId());
            if(index > 0){
                arr[index] = null;
            }
        }else{
            System.out.println("学号不存在删除失败");
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i].getId() +"," +arr[i].getName() + ","+ arr[i].getAge());
        }










    }
    //判断学号的唯一性
    public static boolean contain(Student [] arr, String id ){
        for (int i = 0; i < arr.length; i++) {
            Student stu = arr[i];
            String sid = stu.getId();
            if(Objects.equals(sid,id)){
                return true;
            }
        }
        return false;

    }
    public static int Count(Student [] arr){
        for(int i = 0;i < arr.length; i ++){
            if(arr[i] == null){
                return i + 1 ;
            }
        }
        return -1;
    }
    public static int getIndex(Student [] arr,String id){
        for (int i = 0; i < arr.length; i++) {
            String sid = arr[i].getId();
            if(Objects.equals(sid,id)){
                return i;
            }
        }
        return -1;
    }
}
