package com.sicau.test;

public class Dog extends Animal {


    public Dog(){}
    public Dog(int age,String color){
        super(age,color);
    }

    @Override
    public void eat(String somthing){
        System.out.println("年龄为"+getAge()+"的"+getColor()+"狗猛猛抱着"+somthing+"吃");
    }

    public void lookHome(){
        System.out.println("狗正在看家");
    }

}
