package com.sicau.test5;

public class Student {
//    定义一个长度为 3 的数组，数组存储 1~3 名学生对象作为初始数据，学生对象的学号，姓名各不相同。
//    学生的属性：学号，姓名，年龄。
    private String id;
    private String name;
    private int age;

    public Student(){}
    public Student(String id,String name,int age){
        this.id = id;
        this.name = name;
        this.age = age;
    }
    public void setId(String id){
        this.id = id;
    }
    public String getId(){
        return this.id;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void addStudent(Student [] arr){
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] == null){
                arr[i] = this;
                break;
            }
        }
    }
    public Student [] creatNewArray(Student [] arr){
        Student [] newArr = new Student[arr.length + 1];
        for (int i = 0; i < arr.length; i++) {
            //把老数组的元素放进新数组
            newArr[i] = arr[i];
        }
        this.addStudent(newArr);
        return newArr;
    }



}
