package com.sicau.test;

public class Cat extends Animal{


    public Cat(){}
    public Cat(int age , String color){
        super(age,color);
    }
    @Override
    public void eat(String somthing){
        System.out.println(getAge()+"的"+getColor()+"的猫眯着眼侧着吃"+somthing);
    }

    public void catchMouse(){
        System.out.println("猫正在抓老鼠");
    }
}
